---
type: Research Evidence
title: "Низкие ветки (Canopy Clearance Hypothesis)"
description: "Спорная гипотеза о применении косвенных тегов растительности для маршрутизации высоких автомобилей в лесу."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/vehicle-routing-dimensions/canopy-clearance"
source_path: "reference-library/external-reference/technology-options/vehicle-routing-dimensions/canopy-clearance.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:vehicle-routing-dimensions"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/vehicle-routing-dimensions/README.md"]
tags: ["canopy", "branches", "vegetation", "hypothesis", "osm", "research-evidence", "reference-library", "vehicle-routing-dimensions"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Низкие ветки (Canopy Clearance Hypothesis)

Одной из самых раздражающих проблем для высоких автодомов (Truck Campers) и высоких экспедиционных автомобилей являются низко висящие ветки на лесных дорогах. Они могут сорвать солнечные панели с крыши или пробить пластиковые окна жилого модуля (Acryl Windows).

В OpenStreetMap не существует стандартизированного тега для обозначения высоты "лесного купола" (Canopy Clearance).

## Описание гипотезы (Спорная/Ненадежная)

Изначально предполагалось, что роутер может парсить косвенные теги:
*   `obstacle=vegetation`
*   `overgrown=yes`
*   `trail_visibility=bad`

И накладывать на эти участки дорог математические штрафы (penalties) в GraphHopper, если высота машины пользователя превышает 2.5 метра.

### Почему гипотеза признана ненадежной
По итогам анализа было решено присвоить этой идее статус **ни к чему не обязывающей гипотезы**. 
1.  **Хаотичное покрытие:** Тег `overgrown=yes` используется мапперами очень субъективно. То, что "заросло" для легковой машины, может быть абсолютно нормально проходимо для Unimog с силовым бампером (веткорезами).
2.  **Ложные срабатывания (False Positives):** Штрафование таких дорог приведет к тому, что роутер начнет строить огромные абсурдные объезды по асфальту, ломая саму суть оверлендинга.

### Текущий статус
На этапе MVP функционал парсинга веток **не реализуется**. В будущем проблема может быть решена путем машинного обучения (анализ спутниковых снимков высокого разрешения для определения плотности леса вдоль `track` дорог), но не путем парсинга субъективных текстовых тегов OSM.
