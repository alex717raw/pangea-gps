---
type: Research Evidence
title: "GPS Tracks 2.1.2 — инженерный аудит установленного приложения"
description: "Инженерное исследование внешнего продукта как доказательство для будущих решений Pangea GPS."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/competitor-analysis/technical-stacks/gps-tracks-engineering-review"
source_path: "reference-library/external-reference/competitor-analysis/technical-stacks/gps-tracks-engineering-review.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-11"
timestamp: "2026-07-11T00:00:00Z"
last_reviewed: "2026-07-11"
lifecycle: external_reference
risk_scope: medium
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:competitive-architecture"]
evidence_tier: mixed
related_concepts: []
tags: ["research-evidence", "reference-library", "competitive-architecture"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
empty_field_reason: no_additional_related_concepts_recorded
---

# GPS Tracks 2.1.2 — инженерный аудит установленного приложения

Дата исследования: 2026-07-11  
Тип исследования: локальный read-only (только чтение) reverse engineering (реверс-инжиниринг) установленного приложения  
Цель: определить архитектуру, технологический стек, данные, карты, сеть, синхронизацию, телеметрию и инженерные риски без доступа к исходному коду

## 1. Краткий вывод

GPS Tracks — нативное macOS-приложение из Mac App Store, построенное на AppKit и MapKit. Это не Catalyst-приложение и не перенос iOS-интерфейса. Основная архитектура — традиционный оконный AppKit-интерфейс с внутренним Swift-модулем `GPSTracksKit`, Core Data/SQLite для локальной модели, CloudKit/iCloud для синхронизации, StoreKit для подписок и Sentry для ошибок и сетевой телеметрии.

Картографический renderer (движок отрисовки) — Apple MapKit/VectorKit. Дополнительные карты реализованы как растровые XYZ tile overlay (слои квадратных тайлов) через собственные `MapTileOverlay` и `MapTileOverlayRenderer`. Названия Mapbox встречаются как названия поставщиков/стилей, но отдельного Mapbox SDK нет. Также не обнаружены MapLibre, PMTiles, MBTiles, GeoPackage, MVT/PBF, стили Mapbox Style JSON, sprites (растровые наборы символов) или glyphs (шрифтовые символы карт).

Текущее локальное состояние исправно, но профиль практически пуст: база прошла `integrity_check`, все пользовательские таблицы имеют 0 записей, offline-карт (карт без сети) нет, iCloud-контейнер пуст, аварий Sentry нет. Поэтому архитектура подтверждена хорошо, а масштабируемость, offline-сценарии и конфликтная синхронизация остаются непроверенными.

Главные риски:

1. `NSAllowsArbitraryLoads = true` разрешает приложению произвольный незашифрованный HTTP-трафик.
2. Sentry 8.51.1 использует `captureFailedRequests`, `dataSwizzling` и `NetworkTracking`; для GPS-продукта обязательно проверить удаление координат, токенов и персональных данных перед отправкой.
3. Core Data хранит изображения как BLOB внутри основной SQLite и не показывает явных индексов по времени/координатам — потенциальный риск на больших историях.
4. В `Info.plist` остался старый Fabric/Crashlytics-конфиг, хотя активна Sentry и Firebase/Crashlytics не связан с бинарником.
5. При запуске AppKit зафиксировал предупреждения о неверном имени asset (ресурса) `play.png` и о secure state restoration (безопасном восстановлении состояния окна).

## 2. Матрица подтверждённого стека

| Слой | Вывод | Доказательство | Уверенность | Инженерное значение |
|---|---|---|---|---|
| Дистрибуция | Mac App Store | `_MASReceipt/receipt`; `spctl`: `source=Mac App Store` | Высокая | Обновления и доверие контролируются App Store |
| Тип приложения | Нативное macOS, не Catalyst | `DTPlatformName=macosx`, `CFBundleSupportedPlatforms=MacOSX`, стандартный `Contents/MacOS` | Высокая | Поведение определяется AppKit/macOS, а не UIKit |
| UI (интерфейс) | AppKit, storyboard/nib | `NSMainStoryboardFile=Main`; десятки `.nib` и `.storyboardc`; `AppKit.framework` | Высокая | Традиционная controller-based (контроллерная) архитектура |
| Языки | Swift + Objective-C runtime (среда Objective-C) | Swift-классы `_TtC12GPSTracksKit…`, Objective-C selectors (селекторы) и свойства | Высокая | Смешанный код усложняет границы владения и миграцию UI |
| Внутренняя модульность | `GPSTracksKit` как встроенный Swift-модуль | `GPSTracksKit_GPSTracksKit.bundle`, классы `CoreDataManager`, `CloudKitManager`, `ServerManager` | Высокая | Бизнес-логика частично отделена от оконных контроллеров |
| Карта | MapKit/VectorKit | Linked frameworks (связанные библиотеки) `MapKit`, `CoreLocation`; runtime-файлы VectorKit | Высокая | Apple управляет базовым renderer, камерой и системными картами |
| Дополнительные карты | Растровые XYZ-тайлы через MapKit overlay (слой) | `MapTileOverlay`, `MapTileOverlayRenderer`, URL-шаблоны `{z}/{x}/{y}` | Высокая | Простая интеграция, но нет нативного vector/offline-first (векторного, ориентированного на работу без сети) стека |
| Треки и слои | Собственные MapKit renderers (отрисовщики) | `TrackPathOverlayRenderer`, `mapView:rendererForOverlay:` | Высокая | Продуктовый слой контролирует треки, точки, измерения и рисунки |
| Локальные данные | Core Data поверх SQLite | `CoreData.framework`, `.momd`, `GPS_Tracks.sqlite`, таблицы `Z*` | Высокая | Единая объектная модель и миграции Core Data |
| Sync (синхронизация) | CloudKit + iCloud Documents + KVS | entitlements (разрешения) CloudKit/CloudDocuments, `CloudKitManager`, iCloud-контейнер | Высокая | Есть платформенная синхронизация Apple |
| Аккаунт/обмен | Собственный HTTPS backend (серверная часть), точный base URL не доказан | `ServerManager.swift`, `/api/users/*`, `/api/tracks/*`, `TrackSharingManager` | Средняя | Отдельный сервер обслуживает аккаунты, друзей и live tracking (живое отслеживание) |
| Покупки | StoreKit, Pro/Premium subscriptions (подписки) | `StoreKitManager`, продуктовые идентификаторы, StoreKit preferences (настройки) | Высокая | Offline-карты и расширенные функции монетизируются подпиской |
| Архивы | ZIPFoundation | `ZIPFoundation_ZIPFoundation.bundle`, Swift-классы `ZIPFoundation` | Высокая | Используется для KMZ/ZIP импорта и экспорта |
| Телеметрия | Sentry Cocoa 8.51.1 | активный Sentry session cache (кэш сессии), SDK metadata (метаданные), DSN в бинарнике | Высокая | Ошибки, сессии, breadcrumbs (след событий) и часть сетевых отказов могут отправляться наружу |

## 3. Идентификация, сборка и защита пакета

| Параметр | Значение |
|---|---|
| Путь | `/Applications/GPS Tracks.app` |
| Bundle ID (идентификатор пакета) | `com.dmorneault.gpstracks` |
| Версия | `2.1.2` |
| Build (номер сборки) | `135` |
| Team ID | `6KX87762X8` |
| Минимальная macOS | `12.0` |
| SDK (комплект разработки) | macOS 15.2 |
| Xcode | 16.2 (`16C5032a`) |
| Архитектуры | `arm64` + `x86_64` |
| Mach-O flags (флаги бинарника) | `PIE`, `NOUNDEFS`, `TWOLEVEL` |
| Подпись | Валидна; hardened runtime (усиленная среда выполнения) включён |
| Размер | 8.6 MiB занято на диске; главный executable (исполняемый файл) 10,161,856 логических байт |
| App Store category (категория) | Travel |

`codesign --verify --deep --strict` завершился успешно. `spctl` принял пакет как Mac App Store. Бинарник universal (универсальный) и содержит обе основные macOS-архитектуры.

Приложение добавлено в `/Applications` 2026-07-08 15:39:15 UTC. Sandbox-контейнер создан раньше — 2026-04-04 13:55:32 EEST. Это указывает на сохранение пользовательского контейнера после переустановки или обновления, а не на новую чистую установку.

## 4. Архитектура UI, карты и взаимодействия

```mermaid
flowchart TD
    A["AppKit окна, storyboard и view controllers"] --> B["GPSTracksKit: managers и модели"]
    A --> C["MapKit: камера, жесты и базовая карта"]
    B --> D["Core Data / SQLite"]
    B --> E["CloudKit / iCloud"]
    B --> F["StoreKit"]
    B --> G["Собственный backend и tile providers"]
    B --> H["ZIPFoundation: GPX/KML/KMZ/CSV/NMEA"]
    B --> I["MapTileOverlay и TrackPathOverlayRenderer"]
    J["Sentry"] -. "ошибки, сессии, сеть" .-> A
    J -.-> B
```

### 4.1. Владение слоями

- MapKit владеет базовой картой, камерой `MKMapCamera`, region (областью), zoom range (диапазоном масштаба) и системными жестами.
- AppKit-контроллеры владеют окнами, меню, таблицами, печатью и пользовательскими инструментами.
- Продуктовый слой поверх MapKit владеет drop pins (установкой точек), измерением расстояния/площади, ручным и дорожным построением маршрута, context menu (контекстным меню), рисунками и трековыми overlays (слоями).
- `GPSTracksKit` владеет Core Data, CloudKit, StoreKit, картографическими тайлами, импортом/экспортом, аккаунтом и обменом треками.

Доказательства продуктового interaction layer (слоя взаимодействий): `mouseDown:`, `mouseDragged:`, `mouseUp:`, `rightMouseDown:`, `NSGestureRecognizerDelegate`, `measureMapTapAtCoordinate:`, `dropPinAtCoordinate:`, `calculateDropPinRoute…`, `mapView:rendererForOverlay:`.

### 4.2. Карты

Подтверждены следующие семейства источников:

- Apple Street Maps — выбранный текущий тип (`mapTypeString=appleStreet`).
- `maps.gpstracks.app` — light/dark/topo/open streets/satellite hybrid/hillshading/contours.
- OpenStreetMap и OpenSeaMap.
- USGS National Map.
- ArcGIS Online raster tile services (сервисы растровых тайлов).
- FAA/NOAA tiles (тайлы) из Amazon S3.
- Статические упоминания TomTom, AccuTerra, Thunderforest и Mapbox styles (стилей).

Важно: наличие строки поставщика в бинарнике подтверждает поддержку/каталог, но не доказывает, что источник использовался в текущей сессии.

### 4.3. Offline-поведение

Существуют `MapTileDownloadManager`, `ZMAPDOWNLOAD`, счётчики тайлов, фоновые `URLSession` и загрузка областей/треков/папок точек. Это подтверждает raster tile download (загрузку растровых тайлов) для работы без сети. В текущем профиле:

- `ZMAPDOWNLOAD = 0`;
- `Documents` не содержит файлов;
- app-specific iCloud folders (папки приложения в iCloud) пусты;
- runtime tile cache (кэш тайлов выполнения) не обнаружен;
- виден только системный MapKit/GeoServices cache (системный кэш карт Apple).

Следовательно, функция существует, но её целостность, объём, eviction (вытеснение), возобновление загрузки и поведение без сети здесь не проверены.

### 4.4. Что не обнаружено

Не обнаружены отдельные Mapbox/MapLibre SDK, PMTiles, MBTiles, GeoPackage, MVT/PBF, vector style JSON (JSON-стили векторных карт), sprites или glyphs. Вывод ограничен установленной сборкой `2.1.2+135`: скрытая серверная конвертация форматов не исключена.

## 5. Данные и persistence (постоянное хранение)

### 5.1. Store (хранилище)

Активный файл:

`/Users/admin/Library/Containers/com.dmorneault.gpstracks/Data/Library/Application Support/db/GPS_Tracks.sqlite`

- Размер: 389,120 байт.
- Открыт приложением вместе с `-wal` и `-shm`, то есть используется WAL-паттерн (журнал упреждающей записи).
- `PRAGMA integrity_check` вернул `ok`.
- Активная модель: `GPS_Tracks 7`.
- В пакет встроено семь поколений модели — от `GPS_Tracks` до `GPS_Tracks 7`.

### 5.2. Предметные сущности

Подтверждены треки, сегменты и точки; импортированные треки; course points (курсовые точки); speed/altitude points (точки скорости/высоты); waypoints (путевые точки) и группы; изображения; папки; теги; drawing overlays (рисованные слои); custom maps (пользовательские карты); map sets/layers/downloads (наборы, слои и загрузки карт); friends/friend groups (друзья и группы); overlays (наложения).

Все проверенные пользовательские таблицы содержат `0` строк. Это защищает приватность анализа, но не даёт измерить реальную производительность.

### 5.3. Инженерные свойства модели

- Координаты, высоты, точность, скорость, курс, время и heart rate (пульс) хранятся в Core Data.
- Изображения и thumbnails (миниатюры) предусмотрены как BLOB внутри `ZIMAGE`; на больших библиотеках это может увеличивать SQLite, WAL, backup (резервное копирование) и стоимость миграций.
- В найденной схеме индексы в основном обслуживают relationships (связи). Явных индексов по `ZDATE`, `ZLATITUDE`, `ZLONGITUDE` не видно. Это не доказывает медленную работу, но требует нагрузочного профилирования на миллионах `ZTRACKPOINT`.
- `ZFRIEND` содержит поле `ZPRIVATEKEY`, а бинарник содержит `KeychainWrapper` и `gpsTracksLiveToken`. Токен, вероятно, хранится в Keychain (Связке ключей), но семантику и защиту `ZPRIVATEKEY` без исходного кода подтвердить нельзя.
- Семь версий модели показывают зрелую миграционную историю, одновременно повышая риск ошибок lightweight migration (лёгкой миграции) на старых пользовательских базах.

## 6. Sync, аккаунт и монетизация

### 6.1. CloudKit/iCloud

Подтверждены production CloudKit (рабочая среда CloudKit), CloudDocuments, KVS (хранилище ключ-значение) и контейнер `iCloud.com.dmorneault.gpstracks`. В preferences есть `manualSyncDate=2026-04-04 10:55:34 UTC`; текущие локальный iCloud-каталог и Mobile Documents содержат 0 файлов.

На запуске 2026-07-11 были события KVS synchronize/get-change-token/save-change-token. Ошибок CloudKit в проверенной части журнала не обнаружено.

### 6.2. Собственный аккаунт и sharing (обмен)

Статически подтверждены пути:

- `/api/users/validate`
- `/api/users/verify`
- `/api/users/account`
- `/api/users/subscription`
- `/api/users/friends`
- `/api/users/friends/requests`
- `/api/users/tracks`
- `/api/tracks/update`
- `/api/tracks/shared`

`https://gpstracks.app/` присутствует в бинарнике и, вероятно, является base URL (базовым адресом), но точное соединение строки с перечисленными путями не доказано. Свежий запрос к серверу намеренно не выполнялся.

### 6.3. StoreKit

Подтверждены Pro/Premium и auto-renewing yearly subscription (автопродлеваемая годовая подписка). Offline-карты, custom tile URLs (пользовательские адреса тайлов), измерения и ручные маршруты описаны как Pro-функции. Текущий статус подписки и receipt (чек) не извлекались: это не требуется для архитектурного анализа и затрагивает пользовательские данные.

## 7. Network surface (сетевая поверхность)

### 7.1. Наблюдаемое выполнение

Приложение уже было запущено пользователем; старт процесса: 2026-07-11 14:30:23 EEST, PID 21564. На старте зафиксирован один успешный TLS-запрос на TCP/443: HTTP/2, статус 200, 667 байт запроса и 278 байт ответа. Unified log (единый системный журнал) скрывает hostname (имя узла), поэтому приписывать его Sentry, StoreKit или backend нельзя.

При двух снимках `lsof` активных TCP/UDP-сокетов, listeners (слушающих портов) и loopback connections (локальных соединений) у PID 21564 не было. Дочерних helper processes (вспомогательных процессов) не обнаружено.

### 7.2. Статические адреса

| Назначение | Адрес | Статус доказательства |
|---|---|---|
| Elevation API (API высот) | `https://elevation.gpstracks.app/v1/mapzen?locations=%@` | Подтверждено бинарником |
| GPS Tracks maps | `https://maps.gpstracks.app/api/maps/...` | Подтверждено бинарником |
| OSM | `https://tile.openstreetmap.org/` | Подтверждено бинарником |
| USGS | `https://basemap.nationalmap.gov/...` | Подтверждено бинарником |
| FAA/NOAA | `https://dmsoftwaresolutions.s3.amazonaws.com/maps/...` | Подтверждено бинарником |
| ArcGIS raster | `http://services.arcgisonline.com/...` | Подтверждено бинарником; HTTP |
| OpenSeaMap | `http://tiles.openseamap.org/seamark/` | Подтверждено бинарником; HTTP |
| Sentry ingest (приём событий) | `ingest.sentry.io`, DSN встроен | Подтверждено бинарником и cache (кэшем) |

Строка `http://localhost:8969/stream` находится рядом с внутренними символами Sentry profiler (профилировщика) и `SENTRY_DSN`. Порт 8969 не слушался, приложение к нему не подключалось. Это артефакт Sentry SDK, а не доказательство локального картографического сервера GPS Tracks.

## 8. Telemetry и privacy (телеметрия и приватность)

Sentry Cocoa `8.51.1` подтверждён cache envelope metadata (метаданными кэшированного конверта событий):

- integrations: `AutoBreadcrumbTracking`, `AutoSessionTracking`, `NetworkTracking`, `Crash`;
- features: `captureFailedRequests`, `dataSwizzling`;
- environment: `production`;
- release: `com.dmorneault.gpstracks@2.1.2+135`.

Текущая Sentry-сессия имеет `status=ok`, `errors=0`. В очереди 0 envelopes (конвертов событий), crash reports (отчётов об авариях) — 0. Preference `sendCrashLogs=1` подтверждает включённую отправку crash logs (журналов аварий).

Наличие в SDK классов session replay (воспроизведения сессии), screenshots (снимков экрана) и profiling (профилирования) не доказывает, что функции включены. Доказательств отправки координат, тел запросов, изображений или пользовательских треков не обнаружено. Однако из-за `NetworkTracking`, `captureFailedRequests` и чувствительности GPS-данных необходим исходниковый аудит `SentrySDK.start`, `beforeSend`, `beforeBreadcrumb`, `failedRequestTargets`, фильтрации заголовков и URL query (параметров адреса).

В `Info.plist` остаётся секция `Fabric`/`Crashlytics` со старым API key (ключом API). Firebase/Crashlytics framework (библиотека) не связан с приложением и не присутствует среди embedded frameworks (встроенных библиотек). Наиболее вероятно, что это мёртвый legacy config (устаревший конфиг), который следует удалить после проверки сборки.

## 9. Sandbox и безопасность

### 9.1. Подтверждённые ограничения

App Sandbox включён. Разрешены:

- исходящие сетевые соединения;
- location (геопозиция);
- read/write (чтение/запись) только файлов, выбранных пользователем;
- CloudKit и iCloud Documents;
- production push notifications (рабочие push-уведомления);
- собственная keychain access group (группа доступа Связки ключей).

Разрешение network server (сетевого сервера) отсутствует. Фактических listeners тоже нет. Это снижает локальную attack surface (поверхность атаки).

### 9.2. Риски

| Приоритет | Риск | Обоснование | Что проверить/исправить |
|---|---|---|---|
| P1 | Глобальный ATS bypass (обход транспортной безопасности) | `NSAllowsArbitraryLoads=true`, HTTP tile endpoints и пользовательские HTTP URL | Убрать глобальное разрешение; оставить точечные исключения; предупреждать о HTTP custom sources |
| P1 | Возможная утечка GPS/авторизации в telemetry | Sentry network tracking + failed requests + data swizzling | Redaction (удаление чувствительных данных) URL, coordinates, headers, user IDs; отдельные тесты |
| P1 | Масштабирование Core Data | BLOB-изображения; нет видимых time/geospatial indexes (временных/географических индексов) | Нагрузочная база, Instruments, fetch plans (планы выборок), external binary storage (внешнее хранение бинарных данных) |
| P1/P2 | Секретоподобное поле в SQLite | `ZFRIEND.ZPRIVATEKEY`, смысл не подтверждён | Проверить, является ли это секретом; при необходимости перенести в Keychain/зашифровать |
| P2 | Избыточные location declarations (описания геопозиции) | Одновременно Always/WhenInUse/Temporary/legacy usage keys | Оставить минимально требуемые ключи и согласовать privacy copy (текст приватности) |
| P2 | Legacy Crashlytics config | Fabric API key присутствует, Crashlytics отсутствует | Удалить мёртвую конфигурацию и автоматизировать проверку пакета |
| P3 | Sentry packaging anomaly (аномалия упаковки) | Код Sentry присутствует в main executable, отдельный 84,528-byte framework не связан и не загружен | Проверить mergeable/static linking (сливаемое/статическое связывание) и фазу Embed Frameworks |

## 10. Runtime diagnostics (диагностика выполнения)

| Наблюдение | Серьёзность | Вывод |
|---|---|---|
| Подпись и Gatekeeper-проверка успешны | Положительно | Пакет не повреждён |
| SQLite `integrity_check=ok` | Положительно | Локальное хранилище структурно цело |
| Sentry session `ok`, errors `0` | Положительно | В наблюдаемой сессии нет зафиксированных аварий |
| Location authorization `Denied` | Информационно | Пользователь запретил геопозицию; приложение продолжило работу |
| `play.png` почти совпадает с asset name (именем ресурса) | P2/P3 | Возможна неоднозначная загрузка иконки; использовать точное имя из Asset Catalog |
| `applicationSupportsSecureRestorableState:` не реализован явно | P2 | Добавить opt-in (явное включение) безопасного восстановления состояния |
| ViewBridge Code 18 | Низкая | Журнал сам маркирует как benign unless unexpected (безопасное, если ожидаемо) |
| CoreLocation `activityType` decode failure | Низкая/неясная | Может быть системным диагностическим сообщением; проверить на целевых версиях macOS |

## 11. Форматы и функции

Подтверждены:

- регистрация как Editor (редактор) GPX, KML и KMZ;
- импорт GPX, KML, CSV, BIN и NMEA;
- экспорт треков/точек в GPX, KML, KMZ;
- печать пользовательских PDF-карт;
- измерение расстояния и площади;
- маршруты по дорогам через `MKDirections` и прямые/ручные маршруты;
- elevation lookup (получение высоты) для треков и точек;
- фотографии/миниатюры для трековых точек и waypoints;
- пользовательские tile servers (серверы тайлов);
- iCloud sync, sharing и friend tracking (отслеживание друзей).

## 12. Хрупкие места архитектуры

1. **Смешение старого и нового стека.** AppKit storyboard/nib и Objective-C selectors сосуществуют со Swift managers (менеджерами) и Combine. Это рабочая архитектура, но ownership (владение), threading (поточность) и error propagation (передача ошибок) могут быть неочевидны.
2. **Большая ответственность Core Data store.** Треки, фотографии, карты, friends, drawings и overlays находятся в одной модели с семью версиями миграций.
3. **Зависимость от внешних raster providers (поставщиков растра).** HTTP/HTTPS, лимиты, лицензии и изменение URL могут ломать отдельные слои независимо от релиза приложения.
4. **Offline как загрузка тайлов, а не пакетный векторный runtime.** Масштабируемость на большие страны хуже, чем у PMTiles/MBTiles/MapLibre-подхода; обновления и eviction сложнее.
5. **Два sync domains (домена синхронизации).** CloudKit/iCloud и собственный backend существуют параллельно; без исходного кода нельзя проверить source of truth (источник истины), conflict resolution (разрешение конфликтов) и idempotency (идемпотентность).
6. **Telemetry пересекает сеть и storage.** Sentry автоматически отслеживает сеть, Core Data и file I/O capabilities (возможности файлового ввода-вывода) SDK; конфигурация должна быть максимально явной.

## 13. Приоритетный план инженерной проверки

### P1 — до использования архитектуры как образца

1. Проверить ATS и перевести встроенные tile endpoints на HTTPS; пользовательский HTTP сделать явным opt-in с предупреждением.
2. Провести source-level privacy review (проверку приватности по исходникам) Sentry и backend-клиента: координаты, email, tokens, query, headers, breadcrumbs.
3. Создать нагрузочную базу: 1–10 млн track points, 10–50 тыс. waypoints, изображения и несколько offline-регионов; измерить launch, map pan, import/export, migration и sync.
4. Проверить `ZFRIEND.ZPRIVATEKEY`, Keychain usage (использование Связки ключей) и logout/data deletion (выход и удаление данных).

### P2 — надёжность релиза

1. Прогнать миграции каждой модели `GPS_Tracks` → `GPS_Tracks 7` на копиях тестовых баз.
2. Проверить offline download resume/cancel (возобновление/отмену), очистку, quota (квоту), повреждённые тайлы и отсутствие сети.
3. Проверить CloudKit conflicts (конфликты), повторную доставку, удаление и два устройства.
4. Исправить AppKit warnings, удалить legacy Fabric config и проверить упаковку Sentry.
5. Добавить контрактные тесты поставщиков карт и elevation API без фиксации пользовательских координат в логах.

### P3 — архитектурное развитие

1. Для Pangea GPS рассматривать этот продукт как reference (референс) UX/импорта/MapKit overlays, но не как offline-first vector architecture (векторную архитектуру без сети).
2. Для региональных карт и overlanding (автоэкспедиций) отдельно оценивать MapLibre Native + PMTiles/MBTiles/GeoPackage и локальный routing engine (движок маршрутизации).
3. Разделить большие binary assets (бинарные ресурсы), трековые time-series (временные ряды) и метаданные по независимым storage policies (политикам хранения).

## 14. Подтверждено / вероятно / не подтверждено

### Подтверждено

- Native macOS AppKit/MapKit, Swift + Objective-C runtime.
- Mac App Store, Sandbox, valid signature (валидная подпись), hardened runtime, universal binary.
- Core Data/SQLite, модель версии 7, CloudKit/iCloud, StoreKit.
- `GPSTracksKit`, ZIPFoundation, Sentry Cocoa 8.51.1.
- Raster XYZ tile overlays, offline tile download code path (путь кода), GPX/KML/KMZ/CSV/NMEA.
- Активная Sentry session и включённый `sendCrashLogs`.
- Пустой пользовательский профиль и целая SQLite.
- Нет активного localhost service (локального сервиса) или listener.

### Вероятно

- `https://gpstracks.app/` — base URL собственного account/sharing backend.
- Встроенный `Sentry.framework` — mergeable/static packaging artifact (артефакт сливаемой/статической упаковки), а исполняемый код Sentry объединён с главным бинарником.
- `gpsTracksLiveToken` хранится через KeychainWrapper, но это не проверялось.
- Offline tiles хранятся файлово, а `ZMAPDOWNLOAD` хранит metadata (метаданные) загрузки; текущий профиль не содержит примера.

### Не подтверждено

- Реальное поведение на больших данных и длительной записи GPS.
- Conflict semantics (семантика конфликтов) между CloudKit и собственным backend.
- Точный жизненный цикл и шифрование `ZPRIVATEKEY`.
- Включены ли Sentry performance tracing, profiling, screenshot или session replay.
- Текущий статус Pro/Premium subscription.
- Доступность и лицензионные условия статически найденных сторонних карт на дату исследования.

## 15. Ограничения анализа

Это package/runtime review (аудит пакета и выполнения), а не source-code audit (аудит исходного кода). Без исходников невозможно доказательно проверить алгоритмы, гонки потоков, memory ownership (владение памятью), обработку всех ошибок, тестовое покрытие, серверную реализацию, криптографию и бизнес-правила.

Приложение не запускалось, не перезапускалось и не автоматизировалось исследователем. Не выполнялись live remote probes (свежие запросы к внешним серверам), localhost probes (запросы к локальным портам), packet capture (перехват трафика), debugger attach (подключение отладчика), Frida или чтение пользовательских треков/координат.

## 16. Источники локальных доказательств

- `/Applications/GPS Tracks.app/Contents/Info.plist`
- `/Applications/GPS Tracks.app/Contents/MacOS/GPS Tracks`
- `/Applications/GPS Tracks.app/Contents/Frameworks/Sentry.framework`
- `/Applications/GPS Tracks.app/Contents/Resources/GPS_Tracks.momd`
- `/Applications/GPS Tracks.app/Contents/Resources/Base.lproj/Main.storyboardc`
- `/Users/admin/Library/Containers/com.dmorneault.gpstracks`
- `/Users/admin/Library/Mobile Documents/iCloud~com~dmorneault~gpstracks`
- Unified log за 2026-07-11 и `lsof` процесса PID 21564

## 17. Safety note (примечание о безопасности)

- Исследование выполнено только на чтение.
- Приложение уже было запущено пользователем; исследователь его не запускал и не закрывал.
- Не изменялись пакет, подпись, permissions (права), quarantine (карантин), preferences, контейнер, SQLite, кэши или системные настройки.
- Не использовались `sudo`, debugger, network proxy (сетевой прокси), packet capture или неизвестные HTTP-запросы.
- Пользовательское содержимое не извлекалось; анализ ограничен схемой, счётчиками, метаданными и системными предупреждениями.
