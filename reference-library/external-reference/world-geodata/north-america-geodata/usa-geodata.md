---
type: Research Evidence
title: "США — Обзор геоданных (USA Geodata)"
description: "Навигация по США, интеграция с федеральными ведомствами (USFS, BLM) и специфика регионов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-geodata"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/north-america-geodata/README.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-mvum-roads.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-blm-recreation.md"]
tags: ["research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# США — Картография и Геоданные

США обладают уникальной системой управления общественными землями (Public Lands), что делает страну одним из лучших мест для легального оффроуда и кемпинга (Dispersed Camping).

## 1. Фундамент: USFS и MVUM

Главный инструмент для легального перемещения по национальным лесам (National Forests) — это **Motor Vehicle Use Maps (MVUM)**. 
Движок маршрутизатора обязан сверять графы OSM с полигонами и линиями MVUM, чтобы не проложить маршрут там, где движение моторизованного транспорта запрещено, иначе пользователю грозит федеральный штраф.
*   👉 **Подробные алгоритмы парсинга:** [usa-mvum-roads.md](usa-mvum-roads.md)

## 2. Общественные земли (BLM) и Кемпинги

Около 245 миллионов акров земли управляются **Bureau of Land Management (BLM)**, в основном на западе США.
Эти земли идеальны для дикого кемпинга, но навигатор должен визуально отрисовывать границы BLM, чтобы пользователь не оказался на частной территории. Для платных и обустроенных кемпингов (National Parks) используется RIDB API.
*   👉 **Подробности интеграции POI:** [usa-blm-recreation.md](usa-blm-recreation.md)

## 3. Специфика регионов

*   **Пустыни Юго-Запада (Юта, Невада, Аризона):** Навигатор должен учитывать предупреждения о "Flash Floods" (внезапных наводнениях) при прокладке маршрутов по руслам пересохших рек (washes).
*   **Скалистые горы (Колорадо, Монтана):** Высокие перевалы часто закрыты с октября по июнь из-за снега. Маршрутизатор должен интегрировать API департаментов транспорта (DOT 511 API).
*   **Аляска:** Ограниченная дорожная сеть. Огромное значение имеют гравийные магистрали (например, Dalton Highway), где расчет расхода топлива (POI заправок) становится критически важной задачей алгоритма.
