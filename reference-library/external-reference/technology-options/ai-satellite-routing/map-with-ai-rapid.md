---
type: Research Evidence
title: "Map With AI и RapiD (Meta)"
description: "Интеграция открытых ИИ-моделей Meta и редактора RapiD для извлечения предсказанных грунтовых дорог и добавления их в маршрутизацию."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-satellite-routing/map-with-ai-rapid"
source_path: "reference-library/external-reference/technology-options/ai-satellite-routing/map-with-ai-rapid.md"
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

# Map With AI и RapiD (Meta)

**Map With AI** — это инициатива компании Meta (Facebook), направленная на автоматическое добавление отсутствующих дорог на карты OpenStreetMap с использованием компьютерного зрения и спутниковых снимков высокого разрешения (Maxar).

## Технология и первоисточники
*   **Первоисточник:** [Map With AI (Meta)](https://mapwith.ai/)
*   **Инструмент:** [RapiD Editor](https://rapideditor.org/) — форк официального редактора iD для OSM, специально разработанный для работы с ИИ-подсказками.
*   **Суть работы:** Модель на базе машинного обучения анализирует снимки и генерирует вероятные геометрии дорог. Эти векторы (обычно отображаются фиолетовым цветом) накладываются поверх снимка. Пользователь визуально валидирует предсказание и в один клик добавляет геометрию в основную базу OSM.

## Применение для оверлендинга
Главная проблема степных регионов (Монголия, Центральная Азия) — множество колей, которых нет в OSM.
Вместо того чтобы вручную рисовать их в RapiD, мы можем программно обращаться к датасетам (ML Road Predictions), сгенерированным Meta, и:
1. Подтягивать слой "ИИ-предсказанных дорог" в наше приложение в виде полупрозрачного векторного слоя.
2. Дать возможность оверлендерам использовать эти треки как референс при движении по степи без официальных дорог.
