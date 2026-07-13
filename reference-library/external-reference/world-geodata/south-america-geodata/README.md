---
type: Research Evidence
title: "Южная Америка — геоданные (South America Geodata)"
description: "Обзор источников данных для оверлендинга по странам Южной Америки (Чили, Аргентина, Боливия, Перу)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/south-america-geodata/README"
source_path: "reference-library/external-reference/world-geodata/south-america-geodata/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:south-america-geodata"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/world-geodata/central-asia-geodata/README.md"]
tags: ["south-america", "chile", "argentina", "bolivia", "peru", "patagonia", "andes", "overlanding", "research-evidence", "reference-library", "south-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Южная Америка — геоданные (South America)

Южная Америка предлагает одни из самых экстремальных и живописных оверлендинг-маршрутов на планете: Патагония, горы Анды, пустыня Атакама и солончаки Альтиплано.

Ключевые вызовы для навигации: паромные переправы (фьорды Чили), гигантские расстояния гравийных трасс (Аргентина), социальные перекрытия дорог (Боливия, Перу) и экстремальная высотность.

## Содержание раздела

| Файл | Тема | Регион |
|---|---|---|
| [chile-patagonia-geodata.md](chile-patagonia-geodata.md) | Minvu Geoportal, MOP ArcGIS, Carretera Austral | Чили, Патагония |
| [argentina-geodata.md](argentina-geodata.md) | DNV Открытые данные, Ruta 40, ripio | Аргентина |
| [bolivia-peru-altiplano.md](bolivia-peru-altiplano.md) | ABC Blockade Tracker, солончак Уюни, высотность | Боливия, Перу |

## Технологическая специфика региона

1.  **ArcGIS Ecosystem:** Государственные учреждения стран Латинской Америки широко используют решения Esri. Большинство картографических данных отдается через ArcGIS REST Services.
2.  **Протесты и перекрытия (Blockades):** В Боливии и Перу это главный фактор логистики. Интеграция с трекерами блокировок дорог обязательна для безопасного планирования.
3.  **Переправы и фьорды:** В Чили маршрутизатор обязан поддерживать расписание паромов, иначе построение сквозного маршрута по Carretera Austral невозможно.
