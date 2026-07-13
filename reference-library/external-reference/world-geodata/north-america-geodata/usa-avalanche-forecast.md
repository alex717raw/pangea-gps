---
type: Research Evidence
title: "Лавинная опасность (Avalanche Forecast Data)"
description: "Источники данных о лавинном прогнозе для горных маршрутов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-avalanche-forecast"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-avalanche-forecast.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:28:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/weather/README.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-snowpack-data.md"]
tags: ["research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Лавинная опасность (Avalanche Forecast)

Горные перевалы и каньоны в зимний/весенний сезон могут подвергаться лавинной опасности. Даже автомобильные маршруты проходят через лавиноопасные зоны (например, перевалы в Колорадо, Юте, Монтане).

## Avalanche.org (National Avalanche Center API)

[Avalanche.org](https://avalanche.org/) — централизованный портал, агрегирующий прогнозы от ~20 региональных лавинных центров по всей территории США.

*   **API:** Публичный REST API, возвращающий ежедневные прогнозы лавинной опасности (шкала 1–5) по регионам.
*   **Документация:** На GitHub: `NationalAvalancheCenter/Avalanche.org-Public-API-Docs`.
*   **Обновление:** Прогнозы публикуются один раз в сутки (обычно 05:00–08:00 местного времени).
*   **Формат:** JSON с зонами, описанием опасности и рекомендациями.

## Avalanche Canada

Для канадских маршрутов — [Avalanche Canada API](https://www.avalanche.ca/) предоставляет GeoJSON с полигонами зон прогнозов и детализированные отчёты.

## Применение

Лавинный прогноз интегрируется как предупредительный слой на карте и как фактор штрафа (penalty) в adventure scoring: маршрут через зону с уровнем опасности ≥ 3 получает значительный negative score.
