---
type: Research Evidence
title: "Goat Maps Stack Matrix"
description: "Detailed technical stack matrix and research findings for Goat Maps."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/competitor-analysis/technical-stacks/goat-maps-stack-matrix"
source_path: "reference-library/external-reference/competitor-analysis/technical-stacks/goat-maps-stack-matrix.md"
owner: "human_user"
maintainer: "project_team"
audience: "mixed"
created: "2026-03-18"
timestamp: "2026-03-18T00:00:00Z"
last_reviewed: "2026-07-10"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["goat-maps-technical-research"]
evidence_tier: 2
related_concepts: ["/reference-library/external-reference/competitor-analysis/technical-stacks/goat-maps-deep-research-report.md"]
tags: ["stack-matrix", "research", "goat-maps", "competitors", "research-evidence", "reference-library", "competitive-architecture"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: passed
---

# Goat Maps Stack Matrix

Дата составления: 2026-03-18

Последнее дополнение: 2026-03-19

Основа этого документа: локальная инспекция установленного приложения `Goat Maps` на машине пользователя, включая bundle, Mach-O, `Info.plist`, `package-list.json`, строки бинаря, sandbox-контейнер, логи, SQLite-базы и map/style assets.

## 1. Подтвержденный стек и архитектура

| Слой / зона | Что обнаружено | Подтверждение | Уверенность | Почему это важно при разработке |
|---|---|---|---|---|
| Дистрибуция и runtime | Это iOS/iPadOS-приложение, запускаемое на Mac через wrapper, а не нативный AppKit/macOS app | `Executable=/Applications/Goat Maps.app/Wrapper/GoatMaps.app/GoatMaps`, `CFBundleSupportedPlatforms = iPhoneOS`, arm64-only | Высокая | Думать нужно как об iOS-приложении на Mac: UIKit lifecycle, iOS sandbox, iOS frameworks, iOS debugging patterns |
| Язык и основной UI | `Swift` + `SwiftUI` | Линки на `SwiftUI.framework`, символы `SwiftUI`, `UIViewRepresentable`, `PhoenixApp.swift` | Высокая | Новый экран/настройки/панели почти наверняка пишутся в SwiftUI |
| UI мост к карте | `UIKit` как host для картографического view | Линки на `UIKit.framework`, символы `UIViewRepresentable`, `MLNMapViewWrapper` | Высокая | Карта живет не как native `SwiftUI.View`, а как UIKit-view внутри SwiftUI |
| Картографический движок | `MapLibre` (`maplibre-gl-native-distribution 6.7.0`) | `MapLibre.framework`, `otool -L`, `package-list.json` | Высокая | Именно он отвечает за pan/zoom/rotation/camera/gestures/rendering |
| Обвязка карты | Кастомный слой поверх MapLibre: `MLNMapViewWrapper`, `MapScreen`, `MapLayerConfiguration`, `LocationInfoSheet`, `CurrentTrackAnnotation` | Символы и embedded source paths в бинаре | Высокая | Если менять взаимодействие с картой, искать надо не в чистом SwiftUI, а в этой обвязке |
| Источники данных для map overlays | `RouteDataSource`, `TrackDataSource`, `WaypointDataSource` | Символы, логи загрузки quad tree | Высокая | Объекты карты подаются как отдельные data sources; это точка расширения для интерактивных слоев |
| Локальный tile server | `FlyingFox 0.16.0` + собственный `TileServer.swift`, сервер на `::1:8123` / `localhost:8123` | `package-list.json`, символы `FlyingFox`, `lsof`, лог `Starting tile server on port 8123` | Высокая | Часть map assets и terrain-derived layers обслуживаются локально; map bugs могут быть не только сетевыми, но и локально-прокси-слоем |
| Поверхность локального tile server | Обслуживает `GET /static/...`, `GET /contours-feet/...`, `GET /slope/[zones-json]/...`; `HEAD` не поддерживает | `log.txt`, ручные GET/HEAD-проверки, сокеты процесса | Высокая | Для диагностики и automation нельзя полагаться на `HEAD`; terrain/glyph/sprite ресурсы отдаются через несколько разных local endpoint-ов |
| Terrain-derived layers | Contours и slope shading генерируются локально через `TiledTerrainService` | Логи `getContourTile(...)`, `getSlopeShadingTile(...)`, localhost URL templates в `.mapbox/cache.db` | Высокая | Часть terrain UX вычисляется on-device; баги могут зависеть от локального DEM/cache, а не только от удаленных тайлов |
| Система map styles | Style-spec v8 JSON в духе Mapbox/MapLibre | `topo.json`, `hybrid.json`, `satellite.json`, `public-land.json`, `tmp/*.json` | Высокая | Изменения в карте часто означают работу со style JSON, а не только с кодом |
| Конфигурационный drift карты | Live `MapSources.json` и скачанные `MapStyles/*.json` могут заметно расходиться с bundle; live `topo` уже имеет `176` layers против `153` в bundled style | diff bundle/live `MapSources.json`, diff bundled/live `topo.json`, каталог `Application Support/MapStyles` | Высокая | Для воспроизводимости картографических багов мало версии бинаря; нужно фиксировать и скачанные style/config assets |
| Кастомная схема тайлов | `phoenix://...` для basemap/overlay URL templates | `topo.json`, `public-land.json`, `tmp/*.json`, символ `MapUrlRewriter.swift` | Высокая | Есть собственный URL rewrite/resolution layer поверх движка карты |
| Офлайн-пакеты и упаковка тайлов | `PMTiles` + собственный `PMTilesFile`/`PMTileDownloadManager` | Строки бинаря `Only v3 PMTiles files are supported`, `PMTileDownloadManager.swift`, `overlays.phoenixmaps.app/*.pmtiles` | Высокая | Офлайн-карты и overlays реализованы не только через стандартный offline cache движка, но и через PMTiles |
| Basemap offline cache | MapLibre/Mapbox-style tile DB `.mapbox/cache.db`; resource/tile cache активен, но `regions` / offline pack tables в inspected profile пусты | `Application Support/com.goatmaps.app/.mapbox/cache.db` | Высокая | Название legacy-style, но реально используется MapLibre; при debugging offline behavior надо смотреть и сюда тоже, но не путать active cache с offline regions |
| Основное пользовательское хранилище | SQLite с Core Data-подобной схемой (`ZPROJECT`, `ZROUTE`, `ZTRACK`, `ZWAYPOINT` и т.д.) | `database.sqlite`, `Z_METADATA`, `Z_PRIMARYKEY`, `Z_...` tables | Высокая | Данные пользователя не "легкие JSON", а полноценная model database |
| Фреймворки persistence | `CoreData.framework` подключен; `SwiftData.framework` тоже линкуется, но основная база выглядит как Core Data store | `otool -L`, схема SQLite | Средняя | Вероятен смешанный стек: современный API слой + классический Core Data backing store |
| Доменная модель | Projects, folders, routes, route points, route segments, tracks, waypoints, map downloads, overlay downloads, deleted items | Таблицы `ZPROJECT`, `ZFOLDER`, `ZROUTE`, `ZROUTESEGMENT`, `ZTRACK`, `ZWAYPOINT`, `ZMAPDOWNLOAD`, `ZMAPOVERLAYDOWNLOAD` | Высокая | Архитектура приложения project-centric; почти все пользовательские объекты живут внутри project |
| Состояние route planner в persistence | `ZROUTESEGMENT` хранит `ZSNAPMODE`, `ZTRAVELMODE`, `ZCREATEMODE`, `ZGEOMETRYDATA`; planner semantics сериализуются локально | Схема `database.sqlite` | Высокая | Planner behavior не purely UI-state; режимы snap/travel и geometry переживают runtime и должны учитываться при миграциях |
| Location и background behavior | `CoreLocation`, `UIBackgroundModes = fetch, location`, track recording | `Info.plist`, `LocationManager`, `TrackRecorder`, usage descriptions | Высокая | Запись треков и map UX завязаны на background location и точность геоданных |
| Поиск / geocoding | `GeocodeEarthSearchCompleter`, `GeonamesSearchCompleter`; прямой runtime endpoint подтвержден только для `api.geonames.org/searchJSON` | Символы бинаря, ATS exception для `api.geonames.org`, строки URL | Средняя | Поиск многопровайдерный, но уровень подтверждения по провайдерам разный; direct endpoint пока виден не для всех |
| Routing | `TBMapzenRouting` + `https://api.stadiamaps.com/route/v1` | Строки бинаря | Высокая для Stadia route API, средняя для конкретного internal adapter flow | Snap-to-trail и route planning, похоже, завязаны на совместимый с Mapzen/Valhalla routing backend |
| Подписки и платежи | `StoreKit` + собственные subscription endpoints `subscriptions/v1/...` | `StoreKit.framework`, строки `subscriptions/v1/apple/`, `subscriptions/v1/status/` | Высокая | Подписка не purely App Store-side; есть собственная серверная валидация/синхронизация статуса |
| Аутентификация и sync | Собственный web API на `www.goatmaps.com/api/...`, auth/login/signup/password reset, подписки и периодический sync loop | `AuthService.swift`, `SyncService.swift`, строки `/api/check/`, `auth/app/v1/auth/login`, `auth/app/v1/auth/signup`, `auth/app/v1/auth/password/request`, `subscriptions/v1/...`, minute-scale sync logs | Высокая | Есть stateful backend sync model; локальные данные и серверная синхронизация тесно связаны, а auth surface шире простого login |
| Шаринг и совместная работа | Shared projects, project access, offline availability для shared data | Строки `ProjectAccessService`, `shared projects are synced to your device and are available offline` | Высокая | Это не просто single-user GPS app; модель данных и sync рассчитаны на collaborative access |
| Аналитика | `Amplitude-Swift 1.9.2`; в логах видны product-события route planner: `tool=routeMaker`, `snapMode=pedestrianRouting`, `addMode=tap`, `Purchase Flow Started` | `package-list.json`, строки `api2.amplitude.com`, `Analytics.swift` events в `log.txt` | Высокая | События onboarding и route-planner monetization уже встроены; перед новыми ивентами надо учитывать существующую event taxonomy |
| Crash/perf monitoring | `Sentry Cocoa 8.36.0` | `Sentry.framework`, `package-list.json`, `io.sentry` cache, Sentry DSN string | Высокая | Есть error/performance tracing; баги и hangs уже собраны в отдельный pipeline |
| Логирование | `XCGLogger 7.1.5` + file log | `package-list.json`, `log.txt` | Высокая | Для runtime debugging есть очень полезный локальный лог в sandbox |
| GPX / импорт | `CoreGPX 0.9.2`, `UTImportedTypeDeclarations` для GPX, `FileImporter`, ZIP import | `package-list.json`, `Info.plist`, строки `importGPX`, `importZip` | Высокая | Импорт/экспорт треков и маршрутов - first-class сценарий |
| ZIP / архивы | `ZIPFoundation 0.9.17` | `package-list.json`, embedded bundle | Высокая | Вероятно используется для импорта/экспорта и/или map asset packaging |
| Пространственные и векторные утилиты | `BMQuadtree`, `mvt-tools`, `gis-tools`, `SwiftSimplify` | `package-list.json`, символы quad tree loading, vector tile strings | Высокая | Внутри клиента реально есть spatial indexing, vector tile processing и line simplification |
| UI вспомогательные пакеты | `BottomSheet`, `MultiSlider`, `HUDKit`, `SwiftTabler`, `SwiftSideways`, `SweeterSwift` | `package-list.json`, символы `BottomSheet`, `SwiftUISlider` | Средняя | Полезно знать, если придется расширять существующий UI и не изобретать новые компоненты |
| Слой interaction/tooling поверх карты | `DefaultMapTool`, `MeasureTool`, `WaypointTool`, `DownloadMapTool`, `SelectPointMapTool`, `Route/Track/WaypointDetailsMapInteractionHandler`, `StrokeGestureRecognizer`, `DraggableAnnotationView` | Строки бинаря и embedded source paths | Высокая | Реальная product-логика жестов, рисования, селекта и редактирования сидит не только в MapLibre delegates, но и в отдельном tool-слое |

## 2. Каталог внешних пакетов

| Пакет | Версия | Что, вероятнее всего, делает | Dev note |
|---|---|---|---|
| Amplitude-Swift | 1.9.2 | Product analytics | Уже настроен; перед добавлением новых событий стоит проверить существующую event taxonomy |
| analytics-connector-ios | 1.0.3 | Вспомогательный слой для Amplitude | Служебная зависимость экосистемы Amplitude |
| BMQuadtree | n/a | Пространственный индекс для map data sources | Важен для route/track/waypoint overlay performance |
| BottomSheet | 3.1.1 | Нижние панели / sheet UI | Вероятный стандартный способ показывать tool panels поверх карты |
| CoreGPX | 0.9.2 | GPX import/export | Полезно учитывать при изменении моделей route/track |
| DeviceGuru | 10.0.8 | Определение модели устройства | Используется в диагностике и, возможно, в feature gating |
| FlyingFox | 0.16.0 | Встроенный HTTP server | Критичен для локального tile server |
| gis-tools | 1.8.4 | GIS utilities | Может использоваться в route/elevation/stat calculations |
| GzipSwift | 5.2.0 | Сжатие/распаковка данных | Полезен для tiles/assets/network payloads |
| HUDKit | 0.1.6 | HUD/loading UI | Вероятно для transient progress UI |
| keychain-swift | 22.0.0 | Токены/секреты в keychain | Важен для auth/session flows |
| maplibre-gl-native-distribution | 6.7.0 | Карта и renderer | Главный map engine приложения |
| MultiSlider | 2.1.9 | Кастомные slider controls | Может быть задействован в map settings/filter UI |
| mvt-tools | 1.8.5 | Работа с MVT/vector tiles | Полезен для tile processing и overlays |
| ObservableUserDefault | 1.3.1 | Observable обертки над user defaults | Вероятно часть settings architecture |
| sentry-cocoa | 8.36.0 | Crash/performance monitoring | Уже встроен в shipped build |
| SweeterSwift | 1.2.5 | Общие Swift utilities | Утилитарная зависимость |
| swift-argument-parser | 1.5.0 | CLI/helpers | Может быть build-time или tooling dependency; не обязательно hot runtime path |
| swift-log | 1.6.1 | Logging abstraction | Вспомогательный logging layer |
| swift-package-list | 4.3.0 | Генерация списка пакетов/лицензий | Объясняет наличие `package-list.json` внутри app bundle |
| swift-protobuf | 1.28.1 | Protobuf serialization | Может участвовать в vector tile / network data flows |
| swift-syntax | 510.0.3 | Tooling / macros / build support | Скорее инфраструктурная зависимость, не UI/runtime feature |
| SwiftSideways | 0.5.4 | Layout/orientation helpers | Полезно проверить перед написанием своих orientation helpers |
| SwiftSimplify | 1.1.1 | Упрощение треков/полилиний | Хорошо совпадает с заявленным поведением по track simplification |
| SwiftTabler | 0.9.7 | Табличный UI/layout | Возможно используется в details/stat views |
| XCGLogger | 7.1.5 | File/console logging | Основной читаемый runtime log |
| ZIPFoundation | 0.9.17 | ZIP reading/writing | Импорт/экспорт и asset packaging |
| TBMapzenRouting | `your-version` | Routing adapter | Подозрительно оформленная metadata; похоже на форк/локальный пакет с неочищенными package fields |

## 3. Наблюдения по поведению и интересные особенности

| Наблюдение | Где это видно | Почему это важно |
|---|---|---|
| При запуске приложение стартует локальный tile server на `::1:8123`; `HEAD` он не обрабатывает, а `GET` на те же path работает | `log.txt`, `lsof`, ручные HEAD/GET проверки | Наивная health-check логика даст ложный negative; локальные инструменты диагностики надо писать под реальные методы и endpoint-ы |
| Карта использует временно переписанные style JSON в `Data/tmp/*.json` | `MLNMapViewWrapper` log, файлы в `Data/tmp` | Для debugging визуальных багов смотреть надо не только bundle style, но и итоговый runtime style |
| Bundle `mapsources.json` и live `MapSources.json` различаются | bundle file и sandbox copy | Карточка карты и endpoints могут меняться без апдейта приложения |
| Live style assets богаче bundled: у `topo` уже `176` layers вместо `153`, а в live attribution появились адресные данные `Overture` | diff bundled/live `topo.json`, diff bundled/live `MapSources.json` | Даже "тот же" basemap между двумя запусками может реально быть другим по слоям и source metadata |
| В runtime style URLs встречаются `phoenix://basemap/...` и `phoenix://overlay/...` | bundle styles и temp styles | Есть собственный resolver, значит "открыть стиль и увидеть URL" недостаточно без понимания rewrite pipeline |
| Contours идут через локальный `http://localhost:8123/contours-feet/...` | `tmp/*.json`, `Cache.db`, `log.txt` | Contours - отдельный слой доставки, не просто часть basemap style |
| Slope shading тоже идет через localhost как `PNG`-source, причем цветовые зоны сериализуются JSON-ом прямо в path URL | `.mapbox/cache.db`, `log.txt` | Это редкая и хрупкая схема: визуальная конфигурация слоя частично живет в самом URL, а не только в persisted settings/style |
| Slope shading parser чувствителен к формату path JSON; некорректный spec возвращает `400` | ручной запрос к `localhost:8123/slope/...`, `SlopeShadingZone.swift` error в логе | Terrain bugs здесь могут быть не только графическими, но и serialization/parsing bugs |
| Topo basemap состоит минимум из `map`, `landcover`, `terrain`, `hillshade` | `mapsources.json`, `topo.json` | Любое изменение topo UX требует понимания нескольких stacked sources |
| High-zoom satellite использует `api.maptiler.com` | `satellite.json`, cache DB | Есть внешний third-party dependency на спутниковый high-zoom provider |
| Government topo использует ArcGIS/USGS tiles | `government-topo.json` | Есть отдельный raster source вне основного Phoenix stack |
| Overlay-слои частично поставляются как `.pmtiles`, частично как remote tile endpoints | `MapSources.json` | Одинаковый UI "overlay" под капотом может работать по-разному |
| Часть style JSON вообще приходит только как live download: `mvum`, `parcels`, `sentinel-cloudless`, `sentinel-latest`, `topo-dark` | `Application Support/MapStyles` | Факт наличия feature/overlay нельзя определять только по bundle-содержимому приложения |
| Внутренний sandbox содержит сразу несколько кэшей: `Cache.db`, `.mapbox/cache.db`, `elevation-tiles`, `route-stats-*`, `StaticMapAssets`, `TileCatalogs` | структура контейнера | При очистке/миграциях/offline bugs нужно учитывать не один cache layer |
| `.mapbox/cache.db` активно используется как resource/tile cache, но `regions` и offline pack tables в inspected profile пусты | `.mapbox/cache.db` | Можно ошибочно решить, что offline storage "не используется", если смотреть только на стандартные offline region tables |
| `TileCatalogs` - это versioned shard manifests, а не просто metadata: `map` и `landcover` по `65536` записей, `satellite` `65537`, `terrain` `28209` | `Application Support/TileCatalogs/*.json` | Offline/versioning слой у basemap явно шардированный и требует отдельной стратегии invalidation |
| `elevation-tiles/fsCachedData` очень активен и содержит много файлов 10-90 KB | sandbox cache | Elevation/terrain stats вычисляются с локальным файловым кэшем, а не только по сетевым запросам в реальном времени |
| `route-stats-11-18-24/*.json` содержит кэшированные `routeDistance`, `straightLineDistance`, `bearing`, `estimatedTime` | sandbox cache | Route planning/stat recalculation, вероятно, кэшируется отдельно от основной model DB |
| Пользовательские данные организованы вокруг projects | `database.sqlite`, строки UI | Новые сущности и workflow логичнее встраивать как project-scoped, а не global |
| В inspected profile база почти пустая: 1 project `iPad Data`, 1 пустой route, downloads/sync tables пусты | `database.sqlite`, `SyncServices`, `iCloud` | Это важная оговорка для reverse-engineering: часть выводов основана на структуре и runtime code paths, а не на богатом пользовательском наборе данных |
| Shared projects доступны офлайн | строки в бинаре | Sync и offline data model уже рассчитаны на multi-device/shared scenario |
| В строках есть явное предупреждение: logout удаляет локальные данные, несинхронизированные изменения потеряются | строки UI в бинаре | Любые изменения auth/sync flows надо делать очень осторожно |
| В настройках хранится `mapconfig.main` blob в defaults | `com.goatmaps.app.plist` | Часть map behavior настраивается через persisted config blob, а не только через DB |
| В bundle и бинаре зашиты локальные build paths разработчика `/Users/jesse/projects/Pheonix-Project/...` | strings бинаря | Это полезно для reverse-engineering структуры проекта; одновременно это признак неочищенного release build |
| Имя внутреннего проекта в путях: `Pheonix-Project` | strings бинаря | Вероятно внутреннее кодовое имя платформы и доменов `phoenixmaps.app` |
| В shipped build есть `package-list.json` с версиями зависимостей | app bundle | Удобно для inventory и security review без symbol server |
| Installed build уже требует `MinimumOSVersion = 18.0` | `Info.plist` | Можно использовать современные iOS APIs, но backward compatibility ограничена |
| App обновляет glyphs/sprites/styles отдельно от релиза | `MapSourceController` logs, `StaticMapAssets` | Visual regressions могут появляться из-за asset rollout, даже если бинарь не менялся |
| SyncService делает periodic check примерно раз в минуту и short-circuit'ится без auth token | `log.txt` | Даже без логина приложение живет по расписанию sync loop; это влияет на network/log noise и состояние runtime |
| Route planner telemetry уже различает `tool=routeMaker`, `snapMode=pedestrianRouting`, `addMode=tap` и `Purchase Flow Started` | `Analytics.swift` events в `log.txt` | Planner flow не только сложный технически, но и явно monetization-sensitive |

## 4. Практические выводы для разработки

| Задача | Куда смотреть в первую очередь | Что помнить |
|---|---|---|
| Изменить UX карты, жесты, camera behavior | `MLNMapViewWrapper`, `MapScreen`, MapLibre delegates | Это не чистый SwiftUI; карта живет в UIKit-hosted map view |
| Добавить/изменить overlay | `MapSources.json`, style JSON, `MapLayerConfiguration`, `Route/Track/WaypointDataSource` или overlay source configs | Нужно проверить и style, и URL rewrite, и offline story |
| Дебажить "карта пустая / слой не рисуется" | `log.txt`, `tmp/*.json`, `StaticMapAssets`, `.mapbox/cache.db`, `Cache.db`, локальный сервер `8123` | Ошибка может быть в style rewrite, local server, sprite/glyph download или tile source versioning |
| Дебажить terrain overlays / slope shading | `TiledTerrainService`, `TileServer`, `tmp/*.json`, `.mapbox/cache.db`, localhost URL templates | Contours и slope shading частично генерируются on-device; проверять нужно реальными `GET`, а не `HEAD` |
| Дебажить offline map issues | `MapDownloads`, `TileCatalogs`, `.mapbox/cache.db`, PMTiles logic | У приложения несколько разных offline-механизмов одновременно |
| Дебажить поиск | `GeocodeEarthSearchCompleter`, `GeonamesSearchCompleter`, ATS exceptions | Поиск, вероятно, не монолитный и может падать только у одного провайдера |
| Дебажить route planning / snap-to-trail | `TBMapzenRouting`, Stadia route API, route stats cache | Если routing backend недоступен, часть planner behavior неизбежно деградирует |
| Дебажить route planner gestures / drawing / selection | `DefaultMapTool`, `MeasureTool`, `WaypointTool`, `SelectPointMapTool`, `StrokeGestureRecognizer`, details handlers | Product gestures сидят в отдельном tool-слое и могут конфликтовать с `pan` / `pitch` MapLibre |
| Дебажить sync и missing user data | `AuthService`, `SyncService`, `ProjectAccessService`, `database.sqlite` | Data model тесно завязана на login/sync/project access |
| Добавить telemetry | `Amplitude`, `Sentry`, `XCGLogger` | Инфраструктура уже есть; не нужно тащить новый monitoring stack |
| Менять модели tracks/routes/waypoints | `database.sqlite` model tables, GPX import/export, route stats cache, map data sources | Это заденет и persistence, и overlays, и import/export, и stat calculation |
| Воспроизводить картографический баг между релизами | bundle `mapsources.json` + live `MapSources.json` + snapshot `Application Support/MapStyles` | Версия app не фиксирует фактический style/config state; без live asset snapshot сравнение может быть ложным |

## 5. Необычные или потенциально хрупкие места

| Особенность | Потенциальный риск |
|---|---|
| MapLibre, но legacy naming через `.mapbox/cache.db` и mapbox-style semantics | Легко ошибочно принять архитектуру за Mapbox-specific |
| Динамическое обновление `MapSources.json` и style assets | Config drift между релизами и воспроизводимость багов усложняются |
| Собственный `phoenix://` layer и локальный tile server | Еще один уровень, где может ломаться карта |
| Локальный tile server не поддерживает `HEAD` | Легко получить ложные выводы из health-check или ad-hoc диагностики |
| Slope shading zone spec сериализуется JSON-ом прямо в path URL | Ошибки serialization/parsing дают hard failure (`400`) и могут выглядеть как "сломанный terrain layer" |
| Сразу несколько cache layers для карты и stats | Сложнее миграции, cache invalidation и reproducibility |
| В live style слой может быть существенно больше bundled style | Баг можно не воспроизвести, если смотреть только на артефакты релизного `.app` без sandbox assets |
| Custom map tools и gesture recognizers живут поверх MapLibre | Gesture bugs и regressions сложнее локализовать: причина может быть не в самом renderer |
| `TBMapzenRouting` с placeholder metadata `your-version` | Dependency hygiene слабая; возможен внутренний форк без аккуратной публикации метаданных |
| Build paths разработчика попали в release binary | Не критично функционально, но показывает, что release hygiene можно улучшить |

## 6. Неполностью подтвержденные, но правдоподобные выводы

| Пункт | Текущее состояние |
|---|---|
| Основной persistence API может быть гибридом Core Data и SwiftData | `SwiftData.framework` линкуется, но хранилище выглядит как классический Core Data SQLite store |
| Backend на `goatmaps.com` похож на Django | Есть сильные косвенные признаки: `/api/check/`, CSRF, accounts/password change, auth/app endpoints; прямого server fingerprint здесь нет |
| Geocode Earth реально используется как активный runtime provider | Класс `GeocodeEarthSearchCompleter` в бинаре есть, но точный endpoint не был извлечен из cache/logs |
| CloudKit используется для данных | В бинаре есть CloudKit-related app delegate hooks, но entitlements и storage evidence не подтверждают его как основной data backend |
