---
type: Research Evidence
title: "Приливы и отливы (Tides & Coastal Data)"
description: "API приливов и отливов NOAA CO-OPS для прибрежного оверлендинга."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/tides-coastal-data"
source_path: "reference-library/external-reference/world-geodata/global-geodata/tides-coastal-data.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:28:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/weather/README.md"]
tags: ["research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Приливы и отливы (Tides & Coastal Data)

Прибрежный оверлендинг (пляжные дороги, подъезды к лодочным спускам, участки маршрутов через приливные зоны) требует точного знания расписания приливов. Застревание в приливной зоне — частая причина потери автомобилей.

## NOAA CO-OPS (Center for Operational Oceanographic Products)

[NOAA Tides & Currents API](https://api.tidesandcurrents.noaa.gov/) — набор из трёх REST-сервисов, предоставляющих официальные данные по всему побережью США.

*   **Data API:** Исторические и прогнозные уровни воды, скорость и направление течений, температура воды, ветер на станции.
*   **Metadata API (MDAPI):** Справочник станций (координаты, тип, доступные сенсоры, высотные datum'ы).
*   **Derived Product API (DPAPI):** Расчётные продукты (экстремальные уровни, гармонические константы).
*   **Формат:** JSON, XML, CSV.
*   **Доступ:** Полностью бесплатный, без API-ключа.

## Применение

Таблица приливов по ближайшей станции отображается на экране кемпинга/маршрута. Движок маршрутизации может заблокировать проезд через приливную зону, если predicted water level превышает допустимый порог в заданное время суток.
