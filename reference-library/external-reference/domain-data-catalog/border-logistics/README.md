---
type: Research Evidence
title: "Логистика границ и бюрократия"
description: "Индексный файл исследований API и технологий для пересечения государственных границ, виз и таможни (Carnet de Passages)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/border-logistics/README"
source_path: "reference-library/external-reference/domain-data-catalog/border-logistics/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:border-logistics"]
evidence_tier: mixed
related_concepts: []
tags: ["borders", "customs", "visa", "carnet", "overlanding", "logistics", "research-evidence", "reference-library", "border-logistics"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
empty_field_reason: no_additional_related_concepts_recorded
---

# Логистика границ и бюрократия (Border Crossings & Permits)

В этом разделе собрана архитектура и исследования источников данных, связанных с пересечением государственных границ. В отличие от чистой картографии, здесь данные крайне фрагментированы, часто не имеют публичных API и требуют B2B-интеграций или собственной краудсорсинговой базы.

## Индекс исследований

*   📄 [Визовые требования (visa-requirements-api.md)](visa-requirements-api.md) — Анализ API агрегаторов (sherpa°, Travel Buddy AI) для проверки матриц "Паспорт + Страна".
*   📄 [Время ожидания на границах (border-wait-times.md)](border-wait-times.md) — Проблема отсутствия REST API у пограничных служб (например, CBP США) и парсинг XML/RSS фидов.
*   📄 [Carnet de Passages en Douane (carnet-de-passages.md)](carnet-de-passages.md) — Ограничения закрытой системы FIA/AIT и статичная архитектура валидации таможенных документов.
*   📄 [Краудсорсинг погранпереходов (crowdsourced-borders.md)](crowdsourced-borders.md) — Анализ монополии iOverlander и проектирование собственной модели User Generated Content (UGC) для отзывов о границах и коррупции.
