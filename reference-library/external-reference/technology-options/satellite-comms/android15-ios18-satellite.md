---
type: Research Evidence
title: "Нативный спутник смартфонов (Android 15 / iOS 18)"
description: "Архитектура работы приложения в режиме Constrained Network при использовании встроенных спутниковых модулей смартфонов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/satellite-comms/android15-ios18-satellite"
source_path: "reference-library/external-reference/technology-options/satellite-comms/android15-ios18-satellite.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:satellite-comms"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/satellite-comms/README.md"]
tags: ["android 15", "ios 18", "satellite", "constrained network", "ntn", "research-evidence", "reference-library", "satellite-comms"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Нативный спутник смартфонов (Android 15 / iOS 18)

Современные флагманские смартфоны оборудованы встроенными модулями связи с неземными сетями (NTN - Non-Terrestrial Networks). Это меняет парадигму: пользователю больше не обязательно покупать отдельный трекер (Garmin inReach), чтобы отправить текстовое сообщение вне зоны покрытия сотовой связи.

## Проблема "Узкого горлышка" (Constrained Network)

Спутниковый канал телефона экстремально узок. Пропускной способности едва хватает для передачи SMS-сообщений или коротких RCS. 
Если стороннее приложение (например, наш навигатор) попытается в этот момент скачать 50 МБ спутниковых тайлов в фоне, оно полностью парализует экстренный канал связи.

## Архитектурный паттерн: "Спутниковая осведомленность" (Satellite-Awareness)

### Android 15
Google добавил официальные API для детектирования спутникового подключения.
Приложение должно подписаться на изменения статуса сети (`NetworkCapabilities`):
*   Проверять флаг `TRANSPORT_SATELLITE`.
*   Использовать метод `ServiceState.isUsingNonTerrestrialNetwork()`.

**Действия приложения:**
Если возвращается `true`, приложение должно перейти в жесткий оффлайн-режим:
1.  Отменить все фоновые загрузки (карты, погода, обновления POI).
2.  Отменить синхронизацию UGC-отзывов и фотографий.
3.  Оставить активным только микро-пинг текущей текстовой гео-позиции (если реализована текстовая трансляция маршрута через SMS-Fallback).

### iOS 18 (Apple)
Apple использует закрытую архитектуру для спутниковой связи:
1.  **Нет API для отправки:** Сторонние разработчики **не могут** программно инициировать отправку сообщений (включая SOS) через спутниковую сеть Apple. Эта функция жестко зашита в системные приложения (Messages, Find My).
2.  **Обнаружение:** Apple не дает явного публичного API вроде `isUsingSatellite()`. Однако, система переводит весь сетевой трафик в режим "Ультра-ограниченной сети" (Low Data Mode). 
3.  **Действия приложения:** Приложение должно уважать системный флаг `allowsConstrainedNetworkAccess = false` в настройках `URLSession`. Если iOS сообщает, что сеть ограничена, приложение должно прекратить попытки загрузки тяжелого контента.

## Резюме для ИИ-ассистента
Если ИИ-маршрутизатор определяет, что пользователь въезжает в зону без покрытия сотовой сети (опираясь на слои Cellular Coverage), он должен предварительно уведомить пользователя:
> "Вы покидаете зону сотовой связи через 5 км. Ваш телефон поддерживает спутниковую связь для экстренных SMS, но загрузка карт будет недоступна. Хотите скачать кэш этого квадрата сейчас?"
