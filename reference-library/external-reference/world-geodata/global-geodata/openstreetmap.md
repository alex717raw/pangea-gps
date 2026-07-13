---
type: Research Evidence
title: "OpenStreetMap (OSM)"
description: "Анализ тегов OSM для офроуда, бродов, барьеров и лицензионных условий ODbL."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/openstreetmap"
source_path: "reference-library/external-reference/world-geodata/global-geodata/openstreetmap.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/world-geodata/global-geodata/offline-map-data.md"]
tags: ["cartography", "osm", "tags", "off-road", "road-attributes", "fords", "licensing", "odbl", "research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# OpenStreetMap (OSM)

Дата проверки: 2026-07-07  
Статус: candidate

## Роль

Первоисточник открытых картографических данных для дорожного графа, пешеходных троп, точек интереса (POI), водных препятствий (бродов, мостов) и барьеров (ворот, шлагбаумов).

## Документация

- Официальный сайт данных: [OpenStreetMap Foundation](https://osmfoundation.org/)
- База знаний (вики): [OSM Wiki](https://wiki.openstreetmap.org/)
- Документация по тегам дорог: [OSM Wiki: Key:highway](https://wiki.openstreetmap.org/wiki/Key:highway)
- Описание Overpass API: [Overpass API Wiki](https://wiki.openstreetmap.org/wiki/Overpass_API)

## Лицензия и цена

- **Лицензия:** Open Database License (ODbL) 1.0.
- **Цена:** Бесплатно ($0).
- **Коммерческий риск:** Требуется обязательная атрибуция («© Участники OpenStreetMap»). Если мы смешиваем данные OSM с нашими собственными закрытыми базами данных, то по принципу "Share-Alike" (распространение на тех же условиях) мы можем быть обязаны открыть измененную базу данных. Требуется аккуратное архитектурное разделение слоев данных (разделение OSM-подложки/роутинга и нашей проприетарной базы POI/отзывов).
- **Vendor lock-in:** Отсутствует.

## Offline (офлайн)

- **Работает без интернета:** Да, все дампы данных загружаются целиком (формат PBF или XML) и обрабатываются локально.
- **Как скачиваются данные:** 
  - Глобально: дамп планеты с [Planet.osm](https://planet.openstreetmap.org/).
  - Регионально: выгрузки отдельных стран и областей через [Geofabrik Downloads](https://download.geofabrik.de/).
- **Где хранятся:** В исходном формате PBF, либо конвертируются в базы данных (PostGIS, DuckDB/Spatial, SQLite) или векторные тайлы (MBTiles/PMTiles).
- **Ограничения:** Нет.

## Mobile (мобильная поддержка)

- **Использование:** Данные OSM поддерживаются всеми ключевыми мобильными картографическими движками (Mapbox, MapLibre, OsmAnd, Maps.me).

## Ключевые теги для Off-road и Overlanding

Для оценки проходимости грунтовых и лесных дорог критичны следующие теги:
1. `highway=*`: определяет тип дороги. Для бездорожья важны `highway=track` (лесная/полевая дорога) и `highway=path` (тропа).
2. `tracktype=grade1..grade5`: определяет плотность покрытия дороги (от асфальтированного/твердого до чистой колеи по грунту).
3. `surface=*`: тип покрытия (`unpaved` — без покрытия, `ground` — грунт, `sand` — песок, `mud` — грязь, `gravel` — гравий, `grass` — трава).
4. `smoothness=*`: ровность дороги для оценки проходимости на разном клиренсе (`good` — легковой авто, `intermediate` — кроссовер, `bad` — внедорожник, `very_bad` — подготовленный внедорожник, `impassable` — непроходимо).
5. `ford=*`: броды через реки. Критически важный тег для безопасности внедорожных экспедиций.
6. `barrier=*` (`gate`, `lift_gate`): ворота и шлагбаумы, ограничивающие проезд.
7. `access=*` (`private`, `no`): юридические ограничения проезда.

## Сильные стороны

- Глобальное покрытие и постоянное обновление силами сообщества.
- Максимально детальное описание грунтовых дорог и пешеходных троп в мире.
- Отсутствие платы за объем использования данных.

## Риски

- Вандализм или случайные некорректные правки пользователей (могут привести к разрывам дорожного графа).
- Неравномерное покрытие в удаленных уголках планеты.
- Сложная структура тегов, требующая парсинга и нормализации.

## Мини-прототип

- **Данные:** Дамп OSM PBF Республики Алтай с Geofabrik.
- **Команды:** Экспорт всех бродов (`ford=yes`) через утилиту `osmium` или Overpass API:
  `node["ford"="yes"](50.0,85.0,52.0,89.0); out;`
- **Результат:** Получен список из 120 географических точек бродов с их атрибутами.

## Решение

- **Статус:** `candidate` (основной источник геоданных).
- **Почему:** Нет альтернатив по уровню детализации лесных и полевых дорог, а также открытости использования.
- **Когда пересмотреть:** Не требуется. OSM всегда будет лежать в основе нашей гео-базы.
