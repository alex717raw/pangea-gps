---
type: Research Evidence
title: Topo Maps+ 10.2 — инженерный аудит установленного приложения
description: Локальный доказательный реверс-инжиниринг архитектуры, картографического движка, offline-хранилищ, сети, синхронизации, телеметрии и рисков Topo Maps+ для macOS.
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: reference-library/external-reference/competitor-analysis/technical-stacks/topo-maps-plus-engineering-review
source_path: reference-library/external-reference/competitor-analysis/technical-stacks/topo-maps-plus-engineering-review.md
owner: project_owner
maintainer: project_team
audience: mixed
created: "2026-07-11"
timestamp: "2026-07-11T14:58:00+03:00"
last_reviewed: "2026-07-11"
lifecycle: external_reference
risk_scope: high
framework_levels: [2, 5]
source_ids: [local-installed-app, local-runtime-artifacts, openssl-primary-source]
evidence_tier: 1
related_concepts:
  - /reference-library/external-reference/competitor-analysis/technical-stacks/competitor-tech-analysis.md
  - /reference-library/external-reference/technology-options/cartography/maplibre.md
  - /reference-library/external-reference/technology-options/cartography/protomaps-offline-formats.md
tags: [competitors, topo-maps-plus, mac-catalyst, scene-kit, metal, vector-tiles, offline-maps, reverse-engineering, research-evidence, framework-level-5]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: passed
---

# Topo Maps+ 10.2 — инженерный аудит установленного приложения

Дата исследования: 2026-07-11  
Срез приложения: `10.2 (669)`  
Метод: локальный read-only (только чтение) reverse engineering (реверс-инжиниринг) установленного пакета и уже существующих runtime artifacts (следов выполнения)

## 1. Краткий вывод

Topo Maps+ — зрелое Mac Catalyst-приложение: основная кодовая база UIKit работает на macOS через iOSSupport, отдельные панели реализованы на SwiftUI, а macOS-интеграции используют AppKit. Главная карта — не стандартный `MKMapView`, а собственный гибридный renderer (отрисовщик) на SceneKit/Metal с `GPMapView`, собственной камерой, raster/vector tile managers (менеджерами растровых/векторных тайлов), MVT parser/styler (парсером/стилизатором векторных тайлов), DEM (цифровой моделью рельефа) и пользовательскими shaders (шейдерами).

Картографическая архитектура значительно глубже, чем у GPS Tracks:

- единый raster/vector renderer;
- собственные стили `GlacierTopoMapStyles` и `HybridMapStyle`;
- hillshade (теневая отмывка), slope angle (углы склонов), elevation heat map (тепловая карта высот), 3D terrain (трёхмерный рельеф);
- собственный SQLite-формат `.gptiles` для tile storage (хранилища тайлов);
- импорт MBTiles, GeoPDF/TIFF, Shapefile и CSV через GDAL;
- отдельная offline trail database (база троп без сети) с OSM nodes/ways/relations (узлами, линиями и отношениями);
- Mapbox Directions для walking routes (пешеходных маршрутов) и собственный trail snapping (привязка к тропам).

Архитектура функционально сильная, но накопила большой legacy burden (груз устаревших решений): Core Data model version 44 (версия модели 44), Parse iOS 1.17.1, Bolts 1.9.1, GDAL 3.2.1 и OpenSSL 1.1.1w. Наиболее серьёзные находки:

1. OpenSSL 1.1.1w загружен в процесс, хотя ветка 1.1.1 не получает публичных security fixes (исправлений безопасности) с 2023-09-11.
2. Core Data сообщает несовпадение 64-битного `timestamp` в классе `GPImageAsset` с 32-битным полем модели.
3. Приложение пишет в обычный sandbox log (журнал песочницы) подробные атрибуты аккаунта, подписки, onboarding, выбранных активностей, целей и карт.
4. В `MapSources.plist` находятся 48 охотничьих источников с датами 2015–2017; ни один из них не помечен `deprecated=true`.
5. ATS (транспортная безопасность приложений) допускает HTTP для ряда доменов; реальное обращение к `http://ip-api.com` подтверждено сетевым кэшем.
6. За первые примерно 20 минут зарегистрировано 525 HTTP-ответов класса 2xx, 1 ответ 404 и один отменённый запрос; новый контейнер вырос до 90 MiB.

Текущий пользовательский профиль почти пуст: маршрутов, точек, offline-регионов, команд и trail graph data (данных графа троп) нет. Поэтому устройство renderer и storage (хранилища) подтверждено хорошо, но масштабируемость на больших пользовательских данных не проверена.

## 2. Матрица подтверждённого стека

| Слой | Что обнаружено | Подтверждение | Уверенность | Инженерное значение |
|---|---|---|---|---|
| Дистрибуция | Mac App Store | `_MASReceipt/receipt`, `spctl: source=Mac App Store` | Высокая | Обновление и доверие идут через App Store |
| Runtime (среда выполнения) | Mac Catalyst | UIKit из `/System/iOSSupport`, `UIDeviceFamily=6`, `UIApplicationSceneManifest` | Высокая | Общая iPad/macOS кодовая база с Catalyst-ограничениями |
| UI (интерфейс) | UIKit + SwiftUI + AppKit bridge (мост) | Связанные UIKit, SwiftUI, AppKit; `UIViewController`; `GPCardSwiftUIViewController` | Высокая | Гибридный UI усложняет lifecycle (жизненный цикл) и тестирование |
| Основная карта | Собственный `GPMapView` на SceneKit/Metal | `SCNView`, `SCNMapSceneNode`, Metal shaders, SceneKit callbacks | Высокая | Renderer полностью контролируется продуктом |
| Векторная карта | Собственный MVT pipeline (конвейер) | `GPVectorTileParser`, `GPVectorTileStyler`, `GPUnifiedVectorMapRenderer` | Высокая | Нет зависимости от Mapbox/MapLibre renderer |
| Raster (растр) | Собственные tile providers/managers (поставщики/менеджеры тайлов) | `GPMapSceneRasterTileManager`, `.gptiles`, URL catalogs | Высокая | Одновременно поддерживаются raster и vector sources (источники) |
| Terrain (рельеф) | DEM, hillshade, slope, heat map, 3D mesh (сетка) | DEM shaders, `mapbox-dem`, `GPHillshadeShaderProvider` | Высокая | Сильный outdoor-рельефный слой |
| MapKit | Вспомогательный слой | MapKit связан; `MKPolygonRenderer`, `mapView:rendererForOverlay:` | Средняя/высокая | MapKit используется, но не является главным renderer |
| Local persistence (локальное хранение) | Core Data + SQLite | `ManagedData.sqlite`, `.momd`, Core Data runtime | Высокая | Главная пользовательская модель |
| Offline maps (карты без сети) | `.gptiles` SQLite packages (пакеты) | `tiles`, `downloaded_maps`, `downloaded_region`, pending queue (очередь) | Высокая | Собственный управляемый tile store |
| Offline routing (маршрутизация без сети) | OSM graph database (графовая база) | `trails.sqlite`: nodes, ways, relations, coordinates, tags | Высокая | Возможна локальная привязка к тропам |
| Геоформаты | GDAL 3.2.1 + PROJ database (база проекций) | `GPGdal.framework`, `proj.db`, строки исходников GDAL 3.2.1 | Высокая | Импорт сложных GIS-форматов |
| Backend (серверная часть) | Parse/Back4App + AWS | Parse 1.17.1, Bolts, Back4App URLs, AWS SDK/S3/API Gateway | Высокая | Аккаунты, команды, sync и assets зависят от нескольких backend-систем |
| Sync (синхронизация) | Parse + iCloud Documents/KVS | `syncDirty`, `syncObjectId`, Parse fields; iCloud entitlements; KVS runtime events | Высокая | Два независимых sync-домена |
| Телеметрия | Bugsnag + Bugsnag Performance + Customer.io | Bundles, privacy manifests, OTLP cache, Customer.io endpoints, Event Attribution log | Высокая | Обширное наблюдение за поведением и производительностью |
| Подписки | StoreKit, несколько уровней доступа | StoreKit, `ZGPSUBSCRIPTION`, subscription UI/symbols | Высокая | Maps/features gated (функции ограничиваются) подпиской |
| Интеграции | CarPlay, Watch, Photos, ZOLEO | Scene manifest, WatchConnectivity, Photos entitlement, ZOLEO managers | Высокая | Большая поверхность интеграций и разрешений |

## 3. Идентификация, сборка и пакет

| Параметр | Значение |
|---|---|
| Путь | `/Applications/Topo Maps+.app` |
| Bundle ID (идентификатор пакета) | `app.glacierpeak.topomaps-mac` |
| Версия | `10.2` |
| Build (сборка) | `669` |
| Team ID | `E469229WJM` |
| Минимальная macOS | `14.0` |
| SDK (комплект разработки) | macOS 26.5 |
| Xcode | 26.5 (`17F42`) |
| Архитектуры | `arm64` + `x86_64` |
| Подпись | Валидна; hardened runtime (усиленная среда выполнения) включён |
| Категория | Navigation |
| Размер пакета | 129 MiB на диске |
| Main executable (главный файл) | 76,812,064 логических байт |
| `Assets.car` | 60,428,984 логических байта |
| `GPGdal` | 33,494,432 логических байта |
| `OpenSSL` | 5,162,864 логических байта |

`codesign --verify --deep --strict` и Gatekeeper assessment (проверка Gatekeeper) завершились успешно. App Sandbox включён, `get-task-allow=false`.

Приложение и контейнер созданы 2026-07-11 около 14:38 EEST, то есть наблюдался практически fresh profile (свежий профиль). Это важно: найденные 90 MiB runtime data (данных выполнения) появились на первом запуске/onboarding, а не накопились за месяцы.

## 4. UI и ownership (владение) картографическими слоями

```mermaid
flowchart TD
    A["Mac Catalyst: UIKit scenes и controllers"] --> B["SwiftUI cards и settings"]
    A --> C["GPMapView / SCNView"]
    C --> D["SceneKit camera и gesture layer"]
    C --> E["GPUnifiedVectorMapRenderer"]
    C --> F["GPMapSceneRasterTileManager"]
    E --> G["MVT parser / styler / labels / polygons"]
    E --> H["DEM / hillshade / slope / heat map"]
    F --> I[".gptiles / URL tiles / file cache"]
    A --> J["Core Data / Parse / iCloud / StoreKit"]
    J --> K["AWS / Back4App / Customer.io / Bugsnag"]
```

### 4.1. UI composition (состав интерфейса)

- UIKit управляет главным lifecycle, scenes (сценами), navigation controllers (контроллерами навигации) и большинством экранов.
- SwiftUI используется внутри отдельных карточек/настроек: `GPCardSwiftUIViewController`, `GPMapSwiftUIViewModel`, `GPSwiftUIViews.swift`.
- AppKit связан для macOS-specific behavior (поведения macOS), печати и оконных интеграций.
- WebKit используется для web flows (веб-сценариев), включая ZOLEO registration (регистрацию) и внешние страницы.

Это не pure SwiftUI (чистый SwiftUI) и не старый чистый UIKit: архитектура гибридная.

### 4.2. Gesture/camera layer (слой жестов и камеры)

Собственный слой управляет:

- pan/pinch/rotation (перемещением, масштабом, вращением);
- single/double tap (одиночным/двойным нажатием);
- long press (долгим нажатием);
- мышью и `Command + scroll` на macOS;
- SceneKit camera/origin (камерой и началом координат);
- видимыми raster/vector tile nodes (узлами тайлов).

Подтверждения: `UIPanGestureRecognizer`, `UIPinchGestureRecognizer`, `UIRotationGestureRecognizer`, `GPOneFingerZoomGestureRecognizer`, `SCNCamera`, `setSceneKitOrigin`, `loadVisibleTilesImmediately`.

### 4.3. Renderer

Renderer разделён на:

- `GPUnifiedVectorMapRenderer` — регистрирует vector sources, собирает scene nodes (узлы сцены), управляет memory cache (кэшем памяти);
- `GPMapSceneVectorTileManager` — загружает и преобразует MVT;
- `GPMapSceneRasterTileManager` — растровые слои;
- `GPVectorTileParser`/`Styler` — geometry/style pipeline (конвейер геометрии и стиля);
- `GPLabelRenderer`, `GPForestMaskRenderer`, polygon/line renderers (отрисовщики полигонов/линий);
- DEM shader providers (поставщики шейдеров рельефа).

В пакет входят `default.metallib` и отдельные shader-файлы для hillshade, slope angle, elevation heat map, линий, полигонов, clip (обрезки) и glow (свечения).

## 5. Map styles и catalog (каталог карт)

### 5.1. Векторные стили

`GlacierTopoMapStyles.plist`:

- ID: `glacier-topo-vector`;
- 18 групп слоёв;
- 8 sources (источников);
- 8 variants (вариантов);
- sources: MapTiler Planet, Glacier Outdoors, contours, hunting, MVUM, NPS, Mapbox DEM, ESRI hillshade.

`HybridMapStyle.plist`:

- ID: `glacier-hybrid-vector`;
- 17 групп слоёв;
- 7 sources;
- 6 variants;
- дополнительно Mapbox satellite raster (спутниковый растр).

Локальный runtime log подтверждает реальную регистрацию этих стилей и source IDs (идентификаторов источников), то есть это не мёртвые bundle assets (ресурсы пакета).

### 5.2. `MapSources.plist`

Каталог содержит 207 source definitions (описаний источников):

| Категория | Количество |
|---|---:|
| Hunt layers (охотничьи слои) | 115 |
| Map layers (картографические слои) | 72 |
| Elevation | 3 |
| Land ownership (владение землёй) | 2 |
| Slope | 2 |
| Street | 2 |
| Parcel | 1 |
| Остальное/не указано | 10 |

Дополнительно:

- 44 base maps (базовые карты);
- 54 overlays (наложения);
- 9 MVT sources;
- 2 vector-style sources;
- 83 источника с явным URL;
- 26 источников требуют token key (ключ токена);
- 29 связаны с subscription level (уровнем подписки);
- 26 помечены deprecated (устаревшими).

### 5.3. Риск устаревших hunting boundaries (охотничьих границ)

48 источников имеют в названии 2015, 2016 или 2017 год. Ни один из этих 48 не помечен `deprecated=true`. Для охоты и доступа к земле устаревшие границы — safety/legal risk (риск безопасности и законности).

Наличие записей в bundle catalog (каталоге пакета) не доказывает, что все они видимы каждому пользователю. Но перед использованием подхода Pangea необходимо проверить:

1. скрываются ли старые источники runtime-флагами;
2. подменяется ли их содержимое актуальным серверным dataset (набором данных);
3. отображается ли пользователю дата актуальности;
4. блокируется ли навигационное/юридическое решение по просроченному слою.

Sandbox copy (копия в песочнице) `MapSources.plist` не обнаружена, поэтому bundle catalog выглядит основным локальным source of truth (источником истины).

## 6. Offline storage и cache behavior (хранение без сети и кэш)

### 6.1. `.gptiles`

`.gptiles` — SQLite-контейнер со схемой:

- `metadata`;
- `tiles` — координаты тайла, дата и BLOB data (бинарные данные);
- `downloaded_maps` — именованный offline package (пакет без сети), preview image (изображение), completed state (состояние завершения);
- `downloaded_region`;
- `tiles_in_downloaded_map`;
- `pending_download_tiles` — очередь незавершённых загрузок.

Индексы присутствуют по tile coordinates (координатам тайлов), UUID карт, регионам и pending queue. Проверенные базы прошли `integrity_check=ok`.

В bundle находятся seed packages (начальные пакеты) `44`, `45`, `259`, `266`. В runtime Documents созданы 8 пакетов: `8`, `45`, `109`, `115`, `121`, `258`, `259`, `266`.

При этом во всех runtime packages:

- `downloaded_maps=0`;
- `downloaded_region=0`;
- `pending_download_tiles=0`.

Следовательно, текущий профиль не содержит пользовательских offline regions. Найденные тайлы — seed/cache tiles (начальные/кэшированные тайлы), а не полноценные offline packs. Наиболее заполненный пакет содержит 162 тайла.

### 6.2. Cache layers (слои кэша)

| Зона | Наблюдение |
|---|---|
| `Documents/TilePackages` | 3.3 MiB, 8 `.gptiles` |
| `fsCachedData` | 207 файлов, около 13 MiB; 256×256 JPEG tiles и GeoJSON-like (похожие на GeoJSON) данные |
| `Cache.db` | 243 HTTP cache entries (записи HTTP-кэша), целостность `ok` |
| `CachedTiles` | 38 файлов, 15 MiB; в основном крупные preview/marketing images (превью/маркетинговые изображения), а не обычные 256×256 тайлы |
| `MapSelectionsByActivities` | 173 изображения, 38 MiB |

Название `CachedTiles` вводит в заблуждение: фактические типы файлов показывают смесь preview assets (ресурсов-превью), а не только map tiles.

### 6.3. Bundle-vs-live drift (расхождение пакета и runtime)

Расхождение подтверждено:

- bundle `259.gptiles`: 6 tiles; runtime `259.gptiles`: 31;
- bundle `266.gptiles`: 10; runtime `266.gptiles`: 6;
- bundle `45.gptiles`: 31; runtime `45.gptiles`: 0;
- runtime дополнительно создаёт источники `8`, `109`, `115`, `121`, `258`.

Это нормальная динамическая инициализация, но для воспроизводимости bugs (ошибок) необходимо фиксировать не только app version, но и набор `.gptiles`, counts (счётчики), WAL files (журналы WAL) и cache timestamps (время кэша).

PMTiles не обнаружен. MBTiles поддерживается как импортируемый формат, но внутренний управляемый store — `.gptiles`.

## 7. Data model (модель данных)

### 7.1. Core Data

Основной store:

`/Users/admin/Library/Containers/app.glacierpeak.topomaps-mac/Data/Library/Application Support/com.glacierpeakstudios.topomaps/ManagedData.sqlite`

- Current model (текущая модель): `RoutesModel 44`.
- В bundle присутствует длинная цепочка моделей и custom migration mapping (пользовательское сопоставление миграции) `Model6to7.cdm`.
- Store открыт с WAL/SHM.
- `integrity_check=ok`.

Основные entities (сущности): routes, route coordinates, waypoints, regions, downloaded regions, image assets, notes, overlay configurations, persistent trail collections/segments, tags, teams, team members, tracking days, subscriptions, store data.

В схеме много явных индексов по UUID, sync state (состоянию синхронизации), user deletion (удалению), времени, координатам, route types (типам маршрутов), geofences (геозонам) и relationships. Это сильнее, чем схема GPS Tracks, с точки зрения подготовленности к большим выборкам.

### 7.2. Текущие counts (счётчики)

- routes: 0;
- route coordinates: 0;
- waypoints: 0;
- regions/downloaded regions: 0;
- notes/tags/teams/tracking days: 0;
- image assets: 23;
- subscription rows: 1.

Значения подписки и пользовательские данные намеренно не извлекались. 23 image assets появились на fresh profile и, вероятно, относятся к initial content (начальному контенту), но это не доказано чтением payload (содержимого).

### 7.3. Подтверждённый Core Data defect (дефект)

Runtime warning (предупреждение выполнения):

`GPImageAsset.setTimestamp:` использует 64-bit scalar (64-битное число), тогда как Core Data property (свойство) — 32-bit scalar. Framework предупреждает об implicit coercion (неявном приведении) к 32 битам.

Риск:

- усечение больших значений времени;
- несовместимость между runtime class и model schema;
- трудно воспроизводимые sync/migration defects (ошибки синхронизации/миграции).

Исправление требует выровнять тип в model и class, создать migration test (тест миграции) и проверить старые stores.

### 7.4. `trails.sqlite`

Отдельная база содержит:

- OSM-like nodes, ways, relations и tags;
- coordinates/elevation;
- spatial lookup tables (таблицы пространственного поиска);
- downloaded files и fetched cells (загруженные файлы и области);
- индексы по широте/долготе, уровню и типу.

Текущая база пуста и цела. Она предназначена для локальной trail network (сети троп), но качество и скорость offline routing на больших регионах не проверены.

## 8. Routing и elevation (маршрутизация и высоты)

Подтверждены:

- `GPTrailNetwork`;
- `GPOSMRouteProvider`;
- `GPComboMapRouteProvider`;
- `GPManagedDataMapRouteProvider`;
- `GPBundleRouteProvider`;
- snap-to-trails (привязка к тропам);
- hiking/ski route providers (поставщики пеших/лыжных маршрутов);
- Mapbox walking directions endpoint;
- `https://trails.topomaps.co/trails?download=db` для trail database;
- Mapbox/DEM elevation lookup (получение высот).

Вероятная схема:

1. Онлайн-маршрут может строиться через Mapbox Directions.
2. Trail network загружается в `trails.sqlite`.
3. Собственные providers объединяют локальные trails, saved routes (сохранённые маршруты) и overlays.
4. Elevation дополняется из DEM/API.

Не подтверждены конкретный shortest-path algorithm (алгоритм кратчайшего пути), веса, ограничения доступа, handling closures (обработка закрытий) и полноценная работа без сети.

## 9. Network/backend surface (сеть и серверная поверхность)

### 9.1. Реально наблюдаемые hosts (узлы)

`Cache.db` подтверждает использование в текущем fresh session (свежем сеансе):

- `api.mapbox.com`;
- `api.maptiler.com`;
- `a.tile.thunderforest.com`;
- `server.arcgisonline.com`;
- `tiles.topomaps.co`;
- `topomaps.co`;
- AWS S3/API Gateway;
- `otlp.bugsnag.com`;
- `http://ip-api.com`.

В cache находится 243 responses (ответа).

### 9.2. Runtime network volume (объём сети выполнения)

За исследованный период системный журнал содержит:

| Status (статус) | Количество |
|---|---:|
| 200 | 380 |
| 201 | 53 |
| 202 | 1 |
| 204 | 91 |
| 404 | 1 |
| Cancelled `-999` | 1 |

Итого — 525 ответов 2xx, один 404 и один отменённый запрос. Hostnames в unified log скрыты системой, поэтому каждый status нельзя приписать конкретному поставщику.

При финальном снимке у основного PID и подтверждённого WebKit network helper (сетевого помощника) активных TCP/UDP sockets (сокетов) не было. Listeners (слушающие порты), localhost services (локальные сервисы) и loopback dependencies (локальные зависимости) не обнаружены.

### 9.3. Backend и account stack (стек аккаунтов)

- Parse iOS metadata version `1.17.1`.
- Bolts `1.9.1`.
- Back4App endpoints и Parse object fields (поля объектов).
- AWS SDK for Swift, S3, Lambda/API Gateway.
- Apple Sign In.
- Associated domains (связанные домены) и universal links (универсальные ссылки).
- iCloud Documents и KVS; runtime KVS sync подтверждён.
- Customer.io customer/track endpoints.

CloudKit database entitlement (разрешение базы CloudKit) отсутствует; присутствует CloudDocuments. Главный cloud sync (облачная синхронизация) пользовательских entities по полям модели выглядит Parse-based (основанным на Parse), а iCloud используется параллельно для documents/KVS.

## 10. Telemetry и privacy (телеметрия и приватность)

### 10.1. Bugsnag

Подтверждены:

- Bugsnag crash/error SDK;
- Bugsnag Performance;
- OTLP traces endpoint (узел трассировок);
- network/view/app-start instrumentation (наблюдение сети, экранов и запуска);
- 100 persisted breadcrumbs (сохранённых следов событий): 54 manual, 46 state;
- 0 queued events и 0 queued sessions на момент снимка;
- `KSCrashReports` содержит только 39-byte crash state file (39-байтовый файл состояния), а не фактический crash report.

Bundled privacy manifests (встроенные декларации приватности) Bugsnag указывают сбор:

- User ID;
- Device ID;
- Product Interaction;
- Performance Data;
- Crash Data;
- Other Diagnostic/Other Data Types.

Это декларация возможностей SDK, а не доказательство отправки каждого типа в текущем сеансе.

Runtime warning: Bugsnag Performance не смог загрузить `Info.plist` для early configuration (ранней конфигурации) и использовал defaults. Это может менять sampling (выборку), enabled stages (включённые среды) и startup instrumentation.

### 10.2. Customer.io и app event log (журнал событий приложения)

В бинарнике подтверждены:

- `api.customer.io`;
- `track.customer.io`;
- `autoIdentify`;
- миграция пользователя в Customer.io;
- `Event Attribution`.

Локальный plaintext log (незашифрованный текстовый журнал) содержит 23 `Event Attribution` records. Они включают категории:

- состояние аккаунта;
- уровень/тип подписки и trial state (состояние пробного периода);
- onboarding variant (вариант знакомства);
- выбранные активности и продуктовые цели;
- использованные карты/features (функции);
- язык, регион, platform/device model (платформу/модель устройства).

Конкретные значения намеренно не включены в этот отчёт. Даже внутри Sandbox это data minimization issue (проблема минимизации данных): подробная analytics payload (аналитическая нагрузка) дублируется в долговременный читаемый файл.

Рекомендации:

1. не писать полный analytics payload в production log;
2. удалять account/subscription/location-derived fields (поля аккаунта/подписки/географии);
3. ограничить retention (срок хранения), rotation (ротацию) и diagnostics export (экспорт диагностики);
4. проверить, не попадает ли тот же payload в Bugsnag breadcrumbs.

### 10.3. App privacy manifest

Собственный manifest декларирует accessed APIs (доступ к API): disk space, file timestamps, user defaults и active keyboards. Собственные collected data types (типы собираемых данных) в нём не указаны; third-party manifests (манифесты сторонних библиотек) отдельно декларируют сбор Bugsnag/AWS.

## 11. Security review (проверка безопасности)

### 11.1. OpenSSL

В процесс загружен `OpenSSL 1.1.1w 11 Sep 2023`. OpenSSL Project завершил публичную поддержку ветки 1.1.1 2023-09-11; после этой даты публичные security fixes не выпускаются: [официальное уведомление OpenSSL](https://openssl-library.org/post/2023-06-15-1.1.1-eol-reminder/).

Это P1 dependency risk (риск зависимости). Следует:

- определить реальные call sites (места вызовов) OpenSSL;
- перейти на поддерживаемую ветку либо системные Security/CryptoKit APIs;
- добавить SBOM (ведомость компонентов) и dependency security gate (проверку безопасности зависимостей).

### 11.2. ATS exceptions

`Info.plist` содержит scoped exceptions (точечные исключения) для OpenWeather, Parse legacy domains, Glacier Peak, `ip-api.com`, NOAA, NRCan, S3 и других источников. Это лучше глобального `NSAllowsArbitraryLoads`, но список широк и содержит legacy endpoints.

Фактический HTTP request (запрос) к `ip-api.com` подтверждён `Cache.db`. Риск — подмена ответа и отсутствие transport privacy (приватности транспорта). Все first-party/account/telemetry endpoints должны быть HTTPS-only (только HTTPS); HTTP map sources требуют отдельного явного пользовательского предупреждения.

### 11.3. Permissions (разрешения)

Sandbox разрешает:

- network client;
- background location;
- Photos library;
- user-selected files read/write;
- printing;
- app group;
- iCloud Documents/KVS;
- production push notifications;
- Apple Sign In.

Network server entitlement отсутствует. Local listener не наблюдался.

## 12. Форматы и интеграции

Подтверждены import/export (импорт/экспорт):

- GPX, KML, KMZ;
- proprietary GPMB (собственный GPMB);
- MBTiles;
- GeoPDF и TIFF/GeoTIFF;
- Shapefile + DBF;
- CSV;
- export GeoPDF и Shapefile.

GDAL также содержит GeoPackage driver (драйвер GeoPackage), но `.gpkg` не зарегистрирован как пользовательский document type (тип документа); доступность в UI не подтверждена.

Интеграции:

- CarPlay template scene;
- Apple Watch/WatchConnectivity;
- Photos и photo locations (местоположения фотографий);
- ZOLEO device registration/location sharing (регистрация устройства/обмен местоположением);
- teams и team members;
- geofences;
- weather/radar layers (погодные/радарные слои);
- Flickr content paths (пути контента).

## 13. Runtime diagnostics (диагностика выполнения)

| Наблюдение | Приоритет | Вывод |
|---|---|---|
| Signature/Gatekeeper valid (подпись валидна) | Положительно | Пакет не повреждён |
| Все проверенные SQLite/gptiles integrity `ok` | Положительно | Хранилища структурно целы |
| Нет фактического Bugsnag crash event | Положительно | Crash state file не является отчётом об аварии |
| Core Data 64/32-bit timestamp mismatch | P1 | Возможное усечение/повреждение timestamp |
| OpenSSL 1.1.1w EOL | P1 | Нет публичных security fixes |
| Plaintext analytics payload в app log | P1 | Избыточное локальное хранение чувствительных атрибутов |
| 48 dated hunting sources не deprecated | P1 | Риск неверных юридических/безопасностных решений |
| Реальный HTTP к `ip-api.com` | P1/P2 | Нет шифрования/целостности транспорта |
| Bugsnag Performance early config fallback | P2 | Sampling/instrumentation могут отличаться от ожидаемых |
| Group preferences `kCFPreferencesAnyUser` warning | P2 | Неправильный API-паттерн для app group |
| UIKit battery status error на Catalyst | P3 | iOS assumption (предположение) плохо переносится на Mac |
| `SCNView` focus cache limitation | P3 | Возможны ограничения keyboard/focus navigation (клавиатуры/фокуса) |
| 1 HTTP 404, 1 cancelled request | Низкая | Не выявлено каскадного отказа |

## 14. Приоритеты ремонта

### P1 — безопасность, данные, корректность

1. Обновить/удалить OpenSSL 1.1.1w.
2. Исправить `GPImageAsset.timestamp` и провести миграционные тесты всех затронутых stores.
3. Удалить analytics payload из production logs и проверить Bugsnag/Customer.io redaction (удаление чувствительных данных).
4. Провести freshness gate (проверку актуальности) всех hunting/land ownership layers; dated layers скрыть до верификации.
5. Удалить HTTP first-party dependencies; `ip-api.com` заменить HTTPS/локальной логикой.

### P2 — архитектурная надёжность

1. Создать migration matrix (матрицу миграций) для `RoutesModel` 1→44 с реальными старыми stores.
2. Обновить GDAL 3.2.1, Parse 1.17.1 и Bolts 1.9.1 после compatibility audit (проверки совместимости).
3. Исправить Bugsnag Performance early configuration.
4. Ограничить first-run downloads (загрузки первого запуска), добавить budgets (лимиты), deduplication (устранение дублей) и observability (наблюдаемость) по типам данных.
5. Разделить marketing/preview images и tile cache по понятным storage namespaces (пространствам имён хранения).
6. Проверить cleanup/eviction (очистку/вытеснение) `.gptiles`, fs cache, WebKit data и preview assets.

### P3 — Catalyst polish (доводка Catalyst)

1. Убрать iOS battery queries на macOS.
2. Исправить group preferences access pattern (паттерн доступа к общим настройкам).
3. Проверить keyboard/focus behavior в `SCNView`.
4. Отдельно тестировать mouse/trackpad/Command-scroll и multi-window lifecycle (жизненный цикл нескольких окон).

## 15. Что полезно для Pangea GPS

### Заимствовать как архитектурную идею

- Unified raster/vector renderer с единым style composition (составлением стиля).
- GPU hillshade/slope/elevation pipeline.
- Отдельные tile package, route graph и user model stores.
- Pending download queue и явные downloaded region tables.
- MVT parser/styler и source-based style definition.
- Сильная индексация Core Data.
- GeoPDF/TIFF/SHP/CSV/MBTiles import pipeline.

### Не копировать без переработки

- SceneKit как долгосрочный основной map renderer без проверки lifecycle/roadmap (жизненного цикла/плана развития).
- 44 поколения одной Core Data model.
- Parse/Bolts + AWS + iCloud как параллельные sync domains без одного source of truth.
- OpenSSL 1.1.1w.
- Plaintext analytics logging.
- Каталог safety-sensitive layers (чувствительных для безопасности слоёв) без freshness metadata (метаданных актуальности).
- Большой first-run network/storage burst (всплеск сети/хранилища первого запуска).

### Более современная альтернатива для Pangea

- MapLibre Native или собственный Metal renderer только при наличии команды renderer engineering (инженерии отрисовщика).
- PMTiles/MBTiles/GeoPackage с versioned manifests (версионированными манифестами).
- Отдельный immutable map catalog (неизменяемый каталог) с revision/date/license/region metadata.
- SQLite/GRDB для route graph и time-series (временных рядов), отдельное blob storage (хранилище бинарных данных).
- Один sync source of truth, outbox/inbox и conflict policy (политика конфликтов).
- Privacy-by-design telemetry (телеметрия с приватностью по умолчанию).

## 16. Подтверждено / вероятно / не подтверждено

### Подтверждено

- Mac Catalyst, UIKit + SwiftUI + AppKit.
- Собственный SceneKit/Metal map renderer.
- MVT vector tiles, raster tiles, DEM/hillshade/slope/3D.
- 207 bundled map sources и два активных vector styles.
- `.gptiles` SQLite tile store и `trails.sqlite` OSM graph schema.
- Core Data model `RoutesModel 44`.
- Parse 1.17.1, Bolts 1.9.1, GDAL 3.2.1, OpenSSL 1.1.1w.
- Bugsnag/Bugsnag Performance, Customer.io, AWS, Back4App, iCloud KVS/Documents.
- 90 MiB runtime container на fresh profile.
- Отсутствие пользовательских routes/offline regions в текущем профиле.
- Детальная analytics attribution в plaintext log.
- Core Data timestamp mismatch.
- HTTP cache entry для `ip-api.com`.
- Нет localhost listener/service.

### Вероятно

- Parse/Back4App является главным sync backend пользовательских entities.
- iCloud используется для documents/KVS, а не как основная CloudKit database.
- `.gptiles` packages одновременно служат seed store, cache и offline package container.
- `trails.sqlite` заполняется региональными OSM graph downloads для offline trail routing.
- Customer.io получает часть атрибутов, которые записываются как `Event Attribution`; конкретная отправка каждого поля не была перехвачена.

### Не подтверждено

- Конкретный shortest-path algorithm и routing weights (веса маршрутизации).
- Реальное поведение на миллионах объектов и больших offline-регионах.
- Полная политика cache eviction и cleanup.
- Conflict resolution между Parse, app group и iCloud.
- Видимость 48 старых hunting sources конечному пользователю.
- Передача координат или пользовательских маршрутов в Bugsnag/Customer.io.
- Server-side encryption/access control (серверное шифрование/контроль доступа) AWS/Back4App.
- Полноценная поддержка GeoPackage через UI.

## 17. Ограничения исследования

Это bundle/runtime audit (аудит пакета и выполнения), а не source-code audit (аудит исходного кода). Без исходников нельзя доказательно проверить thread safety (потокобезопасность), memory ownership (владение памятью), алгоритмы renderer/routing, cryptographic use (использование криптографии), server authorization (серверную авторизацию) и test coverage (покрытие тестами).

Профиль создан в день исследования и отражает first-run/onboarding state. Он не репрезентативен для пользователя с годами маршрутов и гигабайтами offline-карт.

Пользовательские координаты, названия, email, identifiers, subscription values и analytics values не включались в отчёт. Проверялись только schema, counts, categories и redacted metadata (обезличенные метаданные).

## 18. Локальные источники доказательств

- `/Applications/Topo Maps+.app/Contents/Info.plist`
- `/Applications/Topo Maps+.app/Contents/MacOS/Topo Maps+`
- `/Applications/Topo Maps+.app/Contents/Frameworks/GPGdal.framework`
- `/Applications/Topo Maps+.app/Contents/Frameworks/OpenSSL.framework`
- `/Applications/Topo Maps+.app/Contents/Resources/MapSources.plist`
- `/Applications/Topo Maps+.app/Contents/Resources/GlacierTopoMapStyles.plist`
- `/Applications/Topo Maps+.app/Contents/Resources/HybridMapStyle.plist`
- `/Applications/Topo Maps+.app/Contents/Resources/ManagedData.momd`
- `/Users/admin/Library/Containers/app.glacierpeak.topomaps-mac`
- `/Users/admin/Library/Group Containers/group.pk.glacier.topomaps`
- Unified log и open files (открытые файлы) процесса PID 28186

## 19. Safety note (примечание о безопасности)

- Исследование выполнено только на чтение.
- Topo Maps+ уже было запущено пользователем; исследователь его не запускал и не закрывал.
- Не изменялись app bundle, code signature, entitlements, preferences, контейнеры, SQLite, `.gptiles`, кэши или системные настройки.
- Не использовались `sudo`, debugger, Frida, packet capture, TLS proxy или UI automation.
- Не выполнялись remote product probes (свежие запросы к серверам приложения) или localhost probes.
- Все SQLite-базы открывались только через `sqlite3 -readonly`.
- Фактические пользовательские payloads намеренно не публиковались.
