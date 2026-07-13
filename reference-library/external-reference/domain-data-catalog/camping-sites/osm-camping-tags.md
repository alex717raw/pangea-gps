---
type: Research Evidence
title: "Глобальные теги OSM (Camping)"
description: "Архитектура извлечения данных о кемпингах и диких стоянках из OpenStreetMap."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/camping-sites/osm-camping-tags"
source_path: "reference-library/external-reference/domain-data-catalog/camping-sites/osm-camping-tags.md"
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
tags: ["osm", "camping", "overpass", "tourism", "camp_site", "research-evidence", "reference-library", "camping-sites"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Глобальные теги OSM (Camping)

За пределами США (где нет огромных полигонов BLM), основным источником базовых данных (Fallback layer) выступает OpenStreetMap (OSM). В отличие от коммерческих приложений, OSM легально и бесплатно покрывает весь мир.

## Ключевые теги для парсинга (Overpass API)

Бекенд приложения использует Overpass API (или обрабатывает planet.osm.pbf напрямую) для извлечения следующих объектов:

### Основные теги (Primary)
*   `tourism=camp_site` — Стандартный, наиболее распространенный тег для обозначения любой территории, где можно разбить лагерь (с палаткой, караваном или автодомом).
*   `tourism=caravan_site` — Оборудованные стоянки специально для автодомов (RV Parks). Обычно подразумевают наличие инфраструктуры (слив воды, электричество).
*   `camp_site=basic` — Тег, часто используемый для обозначения диких (dispersed) необорудованных стоянок.

### Субтеги инфраструктуры (Amenities)
Помимо самих точек, мы извлекаем связанные субтеги для формирования карточки места:
*   `power_supply=yes/no` (Наличие электричества для автодомов, Shore power)
*   `sanitary_dump_station=yes/no` (Наличие слива черной воды)
*   `drinking_water=yes/no` (Доступ к питьевой воде)
*   `shower=yes/no`
*   `toilets=yes/no`

### Индикаторы дикого кемпинга
В Европе и Азии часто используют комбинации тегов для диких стоянок:
*   `impromptu=yes` — Стихийная стоянка.
*   `fee=no` — Бесплатно.

## Архитектура обновления
Поскольку кемпинги открываются и закрываются, база данных обновляется:
1.  **Синхронизация:** Ежемесячный экспорт (diff) из OSM.
2.  **Обогащение (Enrichment):** Точки из OSM переносятся в нашу внутреннюю базу данных. Если наш пользователь оставляет отзыв или фотографию для OSM-точки, этот контент (UGC) сохраняется на нашем бекенде и "привязывается" к ID точки из OSM, обогащая ее.
