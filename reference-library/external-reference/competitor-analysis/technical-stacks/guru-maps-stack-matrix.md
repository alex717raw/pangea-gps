---
type: Research Evidence
title: "Guru Maps Stack Matrix"
description: "Detailed technical stack matrix and research findings for Guru Maps."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/competitor-analysis/technical-stacks/guru-maps-stack-matrix"
source_path: "reference-library/external-reference/competitor-analysis/technical-stacks/guru-maps-stack-matrix.md"
owner: "human_user"
maintainer: "project_team"
audience: "mixed"
created: "2026-04-05"
timestamp: "2026-04-05T00:00:00Z"
last_reviewed: "2026-07-10"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["guru-maps-technical-research"]
evidence_tier: 2
related_concepts: ["/reference-library/external-reference/competitor-analysis/technical-stacks/index.md"]
tags: ["stack-matrix", "research", "guru-maps", "competitors", "research-evidence", "reference-library", "competitive-architecture"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: passed
---

# Guru Maps Stack Matrix

Дата составления: 2026-04-05

Последнее дополнение: 2026-04-05

Основа этого документа: локальная `read-only (только чтение)` инспекция установленного приложения `Guru Maps`, включая bundle (пакет приложения), `Info.plist (файл метаданных)`, бинарь, встроенные `frameworks (библиотеки)`, sandbox-контейнер (изолированное хранилище приложения), логи, `SQLite (встраиваемые базы данных)`-базы, кэши и динамические assets (ресурсы). Для части выводов также использованы официальные веб-источники `Guru Maps`, `GLOBUS`, `TopoGrafix`, `OGC`, `Google`, `protobuf.dev`, `SQLite`.

## 1. Краткий итог

`Guru Maps` на этом Mac представляет собой `Mac Catalyst (UIKit-приложение на macOS)`-сборку из `Mac App Store (магазина приложений Apple)`, основанную на собственном картографическом стеке `GLOBUS (коммерческого SDK)`:

- `GLMap (движок рендеринга карты)`
- `GLRoute (движок маршрутизации)`
- `GLSearch (движок поиска)`
- `GuruMapsKit (прикладной слой самого приложения)`

Рендеринг карты подтверждён через `Metal (графический API Apple)`. Офлайн-данные лежат в собственных картографических форматах `.vm/.rt/.elv` и живых `.vm.cache`. Пользовательские объекты, включая треки, закладки и папки, хранятся в `Realm (объектной базе)`. Активная запись трека идёт во временный внутренний бинарный формат с сигнатурой `0krt`, после чего трек коммитится в основное хранилище приложения. `GPX (обменный XML-формат GPS-данных)` и `KML (обменный XML-формат геоданных)` в этой архитектуре выступают как форматы импорта и экспорта, а не как основной рабочий формат записи.

## 2. Подтвержденный стек и архитектура

| Слой / зона | Что обнаружено | Подтверждение | Уверенность | Почему это важно при разработке |
|---|---|---|---|---|
| Дистрибуция и runtime (режим исполнения) | `Mac Catalyst (UIKit-приложение на macOS)`, сборка из `Mac App Store (магазина приложений Apple)` | `LC_BUILD_VERSION platform 6`, наличие `_MASReceipt (квитанции магазина)`, `mdls (метаданных Spotlight)` | Высокая | Поведение UI (интерфейса), логов и жизненного цикла ближе к `iOS (мобильной ОС Apple)`, чем к полностью нативному `AppKit (UI macOS)` |
| Архитектура бинаря | Универсальный `Mach-O (формат исполнимых файлов macOS)` `arm64 + x86_64` | [Guru](/Applications/Guru.app/Contents/MacOS/Guru) | Высокая | Важно для отладки, дизассемблирования и понимания целевых архитектур |
| UI stack (стек интерфейса) | `UIKit (классический UI Apple для iOS)` + частичный `SwiftUI (декларативный UI Apple)` + `AppKit (нативный UI macOS)` мост | Символы `UIHostingControllerBase`, `UIViewControllerBase`, `AppDelegate`, `SceneDelegate`, `MapViewController`, `TrackViewController` | Высокая | Основной пользовательский слой остаётся контроллерным, а не полностью декларативным |
| Основные фреймворки и движки | `GLMap`, `GLMapCore`, `GLMapSwift`, `GLRoute`, `GLSearch`, `GuruMapsKit`, `Realm`, `RealmSwift`, `RiveRuntime`, `Sentry`, `sync_migrator` | `/Applications/Guru.app/Contents/Frameworks` | Высокая | Это и есть основной технологический стек приложения |
| Renderer (рендерер) | `Metal (графический API Apple)` | Метод `-[GLMapView initMetalSurface]`, открытый `default.metallib (библиотека шейдеров Metal)` | Высокая | Подтверждает современный графический стек и собственный движок рендеринга |
| Search / routing / map providers (поиск / маршрут / поставщики карт) | Свой стек поверх `getyourmap.com`, офлайн-пакеты и `Valhalla (движок маршрутизации)`-совместимый слой | `valhalla_guru.json`, `route.getyourmap.com`, `GLSearch`, `GLRoute`, `GLRouteManeuver`-документация | Высокая для стеков, средняя для локального `Valhalla (движка маршрутизации)` runtime (в рантайме) | Важно при проектировании синка, офлайна и маршрутизации |
| Persistence (локальное хранение) | `Realm (объектная база)` + `SQLite (встраиваемая база)`-кэши + бинарные временные треки | `local.realm`, `deleted_data.realm`, `sync_metadata.realm`, `Cache.db`, `tileCache.db`, `navigation_track.bin` | Высокая | Хранение пользовательских объектов и временных артефактов разведено по отдельным слоям |
| Telemetry (телеметрия) и ошибки | `PostHog (продуктовая аналитика)` + `Sentry (мониторинг ошибок)` | `posthog.registerProperties`, `io.sentry/*`, домены `posthog.getyourmap.com`, `sentry.getyourmap.com` | Высокая | Важно для приватности, сетевого профиля и дебага |
| Sync / auth (синхронизация / аутентификация) | `CloudKit (облако Apple)`, `Sign in with Apple (вход через Apple)`, свой аккаунт `Guru Maps (учётная запись Guru Maps)` | Entitlements (права приложения), `user.gurumaps.app`, `oauth.gurumaps.app`, официальная документация профиля | Высокая для наличия, средняя для точной схемы синка | Ключевой слой для межустройственной синхронизации |

## 3. Bundle baseline (статическая база бандла)

### 3.1. Основные факты

- Приложение: `/Applications/Guru.app`
- Bundle ID (идентификатор пакета): `com.bodunov.galileo`
- Версия: `5.9.2`
- Build (номер сборки): `9841`
- Сборка: `Xcode 16.4`, `macOS SDK 15.5`, `Runtime Version 18.5.0`
- Квитанция `Mac App Store (магазина приложений Apple)` создана `2026-03-19 00:20:29 EET`
- Контейнер создан `2026-03-19 00:20:31 EET`

### 3.2. Встроенные фреймворки

- `GLMap.framework`
- `GLMapCore.framework`
- `GLMapSwift.framework`
- `GLRoute.framework`
- `GLSearch.framework`
- `GuruMapsKit.framework`
- `Realm.framework`
- `RealmSwift.framework`
- `RiveRuntime.framework`
- `Sentry.framework`
- `sync_migrator.framework`

### 3.3. Важные встроенные ресурсы

- [valhalla_guru.json](/Applications/Guru.app/Contents/Resources/valhalla_guru.json)
- [world.vm](/Applications/Guru.app/Contents/Resources/world.vm)
- [Info.plist](/Applications/Guru.app/Contents/Info.plist)
- [Intents.intentdefinition](/Applications/Guru.app/Contents/Resources/Base.lproj/Intents.intentdefinition)

## 4. Runtime и локальные артефакты

### 4.1. Что было сделано в рантайме

Приложение **не было запущено изначально**. Позже оно было открыто **только после явного разрешения пользователя**. В процессе пользователь вручную:

- открыл экран карты;
- построил маршрут;
- включил запись трека;
- остановил и сохранил трек.

### 4.2. Живые открытые файлы процесса

При живом процессе `Guru` были подтверждены:

- [local.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/Data/local.realm)
- [sync_metadata.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Library/Application%20Support/mongodb-realm/com.bodunov.galileo/server-utility/metadata/sync_metadata.realm)
- [Cache.db](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Library/Caches/com.bodunov.galileo/Cache.db)
- [httpstorages.sqlite](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Library/HTTPStorages/com.bodunov.galileo/httpstorages.sqlite)
- [default.metallib](/Applications/Guru.app/Contents/Frameworks/GLMap.framework/Versions/A/Resources/default.metallib)
- [tileCache.db](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/tileCache.db)
- [102269 - Moscow.vm.cache](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/102269%20-%20Moscow.vm.cache)
- [51490 - Moscow Oblast.vm.cache](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/51490%20-%20Moscow%20Oblast.vm.cache)

### 4.3. Слой картографических данных

В контейнере обнаружены реальные офлайн-пакеты:

- [102269 - Moscow.vm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/102269%20-%20Moscow.vm)
- [102269 - Moscow.rt](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/102269%20-%20Moscow.rt)
- [102269 - Moscow.elv](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/102269%20-%20Moscow.elv)
- [51490 - Moscow Oblast.vm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/51490%20-%20Moscow%20Oblast.vm)
- [51490 - Moscow Oblast.rt](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/51490%20-%20Moscow%20Oblast.rt)
- [51490 - Moscow Oblast.elv](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/vectorMaps/51490%20-%20Moscow%20Oblast.elv)

Интерпретация:

- `.vm` — векторная карта;
- `.rt` — пакет маршрутизационных данных;
- `.elv` — слой высот;
- `.vm.cache` — живой кэш карты и/или подготовленных визуальных данных.

### 4.4. Track recording (запись трека)

Во время записи были созданы:

- [navigation_track.bin](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/navigation_track.bin)
- [F4D1568D-E33F-4AE5-B64A-CF7C6BFE869E.newTrack2](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/F4D1568D-E33F-4AE5-B64A-CF7C6BFE869E.newTrack2)

Оба файла имели сигнатуру `0krt`, что указывает на собственный внутренний бинарный формат активной записи трека.

После сохранения трека:

- временные файлы исчезли;
- обновились [local.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/Data/local.realm) и [Settings.archive](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/Settings.archive);
- появился [deleted_data.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/DeletedData/deleted_data.realm);
- в журнале был зафиксирован `End Track (завершение трека)`.

## 5. Данные, модели и схема хранения

### 5.1. Основное хранилище

Основные пользовательские сущности лежат в `Realm (объектной базе)`:

- [local.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/Data/local.realm)
- [deleted_data.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/DeletedData/deleted_data.realm)
- [sync_metadata.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Library/Application%20Support/mongodb-realm/com.bodunov.galileo/server-utility/metadata/sync_metadata.realm)

### 5.2. Подтвержденные модели

Из строк в `Realm (объектной базе)` и основном бинаре подтверждены:

- `ModelTrack (модель трека)`
- `ModelBookmark (модель закладки)`
- `ModelFolder (модель папки)`
- `ModelDeletedAt (модель отметки удаления)`

### 5.3. Видимые поля модели

Из `Realm (объектной базы)` в явном виде читаются поля:

- `name (имя)`
- `descr (описание)`
- `shareURL (ссылка для шаринга)`
- `date (дата)`
- `folderUuid (идентификатор папки)`
- `longitude (долгота)`
- `latitude (широта)`
- `opened (признак открытия)`
- `visible (признак видимости)`
- `color (цвет)`
- `type (тип)` в `deleted_data.realm`

### 5.4. Settings.archive (архив настроек)

[Settings.archive](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/Settings.archive) это `Apple binary property list (бинарный plist Apple)` через `NSKeyedArchiver (сериализатор объектов Apple)`.

Из него были прочитаны:

- `lastRecordedTrackID (идентификатор последнего записанного трека)` = `F4D1568D-E33F-4AE5-B64A-CF7C6BFE869E`
- `tracksRecorded (число записанных треков)` = `1`
- `routesCreated (число созданных маршрутов)` = `4`
- `navDistance (навигационная дистанция)` = `96`
- `navDuration (навигационная длительность)` = `361`
- `storedAppVersion (сохранённая версия приложения)` = `5.9.2`

Этот же `UUID (уникальный идентификатор)` был найден в [local.realm](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Documents/settings/Data/local.realm), что подтверждает перенос сохранённого трека в основную модель данных приложения.

## 6. Сеть, sync и backend (серверная часть)

### 6.1. Подтвержденные домены и сервисы

Из строк бинаря, кэшей и живых соединений подтверждены:

- `route.getyourmap.com`
- `cdn.getyourmap.com`
- `cdn.getyourmap.cc`
- `cdn3.getyourmap.com`
- `de.proxy.getyourmap.com`
- `user.gurumaps.app`
- `oauth.gurumaps.app`
- `cache.gurumaps.app`
- `posthog.getyourmap.com`
- `sentry.getyourmap.com`

### 6.2. HTTP cache (сетевой кэш)

`CFURL cache (системный HTTP-кэш Apple)` в [Cache.db](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Library/Caches/com.bodunov.galileo/Cache.db) зафиксировал запросы к:

- `https://posthog.getyourmap.com/batch?`
- `https://user.gurumaps.app/api/auth/apple`
- `https://user.gurumaps.app/api/apple/update`
- `https://posthog.getyourmap.com/array/.../config`

### 6.3. HTTP/3 / alt-svc (альтернативные транспортные сервисы)

[httpstorages.sqlite](/Users/admin/Library/Containers/com.bodunov.galileo/Data/Library/HTTPStorages/com.bodunov.galileo/httpstorages.sqlite) содержит `alt_services (таблицу альтернативных транспортов)` для:

- `user.gurumaps.app`
- `cdn.getyourmap.cc`

Это согласуется с использованием современных транспортов уровня `HTTP/3 (новой версии HTTP)` / `QUIC (сетевого транспорта поверх UDP)`.

### 6.4. Loopback / localhost (локальные соединения)

Во время части живых сценариев процесс `Guru` общался с `127.0.0.1:8080`, но этот порт принадлежал **не самому приложению**, а процессу `gost (локальному прокси-сервису)`. Ту же точку использовали и другие приложения.

Вывод:

- нельзя автоматически приписывать `localhost (локальный адрес)`-трафик самому `Guru Maps`;
- на этом Mac внешний трафик частично завёрнут через локальный `proxy (прокси)`.

### 6.5. Локальный Valhalla runtime (рантайм движка Valhalla)

Хотя [valhalla_guru.json](/Applications/Guru.app/Contents/Resources/valhalla_guru.json) указывает на локальный `httpd (локальный HTTP-сервис)` на порту `8002`, в наблюдаемом сеансе:

- `8002` не слушался;
- `8969` не слушался;
- прямого живого `Valhalla (движка маршрутизации)`-сервиса на `localhost (локальном адресе)` подтверждено не было.

## 7. Search / route / track слой

### 7.1. Что такое `GL* (модули с префиксом GL)`

Это не системные библиотеки `Apple (компании Apple)`, а собственные библиотеки `GLOBUS (коммерческого SDK)`:

- `GLMap (движок карты)`
- `GLRoute (движок маршрутизации)`
- `GLSearch (движок поиска)`
- `GLMapSwift (Swift-обёртка над GLMap)`

Официально `GLOBUS (компания и SDK)` разделяет стек на эти модули для карт, маршрутизации и поиска.

### 7.2. Доказательства из бинаря

В [Guru](/Applications/Guru.app/Contents/MacOS/Guru) найдены:

- `TrackViewController (экран трека)`
- `EditTrackViewController (экран редактирования трека)`
- `RouteSetTVC (табличный контроллер маршрута)`
- `RouteSetStatsCell (ячейка статистики маршрута)`
- `TrackStatsShortCell (короткая статистика трека)`
- `TrackStatsFullCell (полная статистика трека)`
- `ImportedTrackData (структура импортированного трека)`
- `GLTrackPoint (точка трека)`
- `trackRecordingState (состояние записи трека)`
- `lastRecordedTrackUUID (идентификатор последнего трека)`
- `navigationRecordFolderUUID (идентификатор папки навигационной записи)`
- `trackingBookmarkUUID (идентификатор трекинговой закладки)`
- `TrackCacheCleaner (очистка кэша треков)`

### 7.3. Почему бинарный внутренний формат, а не сразу `GPX/KML`

На основе локального анализа и официальных спецификаций можно сделать инженерный вывод:

- `GPX (обменный XML-формат GPS-данных)` и `KML (обменный XML-формат геоданных)` — это форматы обмена и экспорта;
- внутренний бинарный формат нужен для дешёвой `append (дозаписи в конец)`, меньшей нагрузки на `CPU (процессор)` и `I/O (операции ввода-вывода)`, лучшей устойчивости к сбою и хранения внутренних полей;
- после завершения записи временный журнал конвертируется в основную модель `Track (трек)` внутри приложения;
- уже из этой модели приложение может экспортировать данные в несколько открытых форматов.

## 8. GLOBUS: что это и на каких условиях

### 8.1. Что такое `GLOBUS`

`GLOBUS (коммерческий SDK для карт)` — это картографический `SDK (набор библиотек для разработки)`, выросший из экосистемы `Guru Maps`. Официально он предоставляет:

- `GLMap (карту)`
- `GLRoute (маршрутизацию)`
- `GLSearch (поиск)`
- `APIs (программные интерфейсы)` и мобильные `frameworks (библиотеки)` для `iOS (мобильной ОС Apple)` и `Android (мобильной ОС Google)`

### 8.2. Открытые и закрытые части

Подтверждено:

- `GLMapSwift (Swift-обёртка)` опубликован как `open source (открытое ПО)` под `Apache-2.0 (разрешительной лицензией Apache 2.0)`;
- основной `GLOBUS SDK (набор библиотек)` не выглядит полностью `open source (открытым ПО)` и распространяется как коммерческий продукт;
- для `development/testing (разработки и тестирования)` доступен бесплатный режим;
- для `production deployment (боевого запуска)` нужна коммерческая лицензия;
- для `open-source projects (проектов с открытым кодом)` условия предлагается обсуждать отдельно.

### 8.3. Кому принадлежит

Подтверждено:

- `GLOBUS (SDK и сервис)` по условиям принадлежит `Globus (компании)` или её `licensors (лицензиарам)`; право регулируется законами Польши;
- `Guru Maps (приложение)` по публичным условиям обслуживается `Evgen Bodunov JDG (юридической формой индивидуального бизнеса Евгения Бодунова)`.

## 9. Confirmed / Likely / Unconfirmed

### 9.1. Confirmed (подтверждено)

- `Mac Catalyst (UIKit-приложение на macOS)`
- `GLMap/GLRoute/GLSearch (карта/маршрутизация/поиск)` как основной стек
- `Metal (графический API Apple)` как реальный рендерер карты
- Офлайн-пакеты `.vm/.rt/.elv` и живые `.vm.cache`
- `Realm (объектная база)` как основное хранилище пользовательских сущностей
- `PostHog (продуктовая аналитика)` и `Sentry (мониторинг ошибок)` в рантайме
- Временная бинарная запись трека `0krt` с последующим переносом в основное хранилище
- `WidgetKit (система виджетов Apple)`, `Siri Intents (голосовые интенты Siri)`, `CarPlay (автомобильный интерфейс Apple)`, `CloudKit (облако Apple)` как интеграции
- `GLMapSwift (Swift-обёртка)` как `open source (открытое ПО)` под `Apache-2.0 (лицензией Apache 2.0)`

### 9.2. Likely (вероятно)

- `Valhalla (движок маршрутизации)` реально лежит под капотом `GLRoute (маршрутизации)`;
- `deleted_data.realm (база удалённых объектов)` играет роль `tombstone store (хранилища меток удаления)` для синка;
- общий низкоуровневый `core (ядро)` `GLOBUS (SDK)` используется и в `iOS (мобильной ОС Apple)`, и в `Android (мобильной ОС Google)`-версии продукта.

### 9.3. Unconfirmed (не подтверждено)

- Что маршрут в этой сборке реально строится локальным `Valhalla (движком маршрутизации)`-сервисом в рантайме;
- что приложение автоматически материализует сохранённые треки в `GPX (обменном XML-формате)` или `KML (обменном XML-формате)` на диске без команды экспорта;
- точная полная схема таблиц и внутренних ссылок `Realm (объектной базы)` без специализированного `parser (разборщика)`.

## 10. Практические выводы для разработки

| Задача | Куда смотреть в первую очередь | Что помнить |
|---|---|---|
| Понять, как рисуется карта | `GLMap`, `GLMapCore`, `GLMapView`, `default.metallib` | Это собственный движок карты, а не стандартный `MapKit (картографический SDK Apple)` |
| Понять, как строится маршрут | `GLRoute`, `valhalla_guru.json`, `route.getyourmap.com` | Маршрутный слой отделён от слоя карты |
| Понять, как хранится трек | `navigation_track.bin`, `.newTrack2`, `ModelTrack`, `lastRecordedTrackID` | Временная запись и постоянная модель разделены |
| Понять, как устроен sync (синхронизация) | `local.realm`, `sync_metadata.realm`, `deleted_data.realm`, `user.gurumaps.app` | Похоже на объектный sync (синк объектов) с метками удаления |
| Понять офлайн-слой | `vectorMaps/*.vm`, `*.rt`, `*.elv`, `*.vm.cache` | Данные карты, маршрута и высот разведены по разным пакетам |
| Понять экспорт | Символы `ImportedTrackData`, документация `Guru Maps` по импорту/экспорту | Экспортные форматы и внутренний формат — это разные слои |

## 11. Веб-источники, использованные для верификации

- [Guru Maps Manual: Importing & Exporting](https://gurumaps.app/docs/manual/import-export)
- [Guru Maps Manual: Map Sources](https://gurumaps.app/docs/manual/map-sources)
- [Guru Maps Manual: Profile](https://gurumaps.app/docs/manual/profile)
- [Guru Maps Blog: Profile](https://gurumaps.app/blog/2023/02/10/profile)
- [Guru Maps Terms of Service](https://gurumaps.app/terms_of_service)
- [GLOBUS Overview](https://docs.globus.software/)
- [GLOBUS Get Started](https://docs.globus.software/get-started/)
- [GLOBUS FAQ](https://globus.software/docs/troubleshooting/faq/)
- [GLOBUS Terms of Service](https://globus.software/terms_of_service/)
- [GLOBUS Job Page](https://globus.software/jobs/mobile_dev/)
- [GLMapSwift on CocoaPods](https://cocoapods.org/pods/GLMapSwift)
- [TopoGrafix GPX](https://www.topografix.com/gpx.asp)
- [GPX 1.1 Schema](https://www.topografix.com/GPX/1/1/)
- [OGC KML Standard](https://www.ogc.org/standards/kml/)
- [Google KML Reference](https://developers.google.com/kml/documentation/kmlreference)
- [Protocol Buffers Overview](https://protobuf.dev/overview/)
- [SQLite: Appropriateness Uses](https://www.sqlite.org/whentouse.html)

## 12. Safety Note

- Исследование выполнено в `read-only (только чтение)` режиме.
- Не выполнялись: удаление данных, patching (патчинг) bundle (пакета приложения), переподпись, запись в `SQLite (встраиваемую базу)`, очистка контейнера, изменение системных настроек.
- Приложение изначально не было запущено.
- Приложение было открыто только после явного разрешения пользователя.
- После запуска не использовались `debugger (отладчик)`, `Frida (инструмент динамической инструментализации)` или иные вмешивающиеся техники.
- Часть сетевых наблюдений ограничена тем, что на машине есть локальный `proxy (прокси)` `gost` на `127.0.0.1:8080`, через который шёл трафик не только `Guru Maps`, но и других приложений.
