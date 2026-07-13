---
type: Research Evidence
title: "Лесные пожары и угрозы (Wildfire Data)"
description: "Геоданные и API о действующих лесных пожарах для безопасной маршрутизации."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-wildfire"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-wildfire.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:25:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/weather/README.md"]
tags: ["research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Лесные пожары (Wildfire Hazards)

Лесные пожары — критическая угроза безопасности в оверлендинге. Динамические слои пожаров используются для запрета маршрутизации сквозь опасные участки (Polygon Avoidance).

## NIFC Open Data (National Interagency Fire Center)
[NIFC Open Data](https://data-nifc.opendata.arcgis.com/) — официальный портал США (ArcGIS Hub), агрегирующий данные Межведомственного центра пожарной охраны.

*   **API-интерфейс:** Данные распространяются через открытые **ArcGIS REST API** (Feature Services).
*   **Ключевые наборы данных:**
    *   **Current Wildfire Perimeters:** Геометрия (полигоны) активных пожаров, обновляемая в режиме реального времени.
    *   **Incident Locations:** Точечные очаги возгораний.
*   **Интеграция:** Разработчики могут напрямую делать HTTP REST запросы (с форматом `f=geojson` или `f=json`) для извлечения геометрии пожаров по Bounding Box или фильтровать активные инциденты.
*   **Преимущества:** Высочайшая точность, стандартизация по протоколу IRWIN (Integrated Reporting of Wildfire Information) и отсутствие лицензионных ограничений для разработчиков (при условии атрибуции).

Данные полигоны пожаров конвертируются в "Keep Out" зоны для движков GraphHopper/OSRM.
