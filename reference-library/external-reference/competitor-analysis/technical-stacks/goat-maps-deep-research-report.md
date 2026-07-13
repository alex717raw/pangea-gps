---
type: Research Evidence
title: "Goat Maps Deep Research Report"
description: "In-depth technical analysis and research report on Goat Maps."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/competitor-analysis/technical-stacks/goat-maps-deep-research-report"
source_path: "reference-library/external-reference/competitor-analysis/technical-stacks/goat-maps-deep-research-report.md"
owner: "human_user"
maintainer: "project_team"
audience: "mixed"
created: "2026-07-10"
timestamp: "2026-07-10T00:00:00Z"
last_reviewed: "2026-07-10"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["goat-maps-technical-research"]
evidence_tier: 2
related_concepts: ["/reference-library/external-reference/competitor-analysis/technical-stacks/goat-maps-stack-matrix.md"]
tags: ["research-report", "competitors", "goat-maps", "analysis", "research-evidence", "reference-library", "competitive-architecture"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: passed
---

# Технический анализ Goat Maps

## Executive summary

Goat Maps — это навигационная система для «backcountry/оutdoor» (планирование маршрутов, запись треков, офлайн‑карты), где **мобильное приложение официально ориентировано на iOS/iPadOS и запуск на Mac с Apple Silicon**, а **Android‑версия на момент публичных материалов отсутствует**. Это подтверждается как карточкой приложения в App Store (минимальные версии ОС и совместимость), так и официальным FAQ в help‑центре. citeturn23view0turn33view0

С точки зрения картографии, команда прямо пишет, что **«большая часть картографических данных» поступает из OpenStreetMap (OSM)** и что обновление карты происходит **как минимум раз в месяц**. citeturn8view0 Публичные описания продукта указывают на собственный «Topo Map, designed from scratch» и спутниковые слои, включая **еженедельные обновления «from Sentinel»** (на маркетинговой странице) и «Satellite – Latest / Cloudless» с апдейтом «примерно раз в 14 дней» (в help‑центре). citeturn22search0turn11view0

На уровне UX/функций есть сильные, хорошо документированные элементы: **офлайн‑загрузка карт квадратами (basemaps) + отдельная модель загрузки «overlays»**, фоновая загрузка и системные уведомления, развитый планировщик маршрутов (режимы draw/point, snap‑to‑trail, сегменты/точки с атрибутами, интерактивный профиль высот), трекер (start/stop/pause/finish) и объектная модель данных (waypoints/routes/tracks + folders + projects, включая шаринг проектов). citeturn1view3turn11view0turn9view0turn31view0turn12search11

Ключевое ограничение этого исследования: **по доступным публичным страницам (без скачивания IPA/без live‑прокси) невозможно с высокой уверенностью назвать конкретный SDK рендеринга карты (Mapbox / MapLibre / MapKit и т.п.) и точные tile‑эндпойнты**. Поэтому по таким пунктам ниже приведены **гипотезы** и **репликационные шаги** для проверки (через MITM‑proxy/перехват трафика/инспекцию IPA на устройстве). citeturn22search4turn23view0turn33view0

## Методы и ограничения исследования

Исследование выполнено по **первичным публичным источникам** и «артефактам», которые реально доступны без приватного доступа:

Техники и инструменты, которые **фактически использовались** в этом отчёте:
- Публичный web‑краулинг/OSINT по доменам Goat Maps (маркетинговый сайт, web‑map страница, help‑центр на Zendesk, App Store). citeturn1view1turn22search4turn12search13turn23view0  
- Извлечение и просмотр **публичных скриншотов** (включая изображения с `static.goatmaps.com` и Zendesk‑attachments), чтобы подтвердить элементы UI. citeturn21view0turn21view1turn20view1

Техники, которые **логически релевантны запросу**, но **не были выполнены** в рамках данного окружения (и поэтому не могут выступать «доказательством» здесь):
- headless browser/DevTools‑HAR (для выявления JS‑бандлов web‑карты и сетевых вызовов);  
- MITM‑proxy (Charles/mitmproxy/Proxyman) для мобильного приложения;  
- скачивание и инспекция IPA/декомпиляция (class‑dump, `otool`, анализ `Info.plist`, embedded frameworks), анализ embedded‑SDK по бинарям;  
- автоматизированный скрейпинг стор‑метаданных сверх того, что отдаёт публичная HTML‑страница App Store.

Ограничение источников проявляется особенно сильно на `/map/`: страница позиционируется как web‑превью и требует включённого JavaScript, поэтому без полноценного браузерного рендеринга нельзя надёжно извлечь зависимости (map SDK, bundle names, endpoints). citeturn1view0turn22search4

## Архитектура мобильного приложения

### Поддерживаемые платформы и общий продуктовый контур

**Подтверждённые факты (уверенность: высокая):**
- Приложение существует в App Store как **Goat Maps** (категория Navigation), размер **~28.8 MB**. citeturn23view0  
- Минимальные ОС: **iOS 17.4+ / iPadOS 17.4+**, также указана совместимость с **macOS 14.4+ на Mac с Apple M1+** (типичный паттерн «iPad/iOS‑приложение доступно на Apple Silicon Mac»). citeturn23view0  
- Официальный FAQ: текущий фокус команды — **iOS и Mac app**, затем сайт; Android «может быть в будущем», но ресурсов мало (упоминается команда из двух разработчиков). citeturn33view0

**Вывод:** на текущем публичном контуре Goat Maps — это iOS‑центричный продукт с web‑компаньоном (preview) и без Android‑клиента в продакшене. citeturn22search4turn33view0

### Native vs cross‑platform (React Native/Flutter/Cordova) — что можно сказать строго

**То, что можно сказать строго (уверенность: высокая):**
- По публичным источникам **не опубликовано**: язык реализации (Swift/Obj‑C), факт использования React Native/Flutter и т.п. (ни в App Store, ни в help‑центре). Следовательно, это поле остаётся «unspecified». citeturn23view0turn12search13  

**Гипотеза (уверенность: низкая, потому что нет бинарных доказательств):**
- Вероятнее всего это **нативное iOS‑приложение** (Swift/SwiftUI/UIKit) по совокупности косвенных признаков: высокий minimum iOS (17.4), активное развитие iOS‑специфичных UX‑деталей и системных интеграций (таб‑бар, системные share sheet для экспорта GPX и т.п.). citeturn23view0turn4search13turn12search3  
- Однако без IPA‑инспекции это *не доказательство*: и Flutter/React Native тоже могут иметь высокий minimum iOS.

### Логическая архитектура: клиент, офлайн‑подсистема, синхронизация

Функциональные блоки, которые **подтверждаются документами/UX**:
- Офлайн‑карты: есть отдельный UX для загрузки basemap‑квадратов и управления загрузками, плюс отдельная механика для overlays. citeturn1view3turn20view1  
- Трекер: запись/пауза/завершение трека через вкладку Tracker. citeturn31view0  
- Планирование маршрута: инструменты создания маршрута, snap‑режимы, профиль высот, таблица по «legs». citeturn9view0turn21view1  
- Данные пользователя и организация: My Data содержит элементы (waypoints/routes/tracks/folders), есть поиск и сортировка; проекты (projects) — сущность для хранения данных и шаринга с правами. citeturn15search7turn12search11  
- Аккаунты: есть web‑регистрация/логин и password reset на домене goatmaps.com. citeturn16view0turn16view1turn29view0  

Ниже — **схема логической архитектуры**, которая следует из перечисленных возможностей (часть компонентов — вывод по здравому смыслу, помечено как inferred):

```mermaid
flowchart TB
  subgraph Client["Клиенты"]
    iOS["iOS/iPadOS app\n(offline maps, tracker, routing UI)"]
    Mac["Mac (Apple Silicon)\nчерез iOS/iPad app"]
    Web["Web Map (preview)\nJS SPA + account login"]
  end

  subgraph Backend["Серверная часть (предположительно)"]
    Auth["Auth / Account service"]
    Data["User Data API\n(projects, routes, tracks, waypoints)"]
    Tiles["Tile/Overlay delivery\n(basemaps + overlays)"]
    Route["Routing / snapping service\n(online)"]
  end

  subgraph Storage["Хранилища (локально/серверно)"]
    LocalCache["Локальный кеш\n(tiles/overlays + user data offline)"]
    DB["Серверное хранилище\nпроектов и шаринга"]
  end

  iOS --> LocalCache
  iOS --> Auth
  iOS --> Data
  iOS --> Tiles
  iOS --> Route

  Web --> Auth
  Web --> Data
  Web --> Tiles

  Data --> DB
```

Подтверждающая база для блоков: iOS/Mac фокус и отсутствие Android — из FAQ; наличие web‑карты как компаньона — с web‑страницы; наличие офлайна, маршрутов, трекера и управления данными — из help‑доков и скриншотов. citeturn33view0turn22search4turn1view3turn9view0turn31view0turn21view0turn21view1

## Картография и источники данных

### Источник базовых данных и частота обновлений

- Goat Maps заявляет, что **«Most of our map data comes from … OpenStreetMap»** и что **карта обновляется как минимум раз в месяц**. Это прямое утверждение команды в help‑центре. (Уверенность: высокая.) citeturn8view0

### Basemaps и overlays: публично названный каталог

Help‑центр фиксирует модель «один basemap + набор overlays»:

- Basemaps: **Topo / Satellite / Hybrid**. (Уверенность: высокая.) citeturn11view0turn20view1  
- Overlays (примеры из текущего списка): Historic Fires, Public Lands, Land Ownership, Satellite – Latest, Satellite – Latest Cloudless, USFS Motor Vehicle Use Map, USFS Timber Harvests. (Уверенность: высокая.) citeturn11view0

Важно: маркетинговая страница также подчёркивает наличие public land map, private land ownership map (не офлайн), slope angle shading и офлайн‑загрузки. citeturn22search0  
При этом одна из FAQ‑статей про land ownership противоречит старой формулировке («есть private land ownership, нет public land data») — а более новая статья про конфигурацию карты перечисляет Public Lands overlay. Вероятнее всего функциональность расширялась со временем (или речь о разных слоях/лицензировании). (Уверенность: средняя, потому что есть несостыковка источников.) citeturn8view1turn11view0

### Спутниковые источники: Sentinel и периодичность

Публично видны две формулировки:
- Маркетинговая страница: **«Weekly updating satellite imagery from Sentinel»** с вариантами «Most Recent» и «Cloud Free». (Уверенность: высокая как факт заявления.) citeturn22search0  
- Help‑центр для overlays: **Satellite – Latest / Cloudless** обновляется «примерно раз в 14 дней», и эти overlays **не доступны для офлайн‑скачивания**. (Уверенность: высокая.) citeturn11view0  

### SDK карты, форматы тайлов и провайдеры подложки: что установлено и что нет

**Установлено (уверенность: высокая):**
- В публичных help‑материалах и App Store описаниях **не названы** конкретные SDK/движки (Mapbox/MapLibre/Google/Apple MapKit/HERE) и **не опубликованы** tile server URL‑шаблоны. citeturn23view0turn12search13  

**Сильные гипотезы (уверенность: низкая → требует проверки):**
- Наличие «Topo map designed from scratch» плюс богатая система overlays и офлайн‑упаковка basemap‑квадратами выглядит совместимой с **векторными тайлами (PBF) и стилем в духе Mapbox Style Spec** (если используется Mapbox/MapLibre), *или* с **рендеренными растровыми тайлами (XYZ) поверх MapKit/MKTileOverlay**, если выбран Apple‑нативный стек. Факт наличия спутниковых слоёв и их большой «Estimated Size» в UI офлайн‑загрузчика указывает на существенную долю растровых данных (по крайней мере для satellite). citeturn21view0turn22search0  
- Ограничение «snap‑to‑trail offline — not yet» указывает, что snapping/маршрутизация опирается на онлайн‑сервис (OSRM/Valhalla/GraphHopper/собственная реализация) либо на серверные вычисления. citeturn8view2turn9view0  

## Карта: UI/UX, функции и вероятные реализации

### Каркас приложения и базовые контролы карты

По официальным скриншотам виден стабильный «shell» с нижними вкладками: **Map / Tracker / Tools / My Data / Settings**. (Уверенность: высокая.) citeturn21view2turn20view0

На экране карты присутствуют:
- кнопка **слоёв/меню карты** (stack icon), открывающая Map Menu с basemaps/overlays/My Data тумблерами; citeturn20view0turn20view1turn11view0  
- кнопка **позиционирования/навигации** (иконка «стрелки/компаса» на карте); citeturn21view2turn21view3  
- типичный жестовый UX для outdoor‑карт (pan/zoom; косвенно — наличие логики rotation‑lock и работа с «map rotate» в релиз‑нотах App Store говорит о поддержке вращения карты). (Уверенность: средняя; доказательство — упоминание rotation lock, но не полный список жестов.) citeturn23view0

### Слои, офлайн и загрузчик карт

Модель данных «basemaps vs overlays» подробно описана:

- Basemaps скачиваются **квадратами** на отдельном экране Download Maps; статусы квадратов отмечаются цветами (downloaded/ downloading/ to download/ to delete), загрузки могут идти в фоне, по завершении показывается уведомление. (Уверенность: высокая.) citeturn1view3turn21view0  
- Overlays скачиваются «целиком» (не квадратами), обычно небольшим пакетом; часть overlays онлайн‑only. (Уверенность: высокая.) citeturn1view3turn11view0  
- В Map Menu видны «облака» рядом с overlays (доступно для скачивания) и отдельный переход «More…» к каталогу overlays. (Уверенность: высокая.) citeturn20view1turn11view0

Вероятная реализация (гипотеза; уверенность: низкая):
- Для basemap‑квадратов приложение либо:  
  1) скачивает пачки тайлов (XYZ) и складывает в локальный кеш/SQLite‑подобное хранилище, либо  
  2) использует контейнер формата MBTiles/подобный, где квадрат = пакет тайлов.  
Без инспекции файловой системы приложения это не подтвердить.

### Маршрутизация, snap‑to‑trail и редактор маршрутов

Функции планирования маршрута подтверждаются help‑статьёй и скриншотами:
- Route planner запускается из вкладки Tools, далее выбор режима добавления (draw vs points) и snapping mode; при snapping on в point‑mode используется «shortest path appropriate for the selected mode», в draw‑mode линия «snapped to the nearest road or trail». (Уверенность: высокая.) citeturn9view0  
- Поддерживаются атрибуты точек/сегментов: имена, заметки, цвет, travel mode для оценки времени; смена snapping для сегмента «re-snapped». citeturn9view0  
- Есть Undo, split segment (long‑press по сегменту), интерактивный elevation profile с привязкой к карте, а также табличное представление по legs. citeturn9view0turn21view1  
- Snap‑to‑trail офлайн **пока не работает** (намерение добавить в будущем). (Уверенность: высокая.) citeturn8view2turn9view0  

Отсюда следует важный архитектурный вывод: snapping почти наверняка требует либо онлайн‑сервиса маршрутизации/матчинга, либо предварительно подготовленного графа троп на устройстве (второго пока нет, раз офлайн не поддержан). (Уверенность: средняя.) citeturn8view2turn9view0

### Трекинг и обработка GPS‑треков

- Запись трека стартует/останавливается во вкладке Tracker; при остановке предлагается finish/pause/delete. (Уверенность: высокая.) citeturn31view0  
- В FAQ подробно объясняется, что GPS‑дистанция «шумная» и что Goat Maps применяет **упрощение/сглаживание трека** (“track simplification”) для баланса между «jitter adds distance» и «too much simplification underestimates». (Уверенность: высокая как описание алгоритмического подхода, без деталей конкретного алгоритма.) citeturn19view0  

### POI/объекты, аннотации, поиск и управление данными

- Waypoints можно создавать несколькими способами: «my location», «на карте/ввод координат», «tap по карте → Location Info → Waypoint»; поддерживается выбор иконки/цвета. (Уверенность: высокая.) citeturn12search3  
- Доступ к данным возможен «tap на карте (select item)» либо через вкладку My Data; в My Data есть поиск, сортировка, удаление свайпом и т.п. (Уверенность: высокая.) citeturn15search7  
- Projects: все создаваемые данные принадлежат проекту; проект можно шарить с ролями read/write/admin; есть visibility‑контроль проекта для отображения на карте. (Уверенность: высокая.) citeturn12search11  
- Land Ownership: включается overlay и показывает границы/владельцев также в on‑tap меню карты. (Уверенность: высокая.) citeturn8view1  

## Сводная таблица технологий, доказательств и уверенности

| Область | Наблюдение / “детект” | Доказательства (первичные) | Уверенность |
|---|---|---|---|
| Платформы | iOS/iPadOS + «доступно на Mac (M1+)» | App Store: Compatibility iOS 17.4+, iPadOS 17.4+, macOS 14.4+ (M1+) citeturn23view0 | Высокая |
| Android | Android‑версии нет (возможна в будущем) | FAQ “Will there be an Android version?” citeturn33view0 | Высокая |
| Web‑клиент | Есть web map preview как компаньон | Описание web map preview citeturn22search4 | Высокая |
| Web‑технологии | SPA, требующий JS (детали бандлов неизвестны) | `/map/` показывает «enable JavaScript»; но зависимости не извлечены citeturn1view0turn22search4 | Средняя |
| Источник векторных данных | OpenStreetMap как основной источник, обновления “at least once a month” | Статья “Where is the trail data from?” citeturn8view0 | Высокая |
| Basemaps | Topo / Satellite / Hybrid | “How to configure the map” + UI citeturn11view0turn20view1 | Высокая |
| Overlays (каталог) | Fires, Public Lands, Land Ownership, USFS MVUM, Timber Harvests, Satellite Latest/Cloudless и др. | “How to configure the map” citeturn11view0 | Высокая |
| Спутниковые данные | Sentinel (weekly на сайте) + “~14 days” для некоторых overlays | Маркетинг: Sentinel weekly citeturn22search0; Help: ~14 days citeturn11view0 | Высокая (как факт заявлений) |
| Офлайн‑карты | Basemap‑квадраты, фоновая загрузка, уведомления; overlays отдельно | “Downloading Maps” + скриншот загрузчика citeturn1view3turn21view0 | Высокая |
| Snap‑to‑trail | Офлайн не поддержан (пока) | FAQ “Does snap to trail work offline?” citeturn8view2 | Высокая |
| Конкретный map SDK | Mapbox/MapLibre/MapKit — **не определено публично** | Нет упоминаний в первичных источниках; требуется IPA/HAR | Низкая |
| Форматы тайлов/URL tile server | Vector/raster/MBTiles/XYZ — **не подтверждено** | Нужны сетевые трассы и файловая инспекция | Низкая |

## Доказательства и артефакты

Ниже перечислены ключевые артефакты, которые удалось извлечь в ходе исследования (все URL приведены **в точном виде**).

### App Store и официальные страницы

```text
https://apps.apple.com/us/app/goat-maps/id6499279582
```
citeturn23view0

```text
https://www.goatmaps.com/
https://www.goatmaps.com/map/
https://www.goatmaps.com/about/
https://www.goatmaps.com/privacy/
```
citeturn1view1turn1view0turn16view2turn5view0

### Help‑центр (Zendesk) — ключевые статьи

```text
https://help.goatmaps.com/hc/en-us
https://help.goatmaps.com/hc/en-us/articles/41987112548755-How-to-configure-the-map
https://help.goatmaps.com/hc/en-us/articles/38060370375315-Downloading-Maps
https://help.goatmaps.com/hc/en-us/articles/38832933723411-How-to-plan-a-route
https://help.goatmaps.com/hc/en-us/articles/38821557882515-How-to-record-a-track
https://help.goatmaps.com/hc/en-us/articles/38753381597459-Where-is-the-trail-data-from
https://help.goatmaps.com/hc/en-us/articles/37952633349779-Does-snap-to-trail-work-offline
https://help.goatmaps.com/hc/en-us/articles/35256393130771-Will-there-be-an-Android-version
```
citeturn12search8turn11view0turn1view3turn9view0turn31view0turn8view0turn8view2turn33view0

### Скриншоты, подтверждающие UI

Скриншоты с публичного CDN (маркетинговые изображения):
```text
https://static.goatmaps.com/images/home/screenshot-2.1481d37d0b03.jpeg
https://static.goatmaps.com/images/home/screenshot-3.c8bd4dacf515.jpeg
https://static.goatmaps.com/images/home/screenshot-4.8323f21c923d.jpeg
https://static.goatmaps.com/images/home/screenshot-5.72e34a0572ed.jpeg
```
citeturn21view0turn21view1turn21view2turn21view3

Пример attachments из help‑центра (Zendesk), показывающих Map Menu и экран карты:
```text
https://help.goatmaps.com/hc/article_attachments/41987112546963
https://help.goatmaps.com/hc/article_attachments/41987112546451
```
citeturn20view1turn20view0

### “Network traces / JS bundles / native libs” — что не удалось подтвердить

- В доступных первичных источниках **не обнаружены**: ссылки на публичные репозитории, developer docs по API, списки зависимостей/SDK, JS‑bundle URL web‑карты, а также признаки конкретного mobile map SDK (Mapbox/MapLibre/Google/Apple) в текстовой части страниц. citeturn22search4turn23view0turn12search13  
- Поэтому в этом отчёте **не приводятся** реальные HAR‑трейсы, HTTP‑заголовки API, plist/gradle‑entries или фрагменты кода из бандлов — их можно получить только при выполнении шагов верификации ниже.

## Рекомендации для дальнейшей верификации и воспроизводимости

Ниже — практический план, который позволяет превратить гипотезы (SDK/тайлы/эндпойнты) в доказанные факты.

### Проверка SDK карты и нативных зависимостей (iOS)

- Снять **IPA** легальным способом (например, через Apple Configurator / Xcode + устройство / iMazing — в зависимости от прав и политики) и проверить:
  - `Payload/*.app/Frameworks/` на наличие фреймворков `MapboxMaps.framework`, `MapLibre.framework`, `GoogleMaps.framework` и т.п.
  - `Info.plist` на `NSLocation*UsageDescription`, background modes, URL schemes.
  - бинарь через `strings`/`otool -L` (ищем “mapbox”, “maplibre”, “mbtiles”, “tiles”, “valhalla”, “osrm”…).  
- Результат: точное определение **native SDK identifiers** и библиотек.

### Сетевой анализ (iOS + web map)

- iOS: настроить MITM‑прокси (Charles/Proxyman/mitmproxy) + доверенный CA на устройстве; затем:
  - открыть Map screen → сменить basemap/overlay → скачать квадраты → проложить маршрут со snapping → экспорт GPX.
  - в HAR/сессии зафиксировать: домены, эндпойнты, параметры (z/x/y), форматы (`.pbf`, `.mvt`, `.png`, `.jpg`, `.mbtiles`, protobuf/json).
- Web map: в Chrome DevTools:
  - вкладка Network → сохранить HAR;  
  - Sources → найти “mapbox-gl”, “maplibre-gl”, “leaflet”, “ol/”, “@maplibre…”;
  - Application → Service Worker, Cache Storage (если есть).  
- Результат: точные **tile server URLs**, формат тайлов (vector/raster), схема авторизации API.

### Офлайн‑форматы и локальное хранилище

- На iOS‑устройстве/симуляторе: инспекция sandbox приложения (если доступна):
  - размер и структура папок кеша карт;
  - поиск файлов *.mbtiles, sqlite‑баз, или каталогов `z/x/y.ext`.
- Результат: подтверждение, используют ли MBTiles‑подход, собственный пакетный формат или “raw tile cache”.

### Верификация маршрутизации/snap‑to‑trail

- Сравнить поведение «snap on» в point‑mode (shortest path) и draw‑mode (snap to nearest road/trail) из help‑описания с сетевыми вызовами:
  - есть ли отдельный routing endpoint;
  - какой движок вероятен по сигнатурам ответов (OSRM/Valhalla имеют узнаваемые JSON‑структуры).
- Учитывать факт, что офлайн‑snapping пока отсутствует. citeturn8view2turn9view0

### Риск‑ориентированные замечания

- Если продукт использует OSM‑данные (что заявлено), при использовании стороннего рендера/тайлов важно проверить соответствие требованиям атрибуции в приложении и офлайн‑пакетах (где и как отображается attribution). citeturn8view0  
- Privacy: на сайте указано использование Google Analytics (в privacy policy), но для приложения стоит отдельно проверить crash/analytics SDK по списку embedded frameworks и сетевым доменам телеметрии. citeturn5view0turn23view0
