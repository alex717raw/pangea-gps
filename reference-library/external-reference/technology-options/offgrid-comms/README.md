---
type: Research Evidence
title: "Автономная связь (Off-Grid Communication)"
description: "Обзор протоколов и технологий связи без сотовой сети для экспедиций."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/offgrid-comms/README"
source_path: "reference-library/external-reference/technology-options/offgrid-comms/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:28:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:offgrid-comms"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/world-geodata/global-geodata/cellular-coverage.md", "/reference-library/external-reference/technology-options/offgrid-comms/meshtastic-lora.md"]
tags: ["off-grid", "meshtastic", "lora", "mesh", "communication", "sar", "research-evidence", "reference-library", "offgrid-comms"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Автономная связь (Off-Grid Communication)

Раздел посвящён технологиям обмена данными между устройствами и людьми за пределами зоны сотового покрытия. Это критически важная функциональность для безопасности в оверлендинге.

## Направления исследования

| Технология | Описание | Документация |
|---|---|---|
| Meshtastic (LoRa) | Открытый mesh-протокол на LoRa-радиомодулях: текст, GPS, телеметрия | [meshtastic.org](https://meshtastic.org/docs/) |
| Satellite Communicators | Garmin inReach, Zoleo, SPOT — спутниковые SOS и сообщения | Проприетарные SDK |
| APRS | Радиолюбительский протокол позиционирования (HAM radio) | [aprs.org](http://www.aprs.org/) |

## Что важно для нашего продукта

1. BLE-интеграция с Meshtastic для отображения позиций каравана на оффлайн-карте.
2. SOS-протоколы и интеграция с аварийными маяками (PLB/EPIRB).
3. Обмен waypoints между устройствами без интернета.
