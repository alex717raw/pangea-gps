---
type: Research Evidence
title: "ИИ-классификация дорожного покрытия (HDX)"
description: "Оценка качества и типа покрытия грунтовых дорог на основе машинного обучения и спутниковых снимков Sentinel-2."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-satellite-routing/surface-classification-hdx"
source_path: "reference-library/external-reference/technology-options/ai-satellite-routing/surface-classification-hdx.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:ai-satellite-routing"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/ai-satellite-routing/README.md"]
tags: ["research-evidence", "reference-library", "ai-satellite-routing"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# ИИ-классификация дорожного покрытия (Surface Classification)

Многие грунтовые дороги в OSM замаплены просто как `highway=track` без указания тега `surface` (покрытие) или `smoothness` (гладкость). Это делает невозможным автоматический расчет времени в пути (маршрутизатор не знает, гравий это или грязь).

## Технология и первоисточники
*   **Первоисточник:** Датасеты на базе машинного обучения, публикуемые на платформе ООН [Humanitarian Data Exchange (HDX)](https://data.humdata.org/).
*   **Технология:** Исследователи берут геометрию существующих дорог из OSM и "накладывают" её на спутниковые снимки **Sentinel-2**. Далее обучаются модели (Random Forest, CNN), которые анализируют спектральные характеристики пикселей дороги.
*   **Результат:** Модель присваивает каждому сегменту вероятность типа покрытия (например, вероятность 85%, что это `unpaved/dirt`).

## Применение для оверлендинга
Мы можем интегрировать данные из открытых ИИ-классификаторов покрытия (доступных на HDX для таких стран, как Монголия или Африка) в наш движок маршрутизации:
1. **Цветовая кодировка:** Раскрашивать маршрут (зеленый — асфальт, желтый — грейдер, красный — степь).
2. **Весовые коэффициенты:** Автоматически понижать скорость прохождения участков (Cost Factor) в движках (OSRM/GraphHopper), если ИИ помечает покрытие как потенциально непроходимое.
