---
type: Research Evidence
title: "Интеграция со Starlink (Local gRPC)"
description: "Архитектура опроса локального роутера Starlink для управления потреблением трафика приложением."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/satellite-comms/starlink-local-grpc"
source_path: "reference-library/external-reference/technology-options/satellite-comms/starlink-local-grpc.md"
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
tags: ["starlink", "grpc", "satellite", "broadband", "networking", "research-evidence", "reference-library", "satellite-comms"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Интеграция со Starlink (Local gRPC)

С появлением Starlink Roam (особенно компактных версий Starlink Mini) многие оверлендеры получают широкополосный доступ в интернет (Broadband) прямо посреди пустыни или леса.

## Проблема трафика и роуминга
Смартфон, подключенный к Wi-Fi сети Starlink, считает, что он подключен к "безлимитному домашнему интернету". На самом деле:
1.  Спутниковый канал может быть нестабильным в лесу.
2.  Мобильный интернет в международном роуминге (если Starlink выключен) стоит невероятно дорого ($10/MB).

Нашему приложению (особенно компоненту загрузки спутниковых тайлов) нужно четко понимать, к какому каналу связи сейчас подключен телефон.

## Решение: Опрос Starlink Router API

Роутер Starlink (Dishy) expose-ит локальный **gRPC-интерфейс** на адресе `192.168.100.1:9200`.
Этот интерфейс доступен без авторизации для любых устройств, находящихся в этой же Wi-Fi сети.

### Архитектура (Feature Flag)
Поскольку реализация gRPC-клиента (Protobuf) увеличивает вес мобильного приложения, эта фича должна быть обернута в Feature Flag и скачиваться опционально.

**Логика работы:**
1. Приложение периодически пингует `192.168.100.1:9200` (вызов метода статуса).
2. Если возвращается успешный ответ `SpaceX.API.Device.DishGetStatusResponse`:
   * Приложение понимает, что есть Broadband-связь.
   * Разрешается фоновая загрузка кэша векторных карт и слоев погоды.
   * Отправляются накопленные пользовательские отзывы (UGC) о границах и лагерях на сервер.
3. Если ответа нет, но интернет есть — значит, телефон работает через 3G/LTE/Роуминг. Включается режим экономии трафика (Data Saver Mode), блокирующий фоновые загрузки.

## Ограничения
*   Пользователи могут изменить подсеть роутера.
*   При использовании кастомных роутеров (например, Peplink) IP Starlink может быть недоступен без проброса статического маршрута. Приложение должно позволять задать кастомный IP-адрес антенны.
