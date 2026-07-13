---
type: Research Evidence
title: "Горные приюты и укрытия Европы (Alpine Huts)"
description: "Открытые базы данных горных хижин, приютов и биваков для маршрутизации."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/alpine-huts"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/alpine-huts.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:34:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:europe-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/north-america-geodata/usa-blm-recreation.md", "/reference-library/external-reference/world-geodata/europe-geodata/README.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Горные приюты и укрытия Европы (Alpine Huts)

В европейском оверлендинге и хайкинге горные приюты (Hütten, refuges, rifugi) являются критическими POI — местами ночёвки, водоснабжения и укрытия от непогоды. Единого API от альпийских клубов (DAV/SAC/ÖAV) не существует.

## 1. Refuges.info (открытая база)

*   **URL:** [refuges.info/api](https://www.refuges.info/api/)
*   **Покрытие:** Альпы, Пиренеи, Корсика и другие горные массивы Европы.
*   **API:** REST, без аутентификации. Запросы по bounding box (`/api/bbox`), по массиву (`/api/massif`), по ID точки (`/api/point`).
*   **Данные:** Координаты, тип (хижина/бивак/кемпинг), описание, фото, вместимость.
*   **Лицензия:** CC BY-SA 2.0 (собственные данные) + ODbL (данные из OSM).

## 2. OpenStreetMap (Overpass API)

*   **Теги:** `tourism=alpine_hut`, `tourism=wilderness_hut`.
*   **Метод:** Overpass API — стандартный инструмент для извлечения POI из OSM по Европе.
*   **Преимущество:** Глобальное покрытие, оффлайн-экспорт через Geofabrik.

## 3. Open Data Hub (Южный Тироль)

*   **URL:** [tourism.api.opendatahub.com](https://tourism.api.opendatahub.com/swagger/index.html)
*   **Регион:** Южный Тироль (Италия). Включает полные списки горных хижин с Swagger-документацией.

## Применение

Координаты приютов загружаются как POI-слой на карту. В adventure scoring приюты учитываются как точки эвакуации (safety waypoints) и альтернативные ночёвки при ухудшении погоды.
