---
type: Research Evidence
title: "Поиск стоянок и кемпингов (Camping Sites)"
description: "Индексный файл архитектуры поиска мест для ночевок, дикого кемпинга и парковок для оверлендеров."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/camping-sites/README"
source_path: "reference-library/external-reference/domain-data-catalog/camping-sites/README.md"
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
related_concepts: []
tags: ["camping", "dispersed camping", "blm", "usfs", "osm", "ioverlander", "research-evidence", "reference-library", "camping-sites"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
empty_field_reason: no_additional_related_concepts_recorded
---

# Поиск стоянок (Кемпинги, BLM, Дикая природа)

Для оверлендеров безопасное место для ночевки (будь то дикая природа или оборудованный кемпинг) — это критическая ежедневная потребность. Существующие популярные сервисы (iOverlander, Park4Night) обладают огромной базой, но являются закрытыми системами (walled gardens), которые нельзя легально интегрировать в сторонние приложения. 

Этот раздел описывает независимую архитектуру агрегации данных о стоянках на основе государственных геоданных, открытой картографии и краудсорсинга.

## Индекс исследований

*   🚫 [Ограничения коммерческих баз (ioverlander-park4night-limitations.md)](ioverlander-park4night-limitations.md) — Документирование отсутствия B2B API у iOverlander и Park4Night и обоснование необходимости независимой базы.
*   🌲 [Государственные данные США: BLM & USFS (us-public-lands.md)](us-public-lands.md) — Интеграция открытых полигонов Public Lands Access Data (PLAD) для легального "дикого" кемпинга в Северной Америке.
*   🗺️ [Глобальные теги OSM (osm-camping-tags.md)](osm-camping-tags.md) — Парсинг туристических тегов OpenStreetMap для глобального покрытия.
*   👥 [Архитектура Краудсорсинга (ugc-campsite-architecture.md)](ugc-campsite-architecture.md) — Схема добавления новых стоянок пользователями (UGC), ручная пре-модерация и гипотеза по решению проблемы "пустого старта" (Cold Start Problem).
