---
type: Research Evidence
title: "Специфические POI (Вода, Газ, Механики)"
description: "Индексный файл исследований работы со специфическими точками интереса для автопутешественников."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/specific-poi/README"
source_path: "reference-library/external-reference/domain-data-catalog/specific-poi/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:specific-poi"]
evidence_tier: mixed
related_concepts: []
tags: ["poi", "water", "propane", "lpg", "mechanics", "overlanding", "ugc", "research-evidence", "reference-library", "specific-poi"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
empty_field_reason: no_additional_related_concepts_recorded
---

# Специфические POI для Overlanding (Вода, Газ, Механики)

Обычная навигация ищет кафе и заправки. Оверлендеру нужно знать, где набрать 100 литров питьевой воды, где заправить пропановый баллон для плиты и кто может заварить треснувшую раму. Этот раздел описывает архитектуру интеграции этих специфических баз данных.

## Индекс исследований

*   💧 [Питьевая вода (OSM) (potable-water-osm.md)](potable-water-osm.md) — Парсинг Overpass API, фильтрация воды и рендеринг источников на карте.
*   🔥 [Пропан и Автогаз (propane-lpg-refills.md)](propane-lpg-refills.md) — Разделение типов газа, интеграция API NREL (США) и парсинг баз топливных компаний.
*   🔧 [Краудсорсинг Механиков (mechanics-4x4-ugc.md)](mechanics-4x4-ugc.md) — Проектирование UGC-схемы для 4x4-мастерских, специализации по брендам и "посев" базы через Google Places.
*   💩 [RV Слив вод (rv-dump-stations.md)](rv-dump-stations.md) — Архитектура поиска точек слива серых и черных вод для больших автодомов (Vanlife).
