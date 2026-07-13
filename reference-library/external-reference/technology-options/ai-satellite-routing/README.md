---
type: Research Evidence
title: "ИИ и спутниковый анализ для оффлайн-навигации"
description: "Раздел, посвященный использованию машинного обучения для экстракции грунтовых дорог и анализа покрытий из спутниковых снимков для пополнения оффлайн-карт."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-satellite-routing/README"
source_path: "reference-library/external-reference/technology-options/ai-satellite-routing/README.md"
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
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/ai-geo/offline-ai-routing.md", "/reference-library/external-reference/world-geodata/central-asia-geodata/mongolia-steppe-geodata.md"]
tags: ["ai", "machine-learning", "satellite-imagery", "osm", "offroad", "routing", "research-evidence", "reference-library", "ai-satellite-routing"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# ИИ и спутниковый анализ для оффлайн-навигации

Этот раздел посвящен интеграции алгоритмов искусственного интеллекта и спутниковых снимков для решения главной проблемы экстремального оверлендинга: **отсутствия актуальных данных о грунтовых дорогах (informal roads, dirt tracks) в базовых картах (OSM)**.

В пустынях, степях и горах дороги часто меняют русло. Регулярный анализ спутниковых снимков (Sentinel-2, SAR) позволяет предсказывать проходимость и тип поверхности (асфальт/грунт) до того, как машина окажется на маршруте.

## Содержание раздела

| Файл | Описание |
|---|---|
| [map-with-ai-rapid.md](map-with-ai-rapid.md) | Интеграция открытых ИИ-моделей Meta (Map With AI) и редактора RapiD |
| [surface-classification-hdx.md](surface-classification-hdx.md) | Оценка типа покрытия грунтовых дорог на основе снимков Sentinel-2 (HDX) |
| [sar-desert-navigation.md](sar-desert-navigation.md) | Использование радарных снимков Sentinel-1 для обнаружения колей в песках |
| [neural-networks-offroad.md](neural-networks-offroad.md) | Модели U-Net и DeepLabV3+ для создания графов бездорожья |
