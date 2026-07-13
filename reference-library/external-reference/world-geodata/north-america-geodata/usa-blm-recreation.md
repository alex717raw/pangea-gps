---
type: Research Evidence
title: "Базы кемпингов и POI (Recreation Data)"
description: "Анализ независимых баз данных и API мест отдыха, кемпингов и точек интереса."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-blm-recreation"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-blm-recreation.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:25:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/routing-navigation/README.md"]
tags: ["research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Точки интереса (POI) и места отдыха

Для туризма и оверлендинга важны точные базы кемпингов (в том числе диких) и зон рекреации. Коммерческие платформы (например, iOverlander) являются прямыми конкурентами. Поэтому мы ориентируемся на открытые правительственные данные (B2D).

## Recreation Information Database (RIDB) API
[RIDB API](https://ridb.recreation.gov/) — это официальный интерфейс (США), предоставляющий доступ к исчерпывающей базе данных федеральных зон отдыха.

*   **Источники данных:** U.S. Forest Service (USFS), National Park Service (NPS), Bureau of Land Management (BLM) и другие агентства.
*   **Типы данных:**
    *   `/facilities`: Кемпинги, места для пикников.
    *   `/campsites`: Детализация отдельных стоянок в кемпинге.
    *   `/recareas`: Национальные парки и крупные лесные массивы.
*   **Доступ:** Предоставляется бесплатно по API-ключу (через портал Recreation.gov). Выдает JSON с координатами, правилами посещения, разрешенными активностями и ссылками на резервирование.
*   **Преимущества:** Эталонный, независимый источник данных (First-party data). Нет конфликта интересов с нашим разрабатываемым приложением.

## Интеграция с навигацией
RIDB API используется для первоначальной загрузки POI-слоев (GeoJSON), которые конвертируются в векторные тайлы для отображения на карте. Координаты площадок передаются в оффлайн-движки маршрутизации (BRouter/GraphHopper) в качестве целевых точек (waypoints).
