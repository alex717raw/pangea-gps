---
type: Research Resource Policy
title: Политика данных, экспериментов и исследовательских утилит
description: Правила хранения тестовых геоданных, прототипов и будущих исследовательских утилит.
status: stable
authority: stable_contract
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: 0-agent-operating-layer/research-governance/research-resource-policy
source_path: 0-agent-operating-layer/research-governance/research-resource-policy.md
owner: project_owner
maintainer: project_team
audience: coding_agent
created: "2026-07-07"
timestamp: "2026-07-11T00:00:00Z"
last_reviewed: "2026-07-11"
lifecycle: durable_policy
risk_scope: low
framework_levels: [0]
source_ids: [legacy-research-data-policy, legacy-research-experiment-policy, legacy-research-tooling-notes]
evidence_tier: not_applicable
related_concepts:
  - /0-agent-operating-layer/research-governance/research-process/README.md
tags: [research-resources, geodata-policy, experiments, tooling, large-binary-files, level-0]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Политика данных, экспериментов и утилит

## Данные

В репозитории допустимы только небольшие тестовые данные и ссылки на внешние наборы. Большие OSM PBF, MBTiles, PMTiles, GeoTIFF, GRIB2, NetCDF и HDF5 должны храниться снаружи и загружаться воспроизводимыми утилитами.

## Эксперименты

Прототипы карт, офлайн-пакетов, маршрутизации, погодных слоёв и импорта GPX/KML создаются только для проверки конкретной гипотезы. Большие бинарные данные не коммитятся; результат эксперимента не становится проектным контрактом без человеческого решения.

## Возможные утилиты

Будущие кандидаты, а не утверждённый план:

- загрузка OSM PBF из Geofabrik;
- сборка MBTiles/PMTiles;
- проверка OSM-тегов `surface`, `tracktype`, `smoothness`, `ford`;
- загрузка прогноза Open-Meteo по маршруту.
