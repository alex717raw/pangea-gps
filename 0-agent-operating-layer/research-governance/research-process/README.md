---
type: Research Process
title: Исследовательский процесс (Research Process)
description: Методология и стандарты проведения исследований и ведения базы знаний в репозитории.
status: stable
authority: stable_contract
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: 0-agent-operating-layer/research-governance/research-process/README
source_path: 0-agent-operating-layer/research-governance/research-process/README.md
owner: project_owner
maintainer: project_team
audience: coding_agent
created: 2026-07-07
timestamp: 2026-07-07T23:10:00Z
last_reviewed: 2026-07-07
lifecycle: durable_policy
risk_scope: low
framework_levels: [0]
source_ids: [legacy-research-process]
evidence_tier: not_applicable
related_concepts:
  - /0-agent-operating-layer/research-governance/research-process/technology-card-template.md
tags: [research, methodology, standard, template]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Процесс ресерча

Каждая технология изучается одинаково, чтобы решения было легко сравнивать.

## Статусы

- `todo` — не изучено.
- `reading` — читаем документацию.
- `prototype` — есть минимальный прототип.
- `benchmark` — есть сравнение по скорости, размеру, качеству.
- `candidate` — можно использовать в продукте.
- `rejected` — не подходит, причина записана.

## Карточка технологии

Использовать единственный [шаблон карточки технологии](technology-card-template.md); не копировать его в методологию.

## Правила

1. В карточке всегда указывать дату проверки.
2. Отличать confirmed (подтверждено) от inference (вывод).
3. Не выбирать технологию без прототипа на реальных данных.
4. Для карт всегда проверять лицензию, атрибуцию и offline limits (офлайн-ограничения).
5. Для погоды всегда показывать возраст данных и регион покрытия.
