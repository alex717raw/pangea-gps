---
type: Research Evidence
title: "Данные светового загрязнения (Light Pollution)"
description: "Анализ геоданных для картографирования светового загрязнения и темного неба."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/light-pollution-data"
source_path: "reference-library/external-reference/world-geodata/global-geodata/light-pollution-data.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:25:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md"]
tags: ["research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Геоданные светового загрязнения (Light Pollution & Dark Sky)

Световое загрязнение (засветка) — важный фактор для выбора мест ночевки (кемпинга) в оверлендинге, если требуется темное небо (астрофотография, наблюдение за звездами). Единого "потребительского" API для этих нужд не существует (известный Dark Sky API закрыт Apple). Данные берутся из спутниковых измерений.

## 1. NOAA VIIRS (Nighttime Lights)
Спутниковый радар **Visible Infrared Imaging Radiometer Suite (VIIRS)** на борту спутника Suomi-NPP является основным глобальным источником измерений ночного освещения Земли.

*   **Поставщик:** Earth Observation Group (EOG).
*   **Формат:** Растровые GeoTIFF изображения (ежемесячные и ежегодные безоблачные композиты).
*   **Использование:** Разработчики загружают эти гигантские растры и либо нарезают из них Mapbox Vector Tiles, либо разворачивают собственный MapServer (GeoServer) для отдачи WMS-тайлов (изолиний засветки) на клиенты.

## 2. Google Earth Engine (GEE)
Разработчики часто используют **Google Earth Engine API**, где каталог VIIRS DNB (Day/Night Band) уже загружен.
*   **Особенности:** Через GEE API можно программно запрашивать значения яркости/светимости в конкретных координатах (Lat/Lon) или генерировать тайлы "на лету" без необходимости локально хранить терабайты растров.

## 3. Модели World Atlas of Artificial Night Sky Brightness
Расчетные геоданные, которые учитывают не только сам источник света (как VIIRS), но и рассеивание света в атмосфере. Часто распространяются научными институтами в виде готовых Shapefile/GeoJSON контуров уровней Бортля (Bortle Scale).

## Примечание
Популярный веб-сайт Lightpollutionmap.info не является B2D API-провайдером, а использует эти же сырые VIIRS/World Atlas растры. Для интеграции в наше приложение потребуется парсинг растров VIIRS.
