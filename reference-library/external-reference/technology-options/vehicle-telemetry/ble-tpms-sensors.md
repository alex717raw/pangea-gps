---
type: Research Evidence
title: "Интеграция с датчиками давления в шинах (BLE TPMS)"
description: "Архитектура фонового сканирования и реверс-инжиниринга BLE Advertising пакетов от внешних датчиков давления колес."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/vehicle-telemetry/ble-tpms-sensors"
source_path: "reference-library/external-reference/technology-options/vehicle-telemetry/ble-tpms-sensors.md"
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
related_concepts: ["/reference-library/external-reference/technology-options/vehicle-telemetry/README.md"]
tags: ["tpms", "ble", "bluetooth", "advertising", "sensor", "tires", "safety", "research-evidence", "reference-library", "vehicle-telemetry"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Интеграция с датчиками давления в шинах (BLE TPMS)

Контроль давления в шинах — критический элемент оффроуда. При съезде на бездорожье колеса стравливают (air down) до 15-20 PSI (или ниже), а при выезде на асфальт накачивают обратно. Прокол стравленного колеса на камнях может привести к мгновенному разбортированию.

Интеграция TPMS напрямую в приложение позволяет рисовать большие алерты "КРИТИЧЕСКОЕ ДАВЛЕНИЕ" прямо поверх карты.

## Механика работы BLE TPMS

В отличие от классического Bluetooth (как у наушников), колпачки TPMS работают по принципу маячков (Beacons).
Они **не требуют спаривания (pairing)**. Они просто раз в секунду "выкрикивают" в эфир пакет данных (Advertising Packet), в котором зашифрованы:
*   ID датчика (MAC-адрес, чтобы отличать переднее левое от заднего правого).
*   Текущее давление (Bar или PSI).
*   Температура внутри шины (очень важно для предотвращения взрыва на трассе).
*   Заряд батарейки.

## Архитектура чтения (Android/iOS)

### 1. Фоновое сканирование
Приложение должно использовать API `BluetoothLeScanner` (Android) или `CoreBluetooth` (iOS) для постоянного сканирования эфира.
*   **Ограничение iOS:** iOS запрещает читать "сырые" MAC-адреса устройств из-за политики конфиденциальности. Для iOS необходимо искать колпачки, которые транслируют данные в стандартном формате Manufacturer Specific Data с открытым UUID.

### 2. Реверс-инжиниринг протоколов (Reverse Engineering)
Главная проблема рынка TPMS — отсутствие единого стандарта. Китайские производители (Pecham, Sysgration и др.) кодируют байты по-разному.
*   **Путь DIY:** Использовать наработки Open Source (например, Github: `VincentMasselis/TPMS-advanced` или `matthewgream/BluetoothTPMS`), где энтузиасты уже разобрали по байтам (hex) пакеты популярных сенсоров.
*   **Путь PRO:** Вступить в партнерство с B2B-производителями телематики (например, AlerTire), которые предоставляют открытые SDK и спецификацию своих пакетов. Это дороже для конечного пользователя, но снимает с нас бремя поддержки тысяч безымянных клонов.

## UI / UX
При интеграции TPMS пользовательский интерфейс должен:
1.  Позволять задать порог Alert'а (например: "Орать, если давление ниже 1.2 Bar на асфальте, или ниже 0.5 Bar на бездорожье").
2.  Автоматически переключать пороги, если ИИ-маршрутизатор видит съезд с асфальта на грязевой трек (Surface Classification).
