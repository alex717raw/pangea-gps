---
type: Research Evidence
title: "Нейросети для экстракции бездорожья"
description: "Модели U-Net и DeepLabV3+ для семантической сегментации и создания маршрутизируемых графов из спутниковых снимков."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-satellite-routing/neural-networks-offroad"
source_path: "reference-library/external-reference/technology-options/ai-satellite-routing/neural-networks-offroad.md"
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

# Нейросети (U-Net, DeepLab) для экстракции бездорожья

Поиск и оцифровка неофициальных грунтовых дорог (informal roads) — сложная задача компьютерного зрения. Эти дороги тонкие, прерывистые и часто скрыты деревьями.

## Технология и первоисточники
*   **Архитектуры:** Исследования (например, публикуемые в журналах *Remote Sensing* и *IEEE*) чаще всего опираются на архитектуры **U-Net** или **DeepLabV3+**.
*   **Особенность подхода:** Вместо классической сегментации "по пикселям", передовые подходы используют "совместное обучение" (Joint Learning), когда нейросеть предсказывает не только факт наличия дороги в пикселе, но и её **направление** (ориентацию).
*   **Графовая оптимизация:** Выход нейросети (пиксельная маска) прогоняется через алгоритмы скелетизации, которые достраивают разрывы в колее, превращая её в полноценный граф.

## Применение для оверлендинга
В рамках собственных R&D (раздел `experiments`) мы можем:
1. Взять открытую архитектуру U-Net.
2. Взять тайл спутникового снимка проблемного региона.
3. Прогнать его через модель и программно (с помощью GDAL/OGR) сгенерировать векторный файл (.geojson) с найденной степной колеей.
4. Скопировать этот файл в мобильное устройство как трек для навигации.
