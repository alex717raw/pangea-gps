---
type: Research Evidence
title: "Радарная навигация (SAR) в пустынях"
description: "Использование радарных спутниковых снимков Sentinel-1 для обнаружения колей в песках и условиях плохой видимости."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-satellite-routing/sar-desert-navigation"
source_path: "reference-library/external-reference/technology-options/ai-satellite-routing/sar-desert-navigation.md"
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

# Радарная навигация (SAR) в пустынях

В пустынях (ОАЭ, Оман, Сахара) оптические спутники часто бесполезны: песчаные колеи сливаются с фоном, а пыльные бури (Shamal) блокируют видимость.

## Технология и первоисточники
*   **Первоисточник:** Данные спутников **Copernicus Sentinel-1** (ESA), оснащенных радаром с синтезированной апертурой (SAR).
*   **Специфика:** Радар излучает радиоволны и фиксирует отраженный сигнал (Backscatter). Радиоволны проникают сквозь пыль и облака.
*   **Анализ:** Уплотненный колесами внедорожников песок отражает радарный сигнал иначе, чем рыхлые барханы вокруг. Сопоставляя радарные снимки за разные периоды (Multi-temporal SAR), ИИ может выявлять изменения в структуре поверхности и находить свежие колеи.

## Применение для оверлендинга
Данная технология подходит для экстремальных экспедиций:
1. **Поиск «живых» маршрутов:** Анализ свежих радарных снимков Sentinel-1 позволяет определить, ездил ли кто-то через определенный участок пустыни за последнюю неделю.
2. **Безопасность:** Позволяет обходить зыбучие пески и находить зоны с более плотным грунтом (например, высохшие солончаки), которые выглядят "гладкими" на радарных снимках.
