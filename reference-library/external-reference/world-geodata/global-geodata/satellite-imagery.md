---
type: Research Evidence
title: "Спутниковые снимки реального времени (Satellite Imagery APIs)"
description: "B2D платформы для получения свежих спутниковых снимков высокого разрешения."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/satellite-imagery"
source_path: "reference-library/external-reference/world-geodata/global-geodata/satellite-imagery.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:25:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md"]
tags: ["research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Спутниковые снимки (Satellite Imagery)

В оверлендинге базовые спутниковые слои Google или Mapbox часто устаревают на 2-5 лет. Для оценки свежих разливов рек, снежников или состояния лесовозных дорог требуются актуальные снимки с задержкой в несколько дней.

## Sentinel Hub API
Sentinel Hub — мощный облачный RESTful сервис (B2D), позволяющий разработчикам скачивать, обрабатывать и рендерить спутниковые данные (в первую очередь от аппаратов Sentinel и Landsat) без необходимости скачивать сырые терабайты из архивов ESA/NASA.

*   **Данные:** Sentinel-2 (мультиспектральные снимки, разрешение ~10м, обновление каждые 5 дней по всему миру), Landsat 8/9, MODIS.
*   **Возможности API:**
    *   **Catalog API (STAC):** Поиск снимков заданного квадрата координат с фильтрацией по проценту облачности и дате.
    *   **Process API / OGC (WMS/WMTS):** Запрос "на лету" отрендеренных тайлов (True Color) для наложения прямо в Mapbox/MapLibre GL JS, либо запрос мультиспектральных индексов (например, NDVI для оценки проходимости болот).
*   **Применение:** Пользователь приложения нажимает "Загрузить свежий снимок" для квадрата 10x10 км, приложение по API Sentinel Hub скачивает безоблачный тайл недельной давности для оффлайн-кэширования.
