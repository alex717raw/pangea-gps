---
type: Research Evidence
title: "Оман — геоданные, вади и метеопредупреждения"
description: "Источники геоданных, информации о вади и опасных погодных явлениях Омана."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/middle-east-geodata/oman-geodata"
source_path: "reference-library/external-reference/world-geodata/middle-east-geodata/oman-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:44:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:middle-east-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/middle-east-geodata/README.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-stream-gauge.md"]
tags: ["research-evidence", "reference-library", "middle-east-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Оман — геоданные, вади и метеопредупреждения

Оман — культовое направление мирового оверлендинга: горы Хаджар, пустыня Руб-эль-Хали, каньоны вади. Главная опасность — внезапные паводки (flash floods) в вади, когда сухое русло за минуты превращается в бурный поток.

## 1. NCSI (Национальный центр статистики и информации)

*   **Портал:** [data.gov.om](https://data.gov.om) — национальный портал открытых данных.
*   **API:** Pivot API — статистика, демография, жильё.
*   **Климатические данные:** Температура, влажность, осадки — исторические данные в JSON/CSV.

## 2. NSGIA (Национальная геодезическая служба)

*   **Организация:** National Survey and Geospatial Information Authority.
*   **Геопортал:** [nsaomangeoportal.gov.om](https://nsaomangeoportal.gov.om) — национальная база геоданных.
*   **Стандарты:** ArcGIS REST API, OGC-совместимые сервисы.

## 3. MOHUP (Министерство жилья и градостроительства)

*   **Open Data:** [housing.gov.om](https://www.housing.gov.om) — землепользование, градостроительные данные.
*   **Форматы:** CSV, XML, JSON.

## 4. Метеорология и предупреждения о паводках

*   **CAA / Oman Meteorology:** Управление гражданской авиации — официальный источник метеоданных и предупреждений.
*   **Система:** Национальная мультиопасная система раннего предупреждения (Multi-Hazard Early Warning).
*   **Протокол:** **CAP (Common Alerting Protocol)** — стандарт для машиночитаемых предупреждений.
*   **API:** ❌ Публичного REST API нет. Предупреждения через мобильное приложение CAA и веб-портал.
*   **Альтернатива:** OpenWeather One Call 4.0 — передаёт государственные алерты (включая пыльные бури и паводки) через свой API.

## 5. Данные о вади (гидрография)

*   **OSM:** Overpass API — фильтр `waterway=wadi` в bounding box Омана.
*   **HDX:** [Humanitarian Data Exchange](https://data.humdata.org) — датасет «Oman Waterways» (GeoJSON, Shapefile) для моделирования паводковых зон.

## 6. Оффроуд-треки

*   **OSM + Geofabrik:** Основной источник дорожной сети.
*   **HDX:** Датасет «Oman Road Surface» — ИИ-классификация покрытия (асфальт vs грунт).
*   **Краудсорс:** GPX-треки от сообщества (Carnity, Dunes to Glaciers). Нет единого открытого API.

## Применение

Приложение объединяет метеоалерты CAP (через OpenWeather) с OSM-данными о вади: если в зоне маршрута прогнозируются сильные осадки, движок автоматически помечает все пересечения вади как «опасные» и предлагает альтернативный маршрут по возвышенностям.
