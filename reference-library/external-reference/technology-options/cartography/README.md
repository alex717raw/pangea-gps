---
type: Research Evidence
title: "Картография"
description: "Общий обзор картографических технологий, SDK и стандартов для Adventure Travel приложений."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/cartography/README"
source_path: "reference-library/external-reference/technology-options/cartography/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:cartography"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/world-geodata/global-geodata/offline-map-data.md", "/reference-library/external-reference/technology-options/cartography/mapbox.md", "/reference-library/external-reference/technology-options/cartography/maplibre.md", "/reference-library/external-reference/world-geodata/global-geodata/cellular-coverage.md", "/reference-library/external-reference/world-geodata/global-geodata/light-pollution-data.md", "/reference-library/external-reference/world-geodata/global-geodata/satellite-imagery.md"]
tags: ["cartography", "map-sdk", "osm", "maptiler", "arcgis", "research-evidence", "reference-library"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Картография

Цель раздела — собрать технологии для карты, офлайн-режима, собственных слоев, спутника, рельефа и будущей независимости от одного поставщика.

## Главные варианты

| Вариант | Роль | Документация | Что проверить |
|---|---|---|---|
| Mapbox | Быстрый коммерческий MVP: mobile SDK (мобильный SDK), offline maps (офлайн-карты), стили, спутник, навигация | [Mapbox Docs](https://docs.mapbox.com/), [Android offline](https://docs.mapbox.com/android/maps/guides/offline/), [Navigation SDK](https://docs.mapbox.com/android/navigation/guides/) | Цена, лицензия, офлайн-лимиты, качество в дикой местности. |
| MapLibre Native | Open-source (открытый код) рендерер карт для iOS/Android | [MapLibre](https://maplibre.org/), [MapLibre Native](https://github.com/maplibre/maplibre-native) | Производительность, офлайн-пакеты, Flutter/React Native обертки. |
| OpenStreetMap | Основной открытый источник геоданных | [OSM Wiki](https://wiki.openstreetmap.org/), [tile policy](https://operations.osmfoundation.org/policies/tiles/), [vector policy](https://operations.osmfoundation.org/policies/vector/) | Теги `surface`, `smoothness`, `tracktype`, `ford`, качество по регионам. |
| OpenMapTiles | Схема и генерация MVT (векторных тайлов) из OSM | [OpenMapTiles Docs](https://openmaptiles.org/docs/), [mobile guide](https://openmaptiles.org/docs/mobile/mobile/) | Можно ли собрать свои региональные пакеты. |
| MapTiler | Готовые карты, SDK, спутник, self-hosting (самостоятельный хостинг) | [MapTiler](https://www.maptiler.com/), [OpenStreetMap API](https://www.maptiler.com/openstreetmap/), [data](https://www.maptiler.com/data/) | Стоимость, офлайн/онпрем, качество стилей. |
| Stadia Maps | Векторные тайлы, совместимые с MapLibre/OpenMapTiles | [Vector tiles](https://docs.stadiamaps.com/vector/) | Альтернатива Mapbox/MapTiler для онлайн-карт. |
| HERE | Коммерческий SDK с офлайн-навигацией | [HERE SDK](https://www.here.com/platform/here-sdk), [Android docs](https://docs.here.com/here-sdk/docs/android-readme) | Автонавигация, лицензия, доступ к off-road данным. |
| TomTom | Коммерческий SDK с офлайн-картами и навигацией | [TomTom docs](https://developer.tomtom.com/documentation), [offline Android](https://developer.tomtom.com/navigation/android/guides/offline/quickstart) | Автомобильный сценарий и стоимость. |
| ArcGIS | GIS (геоинформационная система) для профессиональных офлайн-приложений | [ArcGIS SDKs](https://developers.arcgis.com/documentation/glossary/arcgis-maps-sdks/), [offline apps](https://developers.arcgis.com/documentation/offline-mapping-apps/) | Полевые работы, сложные слои, сложность лицензии. |
| Google Maps | Сильный онлайн-стек, слабый для полного офлайна | [Navigation SDK](https://developers.google.com/maps/documentation/navigation/android-sdk), [FAQ](https://developers.google.com/maps/documentation/navigation/android-sdk/faq) | Не подходит как базовый офлайн-движок: Navigation SDK не дает полноценный offline mode. |
| Overture Maps | Открытые структурированные данные: places, buildings, transportation | [Docs](https://docs.overturemaps.org/), [schema](https://docs.overturemaps.org/schema/) | Дополнение к OSM для POI и стабильных ID. |

## Другие аналоги

- Thunderforest — outdoor/cycle map tiles (тайлы для активностей).
- CARTO — геоаналитика и визуализация.
- Jawg Maps — hosted maps (облачные карты), MapLibre-compatible.
- Protomaps — PMTiles и open-source карта.
- Organic Maps/Maps.me stack — open-source мобильная офлайн-картография как технический ориентир.

## Инструменты экосистемы MapLibre

- **Maputnik** — открытый визуальный редактор стилей MapLibre (style JSON); проект организации MapLibre. Запуск: десктоп-CLI (`maputnik --file style.json`, режим `--watch` — живая правка файла) или Docker (`ghcr.io/maplibre/maputnik:main`). Роль: замена редактора стилей из кабинета Mapbox Studio для трека B. Проверено Context7 2026-07-12 (`/maplibre/maputnik`).

## Что важно для нашего продукта

1. Полный офлайн: карта, поиск, POI, маршрут, треки.
2. Поддержка грунтовок и бездорожья: OSM-теги качества дороги.
3. Спутник и рельеф: проверка фактической проходимости.
4. Собственные слои: броды, лагеря, опасности, закрытия дорог, отзывы.
5. Лицензии: ODbL у OSM требует корректной атрибуции и внимания к производным базам.
