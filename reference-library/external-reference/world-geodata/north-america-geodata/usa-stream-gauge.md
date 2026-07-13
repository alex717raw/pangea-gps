---
type: Research Evidence
title: "Уровни воды и речные броды (Stream Gauge Data)"
description: "API для получения данных об уровне воды в реках, ручьях и на бродах."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-stream-gauge"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-stream-gauge.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:28:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/weather/README.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-mvum-roads.md"]
tags: ["research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Уровни воды и речные броды (Stream Gauge Data)

Пересечение бродов — одна из самых опасных операций в оверлендинге. Знание текущего уровня воды в реке в реальном времени позволяет алгоритму маршрутизации предупреждать пользователя или запрещать прокладку маршрута через конкретный брод.

## USGS Water Data API

[USGS Water Data API](https://api.waterdata.usgs.gov/) — модернизированный REST-сервис Геологической службы США, заменивший устаревший WaterServices в конце 2025 года.

*   **Сеть:** Более 13 000 гидрологических станций по всей территории США.
*   **Ключевые эндпоинты:**
    *   `/monitoring-locations` — поиск станций по координатам, штату или Bounding Box.
    *   `/latest-conditions` — текущий уровень воды (gauge height) и расход (streamflow) в реальном времени.
    *   `/daily` — исторические дневные агрегаты (мин., макс., среднее).
*   **Формат:** JSON (OGC API compliant).
*   **Доступ:** Бесплатно, без API-ключа.

## Применение в маршрутизации

1.  По координатам OSM-тега `ford=yes` ищем ближайшую станцию USGS.
2.  Запрашиваем `/latest-conditions` для неё.
3.  Если gauge height превышает порог (зависит от класса автомобиля), движок маршрутизации помечает брод как «непроходимый» и пересчитывает маршрут.
