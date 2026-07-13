---
type: Research Evidence
title: "Offline Routing Engines (GraphHopper, BRouter, OSRM)"
description: "Технический анализ движков оффлайн-маршрутизации для приключенческих поездок и оверлендинга."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-geo/routing-engines"
source_path: "reference-library/external-reference/technology-options/ai-geo/routing-engines.md"
owner: "project_owner"
maintainer: "ai_mentor_skill"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["openstreetmap-docs", "offline-map-data"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/routing-navigation/README.md", "/reference-library/external-reference/technology-options/ai-geo/offline-ai-routing.md"]
tags: ["routing", "engines", "graphhopper", "brouter", "osrm", "offline", "maps", "research-evidence", "reference-library", "ai-geo"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Движки оффлайн-маршрутизации

Для построения маршрутов на мобильном устройстве без доступа к сети интернет рассматриваются три ключевых движка с открытым исходным кодом.

---

## 1. GraphHopper

GraphHopper — это быстрый гео-движок на Java, работающий на дорожном графе OpenStreetMap.

### Кастомные модели (Custom Models)
GraphHopper идеально подходит для оверлендинга, так как поддерживает **Custom Models** — JSON-правила, которые динамически меняют веса ребер (скорость и приоритет) графа в зависимости от свойств дороги:

```json
{
  "priority": [
    { "if": "road_environment == TUNNEL", "multiply_by": 0.2 },
    { "if": "surface == GRAVEL", "multiply_by": 1.4 },
    { "if": "road_class == TRACK", "multiply_by": 1.6 }
  ],
  "speed": [
    { "if": "surface == MUD", "multiply_by": 0.4 },
    { "if": "max_slope > 12", "multiply_by": 0.5 }
  ]
}
```

### Применимость
- **Плюсы:** Легко интегрируется в Android-приложения, очень гибко настраивается под разные классы внедорожников.
- **Минусы:** Написание кастомных моделей на Java/JSON требует предварительного нагрузочного тестирования на мобильных процессорах.

---

## 2. BRouter

BRouter — это специализированный оффлайн-роутер для мобильных устройств (первоначально под Android).

### Особенности
- Использует кастомные текстовые файлы профилей (BRouter profiles) для задания правил проходимости и штрафов.
- Отлично оптимизирован под расчет уклонов рельефа в реальном времени.
- Позволяет строить длинные маршруты (сотни километров) на устройствах с малым объемом оперативной памяти.

### Применимость
- **Плюсы:** Низкое потребление памяти, встроенная поддержка Android, качественный учет перепада высот.
- **Минусы:** Сложный синтаксис файлов конфигурации профилей, историческая ориентированность на велосипедные и пешие маршруты (требуется адаптация под авто/4x4).

---

## 3. OSRM (Open Source Routing Machine)

OSRM — сверхбыстрый движок на C++.

### Особенности
- Использует профили маршрутизации, написанные на языке Lua.
- Рассчитывает пути за миллисекунды за счет предварительной контракции графа (Contraction Hierarchies).

### Применимость
- **Плюсы:** Максимальная скорость работы.
- **Минусы:** Требует загрузки всего графа дорог в оперативную память (RAM), что делает невозможным его запуск на мобильных телефонах для больших регионов. Подходит только для серверной части.

