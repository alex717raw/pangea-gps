---
type: Archived Trace
title: Track Recording Architecture Chat
description: Chat transcript discussing track recording architecture and sync strategies.
status: archived
authority: archived_trace
okf_version: "0.1-draft"
profile_id: ai-mentor-okf-guardian-v1
profile_version: "1.0.0"
concept_id: 7-hardening-release/archive/track-recording-chat
source_path: 7-hardening-release/archive/track-recording-chat.md
owner: human_user
maintainer: project_team
audience: mixed
created: "2026-07-10"
timestamp: "2026-07-10T00:00:00Z"
last_reviewed: "2026-07-10"
lifecycle: archived_record
risk_scope: low
framework_levels: [2, 5]
source_ids: []
evidence_tier: 3
related_concepts: []
tags: [chat-transcript, architecture, track-recording, synchronization]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: not_applicable
---

Да, это может быть общий `stack (технологический стек)`, но не обязан им быть. Правильнее разделить 3 слоя: внутреннюю запись, локальное хранилище и синхронизацию. Тогда `GPX (обменный XML-формат треков)` и `KML (визуальный XML-формат геоданных)` остаются только форматами импорта и экспорта, а не “истиной” приложения.

Самая практичная схема для своего приложения на `Android (мобильная ОС Google)` и `iOS (мобильная ОС Apple)` такая:

1. Общая `domain model (доменная модель)` трека: `Track (трек)`, `Segment (сегмент)`, `Point (точка)`, `Style (стиль)`, `Stats (статистика)`, `Folder (папка)`, `Bookmark (закладка)`.
2. Внутренняя запись во время трекинга: либо свой `append-only log (журнал с дозаписью в конец)`, либо `SQLite (встраиваемая база)` с простой таблицей точек, либо `Protobuf (схема бинарной сериализации)`-чанки.
3. После нажатия “Сохранить” ты собираешь из временной записи нормальный объект `Track (трек)` и кладёшь его в локальное хранилище.
4. Синхронизируешь не файл `GPX (обменный XML-формат)` и не локальную базу целиком, а логические объекты и изменения: создать, обновить, удалить.

Если хочешь именно общий `core (общее ядро)` для двух платформ, есть 2 рабочих пути.

- Общий `native core (общее нативное ядро)` на `C++ (язык системного программирования)` или `Rust (язык системного программирования с упором на безопасность)`. Тогда кодек бинарного трека, парсер и логика сборки трека реально одни и те же на обеих платформах.
- Общая схема на `Protobuf (схема бинарной сериализации)` или похожем формате. Тогда ты описываешь структуру один раз и генерируешь код для `Swift (язык Apple)`, `Kotlin (язык Android)` и сервера. Это не один бинарный файл “из коробки”, а один общий контракт данных. Официально `Protocol Buffers (бинарный формат Google)` описаны как `language-neutral, platform-neutral (независимые от языка и платформы)` и пригодные и для сети, и для хранения. [protobuf.dev](https://protobuf.dev/overview/)

Но даже если у тебя общий формат, синхронизацию всё равно лучше строить не как пересылку файлов, а как `object sync (синхронизацию объектов)` или `op-log sync (синхронизацию журнала операций)`. То есть сервер видит не “вот тебе `track.bin (бинарный файл трека)`”, а “вот `Track (трек)` с `UUID (уникальным идентификатором)`, вот его точки, метаданные, версия и время изменения”.

Практически это обычно выглядит так:

- у каждого объекта есть `UUID (уникальный идентификатор)`;
- есть `updatedAt (время последнего изменения)`, `deviceId (идентификатор устройства)`, `version (версия объекта)` или `changeToken (токен изменения)`;
- удаление хранится как `tombstone (метка удаления)`, а не как мгновенное физическое стирание;
- клиент выгружает `delta (только изменения)` и получает назад изменения с других устройств;
- конфликт решается либо `last-write-wins (побеждает последняя запись)`, либо более тонким `merge (слиянием)` по полям.

Для локального слоя я бы рекомендовал:

- если хочешь максимально просто: `SQLite (встраиваемая база)` как основное хранилище;
- если хочешь быстрый временный трек: бинарный `append-only (дозаписываемый)` файл или чанки `Protobuf (бинарной сериализации)`;
- если хочешь буквально общий файл-формат базы между платформами: `SQLite (встраиваемая база)` подходит хорошо, потому что её формат официально `cross-platform (межплатформенный)` и стабильный. [sqlite.org](https://www.sqlite.org/different.html)

По `Guru Maps (приложению)` картина, по моему выводу, именно такая:

- официально они пишут, что маркеры, маршруты и записанные треки синхронизируются через `Guru Maps account (учётную запись Guru Maps)` между устройствами, до 7 устройств на аккаунт. [Profile](https://gurumaps.app/docs/manual/profile), [Account blog](https://gurumaps.app/blog/2023/02/10/profile)
- локально у них есть [local.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/Data/local.realm) с `ModelTrack (модель трека)`, `ModelBookmark (модель закладки)`, `ModelFolder (модель папки)`;
- есть [deleted_data.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/DeletedData/deleted_data.realm) с `ModelDeletedAt (модель отметки удаления)`, что очень похоже на `tombstone store (хранилище меток удаления)` для синка;
- есть `sync_metadata.realm (база метаданных синхронизации)`, что похоже на локальное состояние `sync engine (движка синхронизации)`;
- временный трек они пишут в свой бинарный формат `0krt`, а после сохранения переносят в основное хранилище;
- официальный `GLOBUS (их SDK)` прямо пишет, что при переносе на `Android (мобильную ОС Google)` они сделали `cross-platform library (кроссплатформенную библиотеку)` для повторного использования кода карты. [docs.globus.software](https://docs.globus.software/), [globus.software docs](https://globus.software/docs/)

Из этого я делаю вывод, и это уже `inference (вывод по косвенным признакам)`: у `Guru Maps (приложения)` общий низкоуровневый `core (ядро)` для карт и, вероятно, части трекового формата, а синхронизация идёт не через `GPX/KML (обменные форматы)`, а через их серверный `API (программный интерфейс)` и локальные модели `Track/Bookmark/Folder/DeletedAt (трек/закладка/папка/метка удаления)`.

Если делать своё приложение, я бы советовал не копировать их буквально, а взять их архитектурную идею:

- запись трека отдельно;
- локальная модель отдельно;
- экспорт `GPX/KML (обменных форматов)` отдельно;
- синк по объектам и изменениям отдельно.
