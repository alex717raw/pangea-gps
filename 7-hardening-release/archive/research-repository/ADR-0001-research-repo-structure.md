---
type: OKF Concept
title: ADR-0001: Структура репозитория для исследований
description: Решение о структурировании папок и файлов в репозитории для проведения исследований.
status: stable
authority: stable_contract
okf_version: "0.1-draft"
profile_id: ai-mentor-okf-guardian-v1
profile_version: "1.0.0"
concept_id: docs/07-decisions/ADR-0001-research-repo-structure
source_path: docs/07-decisions/ADR-0001-research-repo-structure.md
owner: project_owner
maintainer: project_team
audience: coding_agent
created: 2026-07-07
timestamp: 2026-07-07T23:10:00Z
last_reviewed: 2026-07-07
lifecycle: durable_policy
risk_scope: low
framework_levels: [7]
source_ids: []
evidence_tier: not_applicable
related_concepts: []
tags: [adr, architecture, decision, repository-structure]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# ADR-0001: Структура репозитория для исследований

Дата: 2026-07-07

## Контекст

Репозиторий нужен для поиска технологий мобильных приложений про картографию, overlanding, off-road, погоду, треки, маршруты и будущую экосистему Adventure Travel.

## Решение

Разделить материалы по доменам:

- company (компания)
- product strategy (продуктовая стратегия)
- cartography (картография)
- routing/navigation (маршрутизация/навигация)
- weather (погода)
- competitors (конкуренты)
- research process (процесс исследования)
- decisions (решения)
- AI geo (ИИ и гео)
- market (рынок)

## Причины

1. Исследования не смешиваются с прототипами.
2. Документация по картам, погоде и конкурентам лежит отдельно.
3. Будущие решения можно фиксировать через ADR (Architecture Decision Record, запись архитектурного решения).
4. Репозиторий готов к прототипам в `experiments`, данным в `data` и утилитам в `scripts`.

## Последствия

- Любая новая технология получает карточку по шаблону.
- Большие внешние данные не коммитятся в репозиторий.
- Ссылки на документацию обновляются при каждом новом срезе ресерча.

