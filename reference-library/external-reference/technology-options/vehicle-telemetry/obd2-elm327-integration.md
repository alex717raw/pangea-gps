---
type: Research Evidence
title: "Интеграция с OBD-II (ELM327)"
description: "Архитектура подключения к диагностическому разъему автомобиля для чтения телеметрии (Torque Pro IPC vs Native ELM327)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/vehicle-telemetry/obd2-elm327-integration"
source_path: "reference-library/external-reference/technology-options/vehicle-telemetry/obd2-elm327-integration.md"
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
tags: ["obd2", "elm327", "bluetooth", "ble", "torque", "android", "ios", "research-evidence", "reference-library", "vehicle-telemetry"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Интеграция с OBD-II (ELM327)

Чтение данных с шины CAN через разъем OBD-II позволяет приложению знать:
1.  Температуру охлаждающей жидкости (Coolant) и трансмиссии (Transmission Temp).
2.  Обороты двигателя (RPM) и скорость (Speed) для точной одометрии (в туннелях без GPS).
3.  Остаток топлива в баке.

## Проблемы "железа" (Hardware)

Адаптеры на чипе ELM327 (или его клонах) общаются со смартфоном текстовыми AT-командами. 
*   **Android:** Поддерживает классический Bluetooth 2.0/3.0 (дешевые синие адаптеры) через стандартные Bluetooth-сокеты.
*   **iOS (Apple):** Напрямую блокирует протокол SPP (Serial Port Profile) для классического Bluetooth, кроме сертифицированных MFi-устройств. Поэтому **на iOS работают только Wi-Fi адаптеры или современные BLE (Bluetooth Low Energy) адаптеры** (работающие через `CoreBluetooth`).

## Архитектурные подходы (Android)

Поскольку Android — ведущая платформа для оффроуд-планшетов, у нас есть два пути интеграции:

### 1. Интеграция через Torque Pro (IPC / Intents) — Рекомендуется для MVP
Вместо того чтобы писать сложный парсер AT-команд, бороться с обрывами связи и клонами ELM327, мы можем использовать **Torque Pro** в качестве драйвера.
*   **Механика:** Пользователь подключает Torque Pro к машине. Torque Pro работает в фоне и транслирует данные через AIDL API или Android Broadcast Intents (например, `org.prowl.torque.ALARM_TRIGGERED`).
*   **Плюсы:** Не нужно писать слой работы с Bluetooth-сокетами. Torque уже знает все нестандартные PID для сотен автомобилей (Ford, Toyota, Jeep).
*   **Минусы:** Зависимость от стороннего платного приложения.

### 2. Нативный драйвер (Native ELM327 Protocol) — Для Production
Собственная реализация парсинга OBD-II внутри нашего приложения.
*   **Механика:** Использование библиотек типа `AndroidOBD` или `SwiftOBD2` (для iOS). Приложение само открывает сокет, отправляет `01 05` (запрос температуры охлаждающей жидкости) и парсит hex-ответ.
*   **Сложность:** Высокая. Требует адаптивного тайминга (50-100ms между запросами), иначе дешевые чипы "зависают" от переполнения буфера.

## Использование в ИИ-маршрутизации
Полученные данные OBD-II должны не просто выводиться на экран (Gauge Dashboard), но и передаваться в логику навигатора.
*   *Пример:* ИИ видит по маршруту (из DEM-данных) подъем на 2000 метров с уклоном 15%. OBD-II передает, что температура АКПП уже 105°C. Навигатор рисует поверх карты предупреждение (Alert) с предложением остановиться для остывания коробки.
