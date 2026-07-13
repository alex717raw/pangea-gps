---
type: Research Evidence
title: "Спутниковые коммуникации (Satellite Comms)"
description: "Индексный файл исследований интеграции со спутниковыми провайдерами (Starlink, Garmin inReach) и нативными функциями смартфонов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/satellite-comms/README"
source_path: "reference-library/external-reference/technology-options/satellite-comms/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:satellite-comms"]
evidence_tier: mixed
related_concepts: []
tags: ["satellite", "starlink", "garmin", "inreach", "sos", "communications", "research-evidence", "reference-library", "satellite-comms"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
empty_field_reason: no_additional_related_concepts_recorded
---

# Спутниковые коммуникации и SOS (Satellite Comms)

Выезд за пределы сотового покрытия (Off-grid) — это базовая ситуация в оверлендинге. Пользователи полагаются на спутниковые технологии для навигации, связи и безопасности. Этот раздел описывает архитектуру взаимодействия нашего приложения с экосистемами спутниковой связи.

## Индекс исследований

*   📄 [Интеграция со Starlink (starlink-local-grpc.md)](starlink-local-grpc.md) — Опрос локального gRPC-интерфейса роутеров Starlink.
*   📄 [Трекеры Garmin inReach (garmin-inreach-ipc.md)](garmin-inreach-ipc.md) — Архитектура работы с трекингом пользователей (MapShare KML) в условиях закрытого B2B API (IPC).
*   📄 [Нативный спутник Android 15 / iOS 18 (android15-ios18-satellite.md)](android15-ios18-satellite.md) — Распознавание режима "Constrained Network" и особенности системных спутниковых API.
