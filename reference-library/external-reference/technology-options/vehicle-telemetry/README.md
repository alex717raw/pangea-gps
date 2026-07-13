---
type: Research Evidence
title: "Телеметрия автомобиля (Vehicle Telemetry)"
description: "Индексный файл исследований интеграции мобильного приложения с датчиками автомобиля (OBD-II, TPMS, гироскопы)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/vehicle-telemetry/README"
source_path: "reference-library/external-reference/technology-options/vehicle-telemetry/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:vehicle-telemetry"]
evidence_tier: mixed
related_concepts: []
tags: ["telemetry", "obd2", "tpms", "imu", "hardware", "vehicle", "research-evidence", "reference-library", "vehicle-telemetry"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
empty_field_reason: no_additional_related_concepts_recorded
---

# Телеметрия автомобиля (Vehicle Telemetry)

Этот раздел посвящен превращению мобильного приложения в полноценный экспедиционный дашборд. Интеграция с физическими датчиками автомобиля позволяет ИИ-ассистенту реагировать на критические ситуации (перегрев коробки передач, прокол колеса) с привязкой к текущей гео-позиции на карте.

## Индекс исследований

*   📄 [Интеграция с OBD-II (obd2-elm327-integration.md)](obd2-elm327-integration.md) — Протоколы ELM327, разница Bluetooth (Android) и BLE (iOS), интеграция с Torque Pro.
*   📄 [Датчики давления в шинах (ble-tpms-sensors.md)](ble-tpms-sensors.md) — Чтение BLE Advertising пакетов от внешних TPMS сенсоров (реверс-инжиниринг протоколов).
*   📄 [Креномер и IMU (imu-pitch-roll.md)](imu-pitch-roll.md) — Математика углов наклона автомобиля (Pitch & Roll) с использованием гироскопа и акселерометра смартфона (Sensor Fusion).
