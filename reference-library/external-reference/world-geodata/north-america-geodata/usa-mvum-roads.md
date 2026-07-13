---
type: Research Evidence
title: "Лесные дороги и ограничения (USFS MVUM GIS Data)"
description: "Анализ официальных ГИС-данных Лесной службы США (MVUM) для легальной прокладки внедорожных маршрутов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-mvum-roads"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-mvum-roads.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:20:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/routing-navigation/README.md", "/reference-library/external-reference/technology-options/ai-geo/routing-engines.md"]
tags: ["routing", "navigation", "mvum", "usfs", "off-road", "public-roads", "forest-service", "gis-layers", "research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Лесные дороги и ограничения (USFS MVUM)

Внедорожная навигация в США во многом опирается на официальные стандарты Лесной службы (USFS). Первичным юридическим источником разрешенных для проезда лесных дорог являются карты **MVUM (Motor Vehicle Use Map)**.

---

## 1. Источник ГИС-данных

- **Репозиторий:** USDA Forest Service FSGeodata Clearinghouse.
- **Портал:** [data-usfs.hub.arcgis.com](https://data-usfs.hub.arcgis.com/)
- **Форматы:** ESRI File Geodatabase (GDB), Shapefiles.

---

## 2. Структура слоев и атрибутов

Данные MVUM организованы в два основных векторных слоя:

1. **`Trans_MVUM_Road` (Лесные дороги):** Содержит все грунтовые и лесные дороги на территории национальных лесов.
2. **`Trans_MVUM_Trail` (Внедорожные тропы):** Содержит тропы, разрешенные для проезда легких транспортных средств (мотоциклов, квадроциклов).

### Ключевые атрибутивные поля:
- **`Symbol`:** Указывает категорию дороги (например, пригодна для легковых машин, пригодна только для полноприводных авто 4x4, открыта для всех видов транспорта).
- **`Dates Open`:** Указывает период сезонной доступности (многие лесные дороги закрыты зимой/весной для предотвращения эрозии).
- **`Allowed Vehicle Class`:** Класс разрешенного транспорта (например, Passenger Car, High-Clearance 4x4, ATV, Motorcycle).

---

## 3. Использование в оффлайн-маршрутизации

При наполнении дорожного графа для таких движков, как GraphHopper или BRouter, слои MVUM накладываются поверх графа дорог OpenStreetMap:
- Дороги, отсутствующие в MVUM или помеченные как закрытые для автомобилей в текущие даты (`Dates Open`), получают бесконечный штраф стоимости проезда. Это предотвращает случайный заезд пользователей на закрытые территории, что карается крупными штрафами.
- Дороги с символом "High-Clearance 4x4 Only" автоматически исключаются из прокладки маршрутов для обычных кроссоверов и легковых автомобилей.
- Атрибуты сезонности импортируются в роутер в качестве временных ограничений (Time-dependent routing barriers).
