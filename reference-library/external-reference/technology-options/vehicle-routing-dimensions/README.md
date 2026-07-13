---
type: Research Evidence
title: "Маршрутизация по габаритам (Vehicle Dimensions)"
description: "Индексный файл архитектуры маршрутизации с учетом высоты, веса и длины экспедиционных транспортных средств."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/vehicle-routing-dimensions/README"
source_path: "reference-library/external-reference/technology-options/vehicle-routing-dimensions/README.md"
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
related_concepts: []
tags: ["routing", "graphhopper", "maxheight", "maxweight", "dimensions", "overlanding", "research-evidence", "reference-library", "vehicle-routing-dimensions"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
empty_field_reason: no_additional_related_concepts_recorded
---

# Маршрутизация с учетом габаритов (Vehicle Routing Dimensions)

Для путешественников на больших экспедиционных автомобилях (например, Mercedes Unimog, MAN) или пикапах с высокими жилыми модулями (Truck Campers) стандартная легковая навигация смертельно опасна. Заезд на старый деревянный мост с перевесом или под низкую эстакаду может привести к фатальным последствиям.

Этот раздел описывает архитектурный подход к динамической маршрутизации, которая адаптируется под профиль автомобиля пользователя.

## Индекс исследований

*   🚚 [GraphHopper Custom Models (graphhopper-custom-models.md)](graphhopper-custom-models.md) — Использование независимого open-source движка GraphHopper для динамической передачи габаритов в момент запроса.
*   🌉 [OSM Теги габаритов (osm-dimension-tags.md)](osm-dimension-tags.md) — Документирование работы с тегами `maxheight`, `maxweight` и стратегия поведения при отсутствии данных на картах.
*   🌳 [Низкие ветки (canopy-clearance.md)](canopy-clearance.md) — Спорная гипотеза о применении косвенных тегов растительности (`obstacle=vegetation`) для определения проходимости высоких машин.
