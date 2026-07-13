---
type: Research Evidence
title: "Погодные радары Северной Америки (NEXRAD / GeoMet)"
description: "Государственные источники погодных радаров в США и Канаде (NEXRAD, MRMS, MSC GeoMet)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-weather-radar"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-weather-radar.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/world-geodata/north-america-geodata/README.md", "/reference-library/external-reference/world-geodata/global-geodata/global-weather-radar.md"]
tags: ["weather", "radar", "precipitation", "nexrad", "mrms", "geomet", "research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Погодные радары Северной Америки (США и Канада)

Для рынка США и Канады мы можем интегрировать бесплатные государственные данные высочайшего качества напрямую через собственный бэкенд нарезки тайлов, что минимизирует расходы по сравнению с использованием коммерческих API.

## 1. NOAA NEXRAD / MRMS (США)
- **Что дает:** Сырые данные радарной сети США (Level II и Level III). MRMS (Multi-Radar Multi-Sensor) дает высокоточные композиты осадков, града и молний в реальном времени.
- **Документация:** [NEXRAD on AWS](https://registry.opendata.aws/noaa-nexrad/), [MRMS System](https://www.nssl.noaa.gov/projects/mrms/)
- **Лицензия и цены:** Бесплатно (Public Domain).
- **Офлайн:** Нет. Данные обновляются каждые 2-5 минут.
- **Плюсы:** Максимальная точность для территории США.
- **Минусы:** Требуется собственный бэкенд для декодирования сложных бинарных форматов (GRIB2, NEXRAD Archive) и нарезки их на тайлы для мобильного приложения.

## 2. MSC GeoMet (Канада)
- **Что дает:** Радарные мозаики и метеорологические слои правительства Канады.
- **Документация:** [MSC GeoMet API](https://api.weather.gc.ca/)
- **Лицензия и цены:** Бесплатно (Open Government License - Canada).
- **Плюсы:** Готовые WMS-тайлы, которые легко наложить на карту в MapLibre/Mapbox.
