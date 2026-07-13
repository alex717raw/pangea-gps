---
type: Research Evidence
title: "GraphHopper Custom Models"
description: "Архитектура использования GraphHopper для динамической передачи параметров высоты и веса от мобильного клиента."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/vehicle-routing-dimensions/graphhopper-custom-models"
source_path: "reference-library/external-reference/technology-options/vehicle-routing-dimensions/graphhopper-custom-models.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:vehicle-routing-dimensions"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/vehicle-routing-dimensions/README.md"]
tags: ["graphhopper", "routing", "custom models", "dimensions", "research-evidence", "reference-library", "vehicle-routing-dimensions"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# GraphHopper Custom Models

Стандартные движки маршрутизации (например, OSRM) требуют предварительной компиляции профилей машин. Это не подходит для нашего приложения, так как каждый автодом имеет уникальные габариты, и мы не можем скомпилировать отдельный граф для каждого пользователя.

## Выбор движка: GraphHopper
Для архитектуры бэкенда выбран **GraphHopper**. Это независимый open-source движок (лицензия Apache 2.0), который позволяет гибко настраивать параметры маршрутизации. Ключевая технология, которую мы используем, — **Custom Models**.

## Динамическая передача габаритов
Мобильное приложение (в профиле автомобиля) позволяет пользователю задать:
*   `height` (Высота в метрах, напр. `3.85`)
*   `width` (Ширина в метрах, напр. `2.5`)
*   `weight` (Вес в тоннах, напр. `12.5`)

При запросе маршрута эти данные не просто выбирают готовый профиль, а отправляются на бэкенд в виде JSON-схемы (Custom Model payload).

### Архитектура JSON-запроса (Пример)
Бэкенд GraphHopper динамически применяет множитель веса (`multiply_by: 0`), блокируя ребра графа, которые не подходят по габаритам.

```json
{
  "profile": "truck",
  "priority": [
    {
      "if": "max_height < 3.85",
      "multiply_by": "0"
    },
    {
      "if": "max_weight < 12.5",
      "multiply_by": "0"
    },
    {
      "if": "max_width < 2.5",
      "multiply_by": "0"
    }
  ],
  "points": [
    [13.4, 52.5],
    [13.5, 52.6]
  ]
}
```

## Преимущества подхода
1.  **Zero Downtime:** Нет необходимости перестраивать графы при изменении профиля машины.
2.  **Гибкость:** Пользователь может временно изменить габариты (например, если он снял палатку с крыши или отцепил прицеп) прямо в полевых условиях, и следующий запрос маршрута сразу же учтет эти изменения.
