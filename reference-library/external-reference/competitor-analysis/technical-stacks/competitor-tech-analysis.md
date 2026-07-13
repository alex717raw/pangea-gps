---
type: Research Evidence
title: "Конкуренты: Технологический разбор и Стек"
description: "Сравнительный анализ технических стеков и решений ключевых конкурентов на рынке оффлайн-навигации."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/competitor-analysis/technical-stacks/competitor-tech-analysis"
source_path: "reference-library/external-reference/competitor-analysis/technical-stacks/competitor-tech-analysis.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:competitive-architecture"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/competitor-analysis/product-market/Документация конкурентов.md", "/reference-library/external-reference/competitor-analysis/technical-stacks/onxoffroad-tech.md", "/reference-library/external-reference/competitor-analysis/technical-stacks/gaiagps-tech.md", "/reference-library/external-reference/competitor-analysis/technical-stacks/osmand-tech.md"]
tags: ["competitors", "tech-stack", "routing", "rendering", "offline", "formats", "research-evidence", "reference-library", "competitive-architecture"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Конкуренты: Технологический разбор и Стек

Срез данных: **2026-07-07**.  
Методология: данные собраны на основе открытых инженерных вакансий, блогов разработчиков, анализа API-запросов приложений и структуры их оффлайн-пакетов.

---

## 🗺️ Картографические и навигационные конкуренты

| Конкурент | Базовый рендерер карт | Источники геоданных | Движок роутинга (маршруты) | Офлайн-форматы данных |
| :--- | :--- | :--- | :--- | :--- |
| **AllTrails** | Mapbox Maps SDK (mobile), Mapbox GL JS (web) | OpenStreetMap, Mapbox, собственные треки сообщества | Облачный роутинг Mapbox | Локальный кэш Mapbox SQLite |
| **Komoot** | Mapbox-совместимый рендерер | OpenStreetMap, государственные ГИС Германии | Кастомный GraphHopper / Valhalla (в облаке) | Локальные векторные тайлы |
| **Gaia GPS** | Mapbox Maps SDK | OpenStreetMap (Gaia Topo), USGS, USFS, BLM, NASA, NOAA | Локальный роутинг на устройстве, облачный на бэкенде | SQLite базы тайлов, MBTiles |
| **onX Offroad** | Собственный рендерер (адаптация ArcGIS/Mapbox) | USFS, BLM, NPS, county parcels (кадастры), Planet (спутник) | Локальный оффлайн-роутинг по графу дорог | Проприетарные бинарные архивы офлайн-карт |
| **OsmAnd** | **Нативное C++ ядро** (`OsmAnd-core`) | OpenStreetMap (сырые XML/PBF) | Полностью локальный C++ роутер по графу дорог | Собственный сжатый бинарный формат **.obf** (SQLite базы) |
| **Guru Maps** | Нативный векторный рендерер (C++) | OpenStreetMap | Локальный роутер по графу дорог | Векторные карты в формате SQLite (.sqlitedb) |
| **Locus Map** | Нативный Android рендерер | OpenStreetMap, локальные растровые карты | Движки BRouter / GraphHopper | SQLite/MBTiles, векторные карты Mapsforge |
| **Avenza Maps** | Собственный растровый рендерер ГИС | Карты ведомств, импортированные пользователем | Отсутствует (только GPS-ориентирование по растру) | Форматы **GeoPDF** и **GeoTIFF** |
| **CalTopo** | Собственный растровый/векторный движок | USGS Topo, Forest Service, слои DEM (уклон склонов) | Локальный и облачный поиск путей | MBTiles блоки |

---

## 🌤️ Погодные конкуренты

| Приложение | Источник данных | Стек визуализации | Сценарий использования |
| :--- | :--- | :--- | :--- |
| **Windy.com** | ECMWF, GFS, ICON, AROME, ACCESS, NOAA | WebGL-слои частиц ветра поверх Leaflet/MapLibre | Анализ ветра, волн, температуры и осадков на интерактивной карте |
| **RadarScope** | NOAA NEXRAD Level II / Level III (США), AllisonHouse, WDT | Собственный нативный рендерер сырых радарных данных | Профессиональный мониторинг торнадо, гроз, града и мезоциклонов |
| **Weather Underground** | Сеть PWS (персональных метеостанций), Wundermap | Интегрированная карта с радарными слоями | Гиперлокальная погода от домашних станций в долинах и ущельях |

---

## 🎯 Выводы для нашей разработки

1. **Фокус на оффлайн-картографии:** OsmAnd доказывает, что написание ядра на C++ позволяет достичь полной независимости, но сильно усложняет код. Наш путь для MVP — связка **MapLibre Native + PMTiles/MBTiles**, что дает оффлайн-скорость Mapbox без вендор-лока.
2. **Дифференциация в оверлендинге (Off-road):** onX Offroad доказывает ценность кадастровых данных (публичные/частные земли). Мы должны реализовать аналогичный слой, используя открытый PAD-US и коммерческие парселы.
3. **Погода как фича маршрутизации:** Ни один outdoor-конкурент не умеет перестраивать маршрут в зависимости от погоды в реальном времени (например, объезд брода, если в горах прошел ливень). Это наше главное конкурентное преимущество (Weather-aware Routing).
