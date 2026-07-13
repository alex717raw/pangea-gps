---
type: Research Evidence
title: "Карта технологий"
description: "Карта приоритетов и технологических доменов для приключенческой навигации."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/market-and-strategy/product-strategy/technology-map"
source_path: "reference-library/external-reference/market-and-strategy/product-strategy/technology-map.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-13T00:00:00Z"
last_reviewed: "2026-07-13"
lifecycle: external_reference
risk_scope: low
framework_levels: [2]
source_ids: ["legacy-research-corpus:product-strategy"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/source-evaluation/api-source-evaluation.md"]
tags: ["strategy", "technology-map", "priority-p0", "priority-p1", "priority-p2", "research-evidence", "framework-level-2", "product-strategy"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Карта технологий

Основа из документов компании: GPSBOX — универсальный мобильный набор картографических и навигационных инструментов для пересечённой местности, не привязанный к транспорту или виду активности. Главная ценность — надёжность, свобода, офлайн-работа и лучший клиентский опыт.

## P0: изучать первым

| Направление | Технологии | Зачем |
|---|---|---|
| Карта в мобильном приложении | Mapbox Maps SDK, MapLibre Native | Быстро проверить качество карты, офлайн-режим, стили, производительность. |
| Данные карты | OpenStreetMap, Mapbox Streets, OpenMapTiles, MapTiler Data | Дороги, тропы, POI (точки интереса), покрытия, ограничения, населенные пункты. |
| Офлайн-карты | MBTiles, PMTiles, GeoPackage, SQLite | Региональные пакеты для поездок без связи. |
| Маршрутизация | GraphHopper, BRouter, OSRM | Построение маршрутов по OSM (OpenStreetMap) и кастомным весам. |
| Рельеф | SRTM, Copernicus DEM, Terrain-RGB | Уклоны, набор высоты, видовые точки, сложность маршрута. |
| Погода | Open-Meteo, OpenWeather, Tomorrow.io, Meteomatics, NOAA/NEXRAD, EUMETNET OPERA | Прогноз, радары, осадки, предупреждения, погодные слои на карте. |
| Треки и точки | GPX, KML/KMZ, GeoJSON, SQLite/RTree | Импорт/экспорт, запись, хранение, обмен. |

## P1: изучать после базового прототипа

| Направление | Технологии | Зачем |
|---|---|---|
| Self-hosted maps (свои карты) | Planetiler, OpenMapTiles, TileServer GL, Martin, Tegola | Уйти от зависимости от одного провайдера и контролировать стоимость. |
| Гео-база | PostGIS, DuckDB, GeoParquet, Overture Maps | Аналитика, импорт больших данных, свои слои. |
| Гео-индексы | H3, S2, Geohash | Быстрый поиск рядом, кластеризация, покрытие областей. |
| Поиск | Photon, Pelias, Nominatim, Mapbox Search | Адреса, POI, офлайн/онлайн поиск. |
| Спутник | Mapbox Satellite для MVP; Esri World Imagery, MapTiler Satellite, Sentinel, Landsat и коммерческие поставщики после MVP | Проверка дорог, лагерей, ландшафта и сезонности; смена поставщика без смены доменной модели карты. |
| Синхронизация аккаунта | Ktor API, PostgreSQL, объектное хранилище S3; Supabase как управляемая инфраструктура старта | Собственный Kotlin-протокол, версии и конфликтные копии без прямой связи мобильного клиента со схемой облака. |

## P2: стратегический ресерч

| Направление | Технологии | Зачем |
|---|---|---|
| Локальный AI planner (ИИ-планировщик) | LLM on-device (языковая модель на устройстве), tool calling (вызов инструментов) | Переводить желание пользователя в ограничения маршрута. |
| Scenic scoring (оценка красоты) | DEM-анализ, viewshed (видимость), POI-граф, weather-aware scoring | Строить не самый короткий, а лучший приключенческий маршрут. |
| Свои данные сообщества | moderation pipeline (модерация), trust score (оценка доверия), conflict resolution (разрешение конфликтов) | Сделать базу треков/точек лучше, чем у конкурентов. |

## Базовая гипотеза архитектуры

```text
Mobile app
  -> Map renderer (Mapbox или MapLibre)
  -> Offline data pack (карты, рельеф, POI, погода)
  -> Routing engine (GraphHopper/BRouter)
  -> Scoring engine (оценка красоты, риска, сложности)
  -> Weather engine (прогноз, радар, предупреждения)
  -> Sync backend (синхронизация треков, точек, маршрутов)
```

Ключевой принцип: LLM (языковая модель) не строит путь по графу. Она формулирует ограничения, вызывает гео-инструменты и объясняет варианты человеку.
