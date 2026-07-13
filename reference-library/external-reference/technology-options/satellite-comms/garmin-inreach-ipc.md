---
type: Research Evidence
title: "Трекеры Garmin inReach и Zoleo"
description: "Архитектура работы с трекингом пользователей (MapShare) в условиях отсутствия открытых B2B API."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/satellite-comms/garmin-inreach-ipc"
source_path: "reference-library/external-reference/technology-options/satellite-comms/garmin-inreach-ipc.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: medium
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:satellite-comms"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/satellite-comms/README.md"]
tags: ["garmin", "inreach", "zoleo", "iridium", "sos", "tracking", "research-evidence", "reference-library", "satellite-comms"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Трекеры Garmin inReach и Zoleo

Устройства двусторонней спутниковой связи (Satellite Communicators), работающие в сети Iridium (Garmin inReach, Zoleo, Spot), являются стандартом де-факто для безопасности на бездорожье.

## Отсутствие открытых API (Walled Garden)
Производители не дают сторонним разработчикам SDK для подключения их приложений по Bluetooth к спутниковым трекерам.
1.  **Garmin:** API inReach Portal Connect (IPC) доступно только для обладателей **Professional** аккаунтов (B2B, корпоративный сегмент).
2.  **Следствие:** Мы **не можем** встроить в наше приложение работающую кнопку "Отправить спутниковое сообщение" или аппаратно активировать SOS на Garmin. Пользователь обязан использовать приложение *Garmin Explore*.

## Альтернативная интеграция: Social Tracking (MapShare)

Хотя мы не можем управлять устройством, мы можем агрегировать публичные треки пользователей для создания социального графа.

### Архитектура парсинга MapShare
1.  В профиле нашего приложения пользователь указывает публичную ссылку на свою страницу **Garmin MapShare** (или аналогичную страницу Zoleo).
2.  Наш Backend Worker периодически (раз в час) опрашивает KML/JSON фиды по этим ссылкам.
3.  Координаты из KML сохраняются в нашу базу данных.
4.  В мобильном приложении другие путешественники видят пины "Друзья на карте" с пометкой (via Satellite: 2 hours ago).

## Кнопка "SOS" в приложении (UX Решение)
Учитывая ограничения, наша системная кнопка SOS (красная кнопка в UI) должна работать как **интеллектуальная памятка**:
1.  При нажатии приложение проверяет наличие сотовой связи.
2.  Если связь есть — звонит в 112/911.
3.  Если связи нет — выводит крупный экран-инструкцию:
    > "Сотовая сеть недоступна. 
    > 1. Включите ваш Garmin inReach.
    > 2. Откройте крышку сбоку.
    > 3. Зажмите кнопку SOS до вибрации.
    > Ваши текущие координаты: N 45° 12.345', W 120° 45.678'."

Это снимает с нас юридическую ответственность (Liability) за доставку SOS-сигнала, но дает пользователю максимальную пользу в стрессовой ситуации.
