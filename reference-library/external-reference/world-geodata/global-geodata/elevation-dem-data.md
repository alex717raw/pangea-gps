---
type: Research Evidence
title: "Данные рельефа и высот (DEM & Elevation Data)"
description: "Анализ независимых источников цифровых моделей рельефа (DEM) для 3D визуализации и расчета уклонов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/elevation-dem-data"
source_path: "reference-library/external-reference/world-geodata/global-geodata/elevation-dem-data.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:20:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/world-geodata/global-geodata/offline-map-data.md", "/reference-library/external-reference/technology-options/ai-geo/adventure-scoring.md"]
tags: ["cartography", "dem", "elevation", "terrain", "mapzen", "copernicus", "open-data", "research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Данные рельефа и высот (DEM)

Цифровые модели рельефа (Digital Elevation Models — DEM) необходимы для расчета уклонов дорог на бездорожье, оценки безопасности (сели, лавины), а также построения красивых оффлайн-карт с 3D-тенями (hillshade).

---

## 1. Mapzen Terrain Tiles (AWS Open Data)

Глобальный агрегированный набор данных высот, оптимизированный под тайловую структуру.

- **Формат:** Растровые тайлы PNG (в кодировке Terrain-RGB) и GeoTIFF, разбитые по стандартной сетке Web Mercator `{z}/{x}/{y}`.
- **Хранение:** Доступен как публичный датасет на AWS S3 в бакете `s3://elevation-tiles-prod/`.
- **Использование в проекте:** Оффлайн-рендеринг рельефа. В Terrain-RGB высота кодируется в цветах пикселей по формуле:
  $$\text{Elevation (m)} = -10000 + (R \cdot 256 \cdot 256 + G \cdot 256 + B) \cdot 0.1$$
  Это позволяет мобильному приложению мгновенно получать высоту любой точки при оффлайн-декодировании тайла.

---

## 2. Copernicus DEM (GLO-30 / GLO-90)

Глобальная модель высот земной поверхности от Европейского космического агентства (ESA).

- **Разрешение:** GLO-30 (30 метров на пиксель), GLO-90 (90 метров).
- **Формат:** Cloud Optimized GeoTIFF (COG), хостится на AWS S3 (`s3://copernicus-dem-30m/`).
- **Использование в проекте:** Это наиболее точный и чистый глобальный источник высот для регионов за пределами США (включая Европу, Австралию, Азию). COG-формат позволяет скачивать и кэшировать только нужные фрагменты файлов без загрузки гигабайтных массивов целиком.

---

## 3. USGS Elevation Point Query Service (EPQS)

Государственный точечный веб-сервис от Геологической службы США (USGS).

- **Суть:** REST API для получения высоты одной точки по широте и долготе.
- **Использование в проекте:** Используется для онлайн-калибровки барометров на мобильных устройствах или быстрой проверки высоты стоянки по координатам при наличии сети.
