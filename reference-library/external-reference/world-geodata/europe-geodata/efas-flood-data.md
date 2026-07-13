---
type: Research Evidence
title: "Copernicus EFAS — Европейская система паводковых предупреждений"
description: "API и данные Европейской системы предупреждения о паводках (EFAS/GloFAS)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/efas-flood-data"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/efas-flood-data.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:34:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:europe-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/north-america-geodata/usa-stream-gauge.md", "/reference-library/external-reference/world-geodata/europe-geodata/README.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Copernicus EFAS — Европейская система паводковых предупреждений

В Европе отсутствует аналог USGS Water Data API. Вместо этого паводковые предупреждения генерируются на уровне ЕС через программу Copernicus.

## EFAS (European Flood Awareness System)

EFAS — компонент **Copernicus Emergency Management Service (CEMS)**, предоставляющий прогнозы речных паводков по всей Европе.

*   **Данные:**
    *   Гидрологические прогнозы уровней рек (на 10 дней вперёд).
    *   Предупреждения (3 уровня: информация / предупреждение / тревога).
    *   Исторические данные (свободный доступ старше 30 дней).
*   **Доступ:** Copernicus Early Warning Data Store (EWDS) — требует бесплатную учётную запись ECMWF.
*   **Форматы:** GRIB2, экспериментальный NetCDF4, OGC Web Services для визуализации.
*   **Ограничение:** Оперативные прогнозы (< 30 дней) доступны только партнёрам EFAS (национальные ведомства).

## GloFAS (Global Flood Awareness System)

Глобальная версия EFAS, покрывающая весь мир. Доступна через тот же EWDS-портал.

## Применение

EFAS-предупреждения транслируются как оверлей на карте (зоны паводковой опасности). Маршрутизация через долины рек с активным предупреждением ≥ Level 2 получает штраф или полный запрет. В оффлайне используются последние закэшированные прогнозы.
