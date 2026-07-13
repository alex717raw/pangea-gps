---
type: Research Evidence
title: "Государственные данные США (BLM & USFS)"
description: "Архитектура интеграции открытых кадастровых данных (ArcGIS) для поиска зон дикого кемпинга на государственных землях США."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/camping-sites/us-public-lands"
source_path: "reference-library/external-reference/domain-data-catalog/camping-sites/us-public-lands.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:camping-sites"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/domain-data-catalog/camping-sites/README.md"]
tags: ["blm", "usfs", "dispersed camping", "public lands", "arcgis", "gis", "research-evidence", "reference-library", "camping-sites"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Государственные данные США (BLM & USFS)

В США (и частично в Канаде) оверлендинг опирается на систему открытых государственных земель, где официально разрешен бесплатный дикий кемпинг (Dispersed Camping). Ключевыми управляющими агентствами являются:
*   **BLM** (Bureau of Land Management)
*   **USFS** (U.S. Forest Service / National Forests)

Вместо того чтобы полагаться на точечные координаты от пользователей, мы можем интегрировать официальные границы этих земель, показывая пользователю огромные полигоны, где он может легально остановиться на ночевку.

## Источники данных

Оба ведомства предоставляют открытые порталы геоданных на базе ESRI ArcGIS Hub.

1.  **BLM Geospatial Business Platform Hub:**
    *   Предоставляет *Public Lands Access Data (PLAD)*.
    *   Предоставляет *BLM National Recreation Site Points & Polygons* (для развитых кемпингов).
2.  **U.S. Forest Service - Geospatial Data Discovery:**
    *   Предоставляет слои *Recreation Sites* и *Recreation Opportunities*.
    *   Содержит границы национальных лесов.

## Архитектура интеграции

### 1. ArcGIS REST API (GeoServices)
Бекенд нашего приложения не скачивает гигабайты шейпфайлов (Shapefiles) вручную. Мы подключаемся к **ArcGIS REST API** endpoints, которые предоставляются обоими ведомствами.
Это позволяет:
*   Синхронизировать данные еженедельно или ежемесячно (данные USFS часто обновляются в ночное время).
*   Запрашивать данные в формате GeoJSON для рендеринга на клиенте.

### 2. Полигональный рендеринг (Vector Tiles)
Поскольку границы BLM и USFS огромны (занимают значительную часть западных штатов США), сырой GeoJSON будет слишком тяжелым для мобильного клиента. 
*   **Пайплайн:** Бекенд скачивает полигоны государственных земель (через REST API или скачивая File Geodatabase) -> Конвертирует в векторные тайлы (Vector Tiles - PMTiles или MBTiles) -> Отдает клиенту.
*   **UI:** В приложении эти земли подсвечиваются полупрозрачной цветовой заливкой (например, светло-зеленый для USFS, песочный для BLM). Пользователь четко видит границу, где заканчивается частная собственность (Private Property) и начинается зона свободного кемпинга.

### 3. Точечные данные (Развитые кемпинги)
На государственных землях также есть платные/оборудованные кемпинги. Эти точки (Recreation Sites) выгружаются как точечные объекты (Points) и отображаются на карте отдельными иконками. В их метаданных (attributes) содержатся сведения о наличии столов, кострищ (fire rings) и туалетов.
