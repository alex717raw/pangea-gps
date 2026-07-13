---
type: Research Evidence
title: "Офлайн-карты и данные"
description: "Технический стек и форматы данных для подготовки региональных пакетов оффлайн-карт."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/offline-map-data"
source_path: "reference-library/external-reference/world-geodata/global-geodata/offline-map-data.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/technology-options/cartography/protomaps-offline-formats.md"]
tags: ["cartography", "offline", "data", "pipeline", "formats", "mbtiles", "pmtiles", "geopackage", "research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Офлайн-карты и данные

## Базовый pipeline (конвейер обработки)

```text
OSM PBF / Overture / DEM / POI
  -> import (импорт): osmium, osm2pgsql, Planetiler, OpenMapTiles
  -> processing (обработка): PostGIS, GDAL, DuckDB, Tippecanoe
  -> tiles (тайлы): MVT, MBTiles, PMTiles, GeoPackage
  -> mobile pack (мобильный пакет): регион, стиль, поиск, маршруты, погода
```

## Форматы

| Формат | Что это | Где нужен |
|---|---|---|
| OSM PBF | Сжатый дамп OpenStreetMap | Исходник для карт и маршрутов. |
| MVT | Mapbox Vector Tile, векторный тайл | Быстрые стилизуемые карты. |
| MBTiles | SQLite-контейнер для тайлов | Офлайн-пакеты регионов. |
| PMTiles | Single-file (один файл) тайлов с HTTP range requests (частичной загрузкой) | Простая раздача и кеширование карт. |
| GeoPackage | OGC-формат для векторных/растровых GIS-данных | Полевые и профессиональные слои. |
| GeoJSON | Простой JSON (текстовый формат) для геоданных | Малые слои, обмен, прототипы. |
| GPX/KML/KMZ | Треки, маршруты, точки | Импорт/экспорт пользователя. |
| GeoTIFF | Геопривязанный растр | Спутник, рельеф, карты ведомств. |
| GRIB2/NetCDF/HDF5 | Метео- и радарные данные | Погодные модели и радары. |

## Источники карт

- [Geofabrik Downloads](https://download.geofabrik.de/) — региональные OSM PBF.
- [OpenStreetMap Planet](https://planet.openstreetmap.org/) — полный дамп OSM.
- [Overture Maps Docs](https://docs.overturemaps.org/) — открытые данные в GeoParquet.
- [Natural Earth](https://www.naturalearthdata.com/) — мелкомасштабные базовые слои.
- [Copernicus DEM](https://dataspace.copernicus.eu/) и [NASA SRTM](https://www.earthdata.nasa.gov/) — рельеф.

## Первые эксперименты

1. Собрать карту одной области из OSM PBF в MBTiles через Planetiler или OpenMapTiles.
2. Проверить MapLibre Native на Android/iOS с локальным MBTiles/PMTiles.
3. Добавить слой `surface`, `tracktype`, `smoothness`, `ford`.
4. Добавить DEM и посчитать уклоны вдоль маршрута.
5. Сравнить размер пакета: векторная карта, спутник, рельеф, поиск.
