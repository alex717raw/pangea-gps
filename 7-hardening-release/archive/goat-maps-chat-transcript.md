---
type: Archived Trace
title: Goat Maps Chat Transcript
description: Raw chat transcript of the Goat Maps technical research.
status: archived
authority: archived_trace
okf_version: "0.1-draft"
profile_id: ai-mentor-okf-guardian-v1
profile_version: "1.0.0"
concept_id: 7-hardening-release/archive/goat-maps-chat-transcript
source_path: 7-hardening-release/archive/goat-maps-chat-transcript.md
owner: human_user
maintainer: project_team
audience: mixed
created: "2026-07-10"
timestamp: "2026-07-10T00:00:00Z"
last_reviewed: "2026-07-10"
lifecycle: archived_record
risk_scope: low
framework_levels: [0]
source_ids: []
evidence_tier: 3
related_concepts: []
tags: [chat-transcript, research, goat-maps, archived]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: not_applicable
---

# Chat Transcript

## 1. User

````text
# Files mentioned by the user:

## deep-research-report.md: /Users/admin/Downloads/deep-research-report.md

## My request for Codex:
У меня на компьютере установлено это приложение. Проведи исследование его поведения и узнай по максимуму, какой у него стек.
````

## 2. Assistant

````text
Сначала уточню, к какому именно приложению относится запрос: посмотрю контекст в текущей папке и в указанном `/Users/admin/Downloads/deep-research-report.md`, затем перейду к разбору установленного бандла, его ресурсов и сетевого/рантайм-поведения.
````

## 3. Assistant

````text
Файл в `Downloads` показывает, что речь о `Goat Maps`. Теперь перехожу к локальной инсталляции: найду `.app`, сниму метаданные бандла, встроенные фреймворки/энтitlements, контейнер приложения и следы сетевых доменов, чтобы отделить подтверждённые факты от гипотез.
````

## 4. Assistant

````text
Приложение найдено в `/Applications/Goat Maps.app`. Сейчас снимаю технический профиль самого бандла: `Info.plist`, Mach-O, подпись, зависимости и содержимое `Frameworks`, чтобы понять, это iOS-приложение на Mac или нативный macOS-бандл и какие SDK реально встроены.
````

## 5. Assistant

````text
Это уже полезный сигнал: верхний `.app` — не обычный macOS-бандл, а контейнер для iOS-приложения (`Executable=/Applications/Goat Maps.app/Wrapper/GoatMaps.app/GoatMaps`). Дальше разбираю внутренний iOS-бандл и его private/public фреймворки, там обычно и лежат основные доказательства стека.
````

## 6. Assistant

````text
Внутри уже виден основной ответ по картографическому стеку: приложение тянет `MapLibre.framework`, а не `Mapbox`/`MapKit` как основной renderer. Теперь добираю вторичные доказательства: SPM-зависимости, конфиги источников карт, аналитика/краш-репорты и локальное хранилище пользователя.
````

## 7. Assistant

````text
Сейчас проверю живое поведение при запуске: появится ли sandbox-контейнер, какие базы/кэши создаются, какие хосты открываются и что приложение хранит локально. Это даст не только стек, но и фактическую модель работы офлайн-карт, маршрутизации и телеметрии.
````

## 8. Assistant

````text
Приложение запускается, но процесс исполняется из временной распаковки macOS для iOS-on-Mac, а не напрямую из `/Applications`. Теперь ищу реальные следы рантайма по всей `~/Library`: это покажет sandbox-пути, базы данных, cookie/storage и кэши карт.
````

## 9. Assistant

````text
У процесса уже есть содержательный рантайм-профиль: sandbox живёт в `~/Library/Containers/A5DADC11-...`, приложение поднимает локальный HTTP-сервер на `localhost:8123`, держит соединения к `127.0.0.1:8080` и пишет несколько SQLite-баз. Теперь разбираю сами базы и логи, чтобы понять модель хранения карт, данных пользователя и внутреннего проксирования тайлов.
````

## 10. Assistant

````text
Логи уже раскрывают поведение довольно глубоко: при старте приложение скачивает `MapSources.json`, стили и спрайты, использует локальный tile server для `glyphs` и контуров, а доменные тайлы ходят в `phoenixmaps.app`, `goatmaps.com` и `api.maptiler.com`. Добираю ещё три слоя: пользовательские настройки, офлайн-хранилища MapLibre/Mapbox и структуру папок загрузок.
````

## 11. Assistant

````text
Структура хранения тоже складывается: есть отдельная предметная база (`projects/routes/tracks/waypoints/downloads`), отдельный MapLibre/Mapbox tile cache, динамически обновляемые `MapStyles/MapSources`, и локальный каталог `TileCatalogs` с версиями слоёв. Добираю содержимое моделей и синхронизационные следы, чтобы аккуратно отделить `SwiftData/Core Data`, офлайн-скачивание и серверную синхронизацию.
````

## 12. Assistant

````text
В поисковом и routing-слое уже всплыли отдельные компоненты: `TBMapzenRouting`, `GeocodeEarthSearchCompleter`, `GeonamesSearchCompleter` и `api.stadiamaps.com/route/v1`. Проверяю точные хосты и конфиги этих сервисов, чтобы не оставлять это на уровне названий классов.
````

## 13. Assistant

````text
Исследование по рантайму уже собрано. Закрою приложение, чтобы не оставлять его запущенным после инспекции, и затем сведу выводы в короткий технический отчёт с уровнями уверенности.
````

## 14. Assistant

````text
Исследовал локально установленный `Goat Maps`, а не только публичные материалы. Главный вывод: это не обычный macOS-app, а iOS/iPadOS-приложение, запущенное на Mac через wrapper. Установленный билд у тебя: `2025.11` (`20251010`), `arm64`, `MinimumOSVersion = 18.0`, собран `Xcode 26.0` и подписан как iPhone OS app. Подтверждение в [Info.plist](</Applications/Goat Maps.app/Wrapper/GoatMaps.app/Info.plist>) и код-сигнатуре бандла.

**Подтверждённый стек**
- Основа приложения: `Swift` + `SwiftUI`, при этом активно используются `UIKit`, `CoreLocation`, `StoreKit`, `WebKit`, `PDFKit`, `TipKit`, `SwiftData`/`Core Data`-стек. Это видно по зависимостям бинаря и символам.
- Картографический renderer: `MapLibre` (`maplibre-gl-native-distribution 6.7.0`), не `Mapbox` и не `MapKit` как основной движок. Подтверждение в бинаре и [package-list.json](</Applications/Goat Maps.app/Wrapper/GoatMaps.app/package-list.json>).
- Карты и стили: собственный стек `phoenix://...` поверх MapLibre. Внутри используются style-spec v8 JSON, динамические стили, свои basemap/overlay endpoints и кастомный URL rewrite. Конфиги лежат в [mapsources.json](</Applications/Goat Maps.app/Wrapper/GoatMaps.app/mapsources.json>) и обновлённой копии [MapSources.json](</Users/admin/Library/Containers/A5DADC11-29B6-499C-A613-C582996ED99A/Data/Library/Application Support/MapSources.json>).
- Локальный tile server: приложение поднимает HTTP-сервер на `localhost:8123`. Это не гипотеза, а факт из логов: [log.txt](</Users/admin/Library/Containers/A5DADC11-29B6-499C-A613-C582996ED99A/Data/Library/Logs/log.txt>).
- Офлайн/тайлы: используются `PMTiles`, собственные каталоги тайлов и offline cache в стиле Mapbox/MapLibre. Есть `PMTilesFile`, `PMTileDownloadManager`, `.mapbox/cache.db`, `TileCatalogs`, `MapDownloads`.
- Хранилище данных: предметная SQLite-база с сущностями `Project`, `Route`, `Track`, `Waypoint`, `MapDownload`, `MapOverlayDownload`, `BasemapTileDownload`. Это лежит в [database.sqlite](</Users/admin/Library/Containers/A5DADC11-29B6-499C-A613-C582996ED99A/Data/Library/Application Support/database.sqlite>).
- Аналитика и crash reporting: `Amplitude-Swift 1.9.2`, `Sentry Cocoa 8.36.0`, плюс Apple Search Ads attribution.
- Поиск и маршрутизация: есть `GeocodeEarthSearchCompleter`, `GeonamesSearchCompleter`, `TBMapzenRouting`; в строках бинаря торчит `https://api.stadiamaps.com/route/v1`. То есть routing почти наверняка идёт через Stadia/Mapzen-совместимый сервис.
- Доп. пакеты: `FlyingFox` (локальный HTTP server), `CoreGPX`, `ZIPFoundation`, `SwiftProtobuf`, `XCGLogger`, `BottomSheet`, `MultiSlider`, `DeviceGuru`, `gis-tools`, `mvt-tools`, `SwiftSimplify`, `keychain-swift`.

**Что приложение реально делает при старте**
- Создаёт sandbox-контейнер в `~/Library/Containers/A5DADC11-29B6-499C-A613-C582996ED99A/...`.
- Логирует запуск, стартует tile server на `8123`, поднимает кеши и начинает грузить map assets. Подтверждение в [log.txt](</Users/admin/Library/Containers/A5DADC11-29B6-499C-A613-C582996ED99A/Data/Library/Logs/log.txt>).
- Сначала берёт `mapsources.json` из бандла, затем обновляет его из сети. В твоей установке live-версия уже отличается от bundled-версии, то есть картографическая конфигурация обновляется независимо от релиза приложения.
- Скачивает glyphs, sprites и style JSON в `Application Support/StaticMapAssets` и `Application Support/MapStyles`.
- Переписывает стили во временные JSON-файлы в `Data/tmp/*.json`, встраивая туда локальные contour-тайлы через `http://localhost:8123/...`.
- Создаёт и ведёт несколько отдельных кешей: `Cache.db`, `.mapbox/cache.db`, `elevation-tiles`, `route-stats-*`, `HTTPStorages`.
- Грузит локальные quad-tree индексы для `TrackDataSource`, `RouteDataSource`, `WaypointDataSource`.
- Если нет логина, синхронизацию и проверку подписки пропускает. В логах есть `Not logged in, not syncing` и обращения к `goatmaps.com/api/...`.

**Сетевые и backend-следы**
- Собственные домены стека: `styles.phoenixmaps.app`, `basemap-tiles.phoenixmaps.app`, `overlay-tiles.phoenixmaps.app`, `overlays.phoenixmaps.app`, `tiles.goatmaps.com`, `www.goatmaps.com/api/...`.
- High-zoom satellite идёт через `api.maptiler.com`.
- Government topo использует ArcGIS/USGS.
- По паттернам `CSRF token`, `/accounts/password/change/`, `/api/check/` backend очень похож на `Django`. Это уже вывод средней уверенности, не прямое доказательство.

**Что особенно важно**
- Основной map stack теперь можно считать установленным точно: `Swift/SwiftUI + MapLibre + FlyingFox(local tile server) + Core Data/SwiftData SQLite + PMTiles + Sentry + Amplitude + Stadia routing`.
- `Mapbox` в приложении остался в naming/caching-слое (`.mapbox/cache.db`, mime/type semantics), но renderer именно `MapLibre`.
- Клиент довольно “толстый”: много логики на устройстве, собственные data sources, локальный tile proxy, локальные стили, офлайн-кэши высот и route stats.

Если нужно, следующим сообщением могу собрать это в полноценный markdown-отчёт с таблицей: `компонент -> доказательство -> уверенность`. Приложение после исследования я закрыл.
````

## 15. User

````text
Что из этого стека занимается именно UI управлением, управлением с картой? То есть вот как она двигается, как она реагирует на палец, как она поворачивается, то есть как человек взаимодействует именно с картой, вот этот механизм, чем он управляется здесь?
````

## 16. Assistant

````text
Сейчас отвечу по слоям: что именно держит UI оболочку, а что реально управляет самой картой, жестами и камерой. Здесь граница довольно чёткая по логам и символам бинаря.
````

## 17. Assistant

````text
Если именно про “механизм карты под пальцем”, то главный ответ: **этим управляет `MapLibre`**.

Разделение тут такое:

**1. Кто управляет самой картой**
- **`MapLibre`**: панорамирование, pinch-zoom, rotation, camera, отклик на касания, hit-testing по объектам карты, отрисовка слоёв, аннотаций и тайлов.
- В приложении это видно по `MapLibre.framework`, классам `MLN...`, `MLNMapViewWrapper`, `MLNOfflineStorage`, `MLNComputedShapeSource`.
- То есть “карта едет, крутится, реагирует на палец” в первую очередь делает не SwiftUI, а именно `MapLibre`-view.

**2. Кто управляет UI вокруг карты**
- **`SwiftUI`**: экраны, кнопки, панели, нижние шторки, настройки, меню, тулбары.
- **`BottomSheet`**: нижние панели/шторки поверх карты.
- **`UIKit`**: мост для встраивания `MapLibre`-карты внутрь SwiftUI.
- По символам видно `UIViewRepresentable`, то есть карта почти наверняка обёрнута как UIKit-view внутри SwiftUI.

**3. Кто связывает карту и приложение**
Самая важная прослойка у них, судя по именам, это:
- `MLNMapViewWrapper.swift`
- `MapScreen.swift`
- `MapLayerConfiguration.swift`
- `LocationInfoSheet.swift`
- `CurrentTrackAnnotation.swift`

Это уже их собственный код, который:
- настраивает map view,
- включает/выключает rotate,
- переключает стили и оверлеи,
- показывает sheet по тапу,
- рисует текущий трек,
- добавляет route/waypoint/track-слои.

**4. Кто подаёт данные на карту**
Это не жесты, но важно для интерактивности:
- `RouteDataSource`
- `TrackDataSource`
- `WaypointDataSource`

Они отдают данные в карту как shape/vector sources, чтобы объекты были кликабельны и рисовались поверх basemap.

**Итого коротко**
- **Жесты, движение карты, зум, поворот, камера**: `MapLibre`
- **UI-обвязка и панели**: `SwiftUI` + `BottomSheet`
- **Связка между ними**: их кастомный `MLNMapViewWrapper` и экранные контроллеры

То есть архитектурно это выглядит так:

```text
SwiftUI UI
  -> MLNMapViewWrapper
    -> MapLibre map view
      -> gestures/camera/rendering
```

Если хочешь, следующим сообщением могу отдельно разложить:
1. что именно делает `MapLibre`,
2. что именно делает их кастомная обёртка,
3. где, вероятнее всего, реализованы tap/long-press/select object/snap-to-trail.
````

## 18. User

````text
А почему MapLibre напрямую нельзя встроить в SwiftUI? Зачем нужен UIKit как посредник?
````

## 19. Assistant

````text
Потому что `MapLibre` сам по себе не является `SwiftUI.View`. Он предоставляет **UIKit-компонент** уровня `UIView` (`MLNMapView`), а SwiftUI умеет работать только с тем, что либо:
- уже написано как `SwiftUI.View`,
- либо обёрнуто через `UIViewRepresentable`.

То есть “напрямую” в чистый SwiftUI его встроить нельзя не потому, что это запрещено, а потому что у библиотеки другой UI-модель.

Причина глубже такая:

- `SwiftUI` декларативный: ты описываешь состояние, а система решает, как обновить UI.
- `MapLibre` императивный и stateful: у него есть долгоживущий `map view`, camera state, gesture recognizers, render loop, tile loading, delegate callbacks, hit-testing, анимации камеры.

Для карты это очень важно: это не просто “виджет”, а большой живой движок с собственным циклом жизни. Такие штуки на iOS исторически живут как `UIView`.

Поэтому схема обычно такая:

```text
SwiftUI экран
-> UIViewRepresentable
-> MLNMapView (MapLibre / UIKit)
```

Зачем это удобно:

- `MapLibre` получает привычную для себя среду: `UIView`, gestures, delegates, lifecycle.
- `SwiftUI` получает мост: можно из state менять стиль, центр, zoom, selected object.
- Обратные события тоже пробрасываются: tap, drag, camera changed, select feature.

Почему у Apple с `MapKit` есть `Map {}` в SwiftUI, а тут нет:
- потому что Apple сама написала для `MapKit` нативную SwiftUI-обёртку.
- у `MapLibre` такой встроенной официальной SwiftUI-обвязки здесь нет, поэтому приложение делает свою. У тебя она как раз и видна по символу `MLNMapViewWrapper`.

Коротко: **UIKit здесь не “лишний посредник”, а хост для самого картографического движка**. SwiftUI сверху управляет экраном и состоянием, а реальная карта живёт внутри UIKit-view.

Если хочешь, я могу дальше разложить, какие конкретно вещи в Goat Maps, вероятнее всего, сидят:
1. в `SwiftUI`,
2. в `MLNMapViewWrapper`,
3. внутри самого `MapLibre`.
````

## 20. User

````text
Сохрани всё содержание этого чата без сокращений и без сжиманий в отдельный документ и положи его в репозиторий.
````

## 21. Assistant

````text
Сохраню в репозиторий полный пользовательский транскрипт этого диалога в отдельный markdown-файл, без пересказа и без сжатия. Сначала создам документ в корне текущего репозитория и внесу туда все видимые сообщения по порядку.
````

## 22. Assistant

````text
Создаю файл `CHAT_TRANSCRIPT_GOAT_MAPS.md` в корне репозитория и кладу туда весь видимый диалог по порядку, включая промежуточные апдейты и последние вопросы про `MapLibre`/`UIKit`.
````
