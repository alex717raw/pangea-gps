---
type: Research Evidence
title: "Форматы оффлайн-карт (PMTiles, MBTiles, GeoPackage)"
description: "Сравнение характеристик и сценариев применения современных оффлайн-форматов геоданных."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/cartography/protomaps-offline-formats"
source_path: "reference-library/external-reference/technology-options/cartography/protomaps-offline-formats.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:cartography"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/world-geodata/global-geodata/offline-map-data.md"]
tags: ["cartography", "offline", "formats", "pmtiles", "mbtiles", "geopackage", "sqlite", "research-evidence", "reference-library"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Форматы оффлайн-карт (PMTiles, MBTiles, GeoPackage)

Дата проверки: 2026-07-07  
Статус: candidate

## 1. Protomaps / PMTiles (Candidate)

- **Роль:** Формат для дешевого хранения и динамического стриминга векторных/растровых тайлов без бэкенда тайл-сервера.
- **Документация:** [Protomaps Docs](https://docs.protomaps.com/)
- **Лицензия и цены:** BSD 3-Clause. Бесплатно ($0).
- **Офлайн:** Отлично. Это один файл-архив тайлов, который можно скопировать на устройство и читать локально через HTTP range requests (имитация) или напрямую через файловую систему.
- **Сильные стороны:** 
  - Не требует сервера: можно положить файлы на AWS S3 или Cloudflare R2, и мобильное приложение будет скачивать только те тайлы, которые сейчас на экране (Range Requests).
  - Весь мир в одном файле: векторная карта всей планеты занимает около 100 ГБ.
  - Легко читать в мобильных SDK через кастомные адаптеры MapLibre/Mapbox.

---

## 2. MBTiles (Candidate)

- **Роль:** Классический формат хранения растровых и векторных тайлов на мобильном устройстве.
- **Документация:** [Mapbox MBTiles Specification](https://github.com/mapbox/mbtiles-spec)
- **Лицензия и цены:** Общественное достояние (Public Domain). Бесплатно ($0).
- **Офлайн:** Да, это стандарт де-факто для мобильного оффлайна.
- **Где хранятся:** Файл представляет собой обычную базу данных SQLite со строго определенной схемой таблиц (`tiles`, `metadata`).
- **Сильные стороны:** 
  - Чрезвычайно прост в использовании: легко открывается стандартными библиотеками SQLite в iOS/Android.
  - Огромное количество готового софта для генерации (Tippecanoe, Planetiler, OpenMapTiles).
  - Поддерживается Mapbox и MapLibre "из коробки".
- **Ограничения:** Из-за структуры SQLite при очень больших размерах файлов (сотни гигабайт) производительность поиска тайлов может незначительно снижаться.

---

## 3. GeoPackage (Candidate)

- **Роль:** Открытый формат хранения векторных слоев, растровых тайлов и метаданных ГИС.
- **Документация:** [OGC GeoPackage Standard](https://www.geopackage.org/)
- **Лицензия и цены:** Открытый стандарт OGC. Бесплатно ($0).
- **Офлайн:** Да, разработан специально для кроссплатформенного оффлайн-обмена геоданными.
- **Где хранятся:** Файл SQLite, содержащий как тайлы, так и векторные таблицы с пространственными индексами R*Tree.
- **Сильные стороны:** 
  - Профессиональный ГИС-стандарт: поддерживается QGIS, ArcGIS и библиотеками GDAL/OGR.
  - Позволяет в одном файле хранить не только карту, но и векторные точки (кемпинги, треки, границы заповедников) со сложными атрибутами.
- **Ограничения:** Менее оптимизирован для быстрого рендеринга векторных тайлов на мобильных устройствах по сравнению с чистым MBTiles.

---

## Сравнение форматов для оффлайн-приложения

| Параметр | PMTiles | MBTiles | GeoPackage |
| :--- | :--- | :--- | :--- |
| **Основной тип данных** | Векторные тайлы | Векторные/растровые тайлы | Геопространственные слои (ГИС) |
| **Базовая технология** | Бинарный архив с индексами| SQLite | SQLite + OGC расширения |
| **Стриминг по HTTP** | **Да (HTTP Range Requests)**| Нет (требуется сервер) | Нет |
| **Поддержка в ГИС** | Средняя | Средняя | **Отличная** |
| **Идеально подходит для**| Онлайн/гибридных карт | Офлайн-пакетов регионов | Сложных слоев сообщества (POI, треки) |
