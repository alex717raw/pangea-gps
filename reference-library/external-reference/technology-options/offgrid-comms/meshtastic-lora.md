---
type: Research Evidence
title: "Оффлайн-связь и Mesh-сети (Off-Grid Communication)"
description: "Протоколы и SDK для автономной связи между устройствами без сотовой сети."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/offgrid-comms/meshtastic-lora"
source_path: "reference-library/external-reference/technology-options/offgrid-comms/meshtastic-lora.md"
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
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/global-geodata/cellular-coverage.md"]
tags: ["research-evidence", "reference-library", "offgrid-comms"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Оффлайн-связь и Mesh-сети (Off-Grid Communication)

Когда группа автомобилей на маршруте выходит из зоны сотового покрытия, единственная возможность обмена сообщениями, координатами и SOS — автономные mesh-сети. Это не API данных, а протокол связи, который может быть интегрирован в мобильное приложение.

## Meshtastic

[Meshtastic](https://meshtastic.org/) — открытый (open-source) протокол децентрализованной mesh-связи поверх аппаратных радиомодулей LoRa.

*   **Дальность:** До 10–30 км (line-of-sight) между двумя узлами; многопрыжковая маршрутизация (multi-hop) расширяет зону покрытия каравана.
*   **Данные:** Текстовые сообщения, GPS-координаты (телеметрия), служебные пакеты.
*   **SDK для интеграции:**
    *   **Kotlin Multiplatform SDK** — для Android/iOS, поддерживает BLE-подключение к радиомодулю.
    *   **Python CLI/SDK** — для серверного взаимодействия (Serial, TCP, BLE).
    *   **HTTP API** — REST на Protobuf, открытый прямо на устройстве (через Wi-Fi).
*   **MQTT Bridge:** Узлы Meshtastic могут пробрасывать сообщения из mesh-сети в Интернет (и обратно) при появлении Wi-Fi/LTE.
*   **Стоимость оборудования:** Радиомодули Heltec / T-Beam — от $20–40 за штуку.

## Применение в архитектуре

Наше мобильное приложение подключается к Meshtastic-радиомодулю по BLE. Каждый участник каравана видит позиции остальных на оффлайн-карте и может обмениваться текстовыми сообщениями без сотовой связи.
