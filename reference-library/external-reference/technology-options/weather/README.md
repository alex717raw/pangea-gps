---
type: Research Evidence
title: "Погода и радары"
description: "Общий обзор метеорологических источников и систем отображения осадков реального времени."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/weather/README"
source_path: "reference-library/external-reference/technology-options/weather/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:weather"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/world-geodata/global-geodata/open-meteo.md", "/reference-library/external-reference/world-geodata/global-geodata/global-weather-radar.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-wildfire.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-snowpack-data.md"]
tags: ["weather", "radar", "precipitation", "open-meteo", "rainviewer", "forecast", "nowcast", "research-evidence", "reference-library"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Погода и радары

Погода нужна не как отдельная красивая карта, а как часть маршрута: когда стартовать, где переждать дождь, где опасен брод, где сильный ветер, снег или жара.

## Важное ограничение

Live radar (радар в реальном времени) не работает полностью офлайн. Реальная схема:

1. Перед поездкой скачать прогноз, слои осадков и предупреждения.
2. В пути обновлять данные при любой связи.
3. Офлайн использовать cached forecast (сохраненный прогноз), локальные датчики и последние загруженные радарные кадры.
4. В UI (интерфейсе) явно показывать возраст данных.

## Источники

| Источник | Что дает | Документация | Роль |
|---|---|---|---|
| Open-Meteo | Forecast API (прогноз), исторические данные, модели разных служб | [Docs](https://open-meteo.com/en/docs), [features](https://open-meteo.com/en/features) | Лучший старт для прогноза и MVP. |
| OpenWeather | Weather maps (погодные тайлы), прогнозы, осадки | [API](https://openweathermap.org/api), [Weather Maps 2.0](https://openweathermap.org/api/weather-map-2) | Быстрые погодные слои на карте. |
| Tomorrow.io | Map tiles (картографические тайлы), forecast/nowcast (прогноз/краткосрочный прогноз), alerts (предупреждения) | [Weather maps](https://docs.tomorrow.io/reference/get-map-tile) | Коммерческий вариант для глобальных погодных слоев. |
| Meteomatics | REST API, WMS (картографический веб-сервис), модели/наблюдения | [Getting started](https://www.meteomatics.com/en/api/getting-started/), [WMS](https://www.meteomatics.com/en/api/wms/) | Сильный коммерческий поставщик для серьезной погоды. |
| RainViewer | Radar tile timeline (тайлы радарной анимации) | [API](https://www.rainviewer.com/api.html), [Weather Maps API](https://www.rainviewer.com/api/weather-maps-api.html) | Быстрая проверка радарного overlay (слоя поверх карты). |
| NOAA/NEXRAD | Сырые и архивные радарные данные США | [NEXRAD](https://www.ncei.noaa.gov/products/radar/next-generation-weather-radar), [AWS Open Data](https://registry.opendata.aws/noaa-nexrad/), [NWS API](https://www.weather.gov/documentation/services-web-api) | США: raw radar (сырой радар), alerts, наблюдения. |
| EUMETNET OPERA | Европейские радарные продукты | [ORD API](https://eumetnet.github.io/openradardata-documentation/1-ORD-API-overview/), [MeteoGate](https://api.meteogate.eu/documentation/eu-eumetnet-weather-radar) | Европа: радары и композиты. |
| MET Norway | Forecast, nowcast, Nordic radar | [API](https://api.met.no/), [Nowcast](https://api.met.no/weatherapi/nowcast/2.0/documentation), [Yr developer](https://developer.yr.no/) | Скандинавия, бесплатный качественный источник. |
| DWD | Немецкие open data: модельные, радарные, наблюдения | [Open Data](https://www.dwd.de/EN/ourservices/opendata/opendata.html), [Bright Sky](https://brightsky.dev/docs/) | Германия/Центральная Европа. |
| ECMWF | Open Data (открытые прогнозные данные), глобальная модель | [Open data](https://www.ecmwf.int/en/forecasts/datasets/open-data), [AWS](https://registry.opendata.aws/ecmwf-forecasts/) | Среднесрочный прогноз и backend (серверная обработка). |
| Xweather / meteoblue | Коммерческие погодные карты и API | [Xweather](https://www.xweather.com/), [meteoblue maps API](https://business.meteoblue.com/products/weather-apis/weather-maps-api) | Платные альтернативы для зрелого продукта. |

## Что исследовать первым

1. Open-Meteo: прогноз по маршруту на 10 дней, hourly (почасовой) и daily (дневной).
2. OpenWeather или Tomorrow.io: погодные тайлы поверх Mapbox/MapLibre.
3. RainViewer: радарная анимация как быстрый прототип.
4. NOAA/NEXRAD: raw radar pipeline (конвейер сырого радара) для США.
5. EUMETNET OPERA: радарный pipeline для Европы.
6. Weather-aware routing: штрафы за дождь на грунте, снег, ветер, грозу, жару.
