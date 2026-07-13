---
type: Research Evidence
title: "Мексика — геоданные (Mexico Geodata)"
description: "Использование INEGI для 4x4, специфика Cuota vs Libre, и картография безопасности."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/central-america-geodata/mexico-geodata"
source_path: "reference-library/external-reference/world-geodata/central-america-geodata/mexico-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:central-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/central-america-geodata/README.md", "/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md"]
tags: ["research-evidence", "reference-library", "central-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Мексика — геоданные и безопасность

Мексика предлагает гигантские пространства для оверлендинга, от пустынь Баха Калифорния до джунглей Юкатана. Главные вызовы здесь — качественная картография мелких грунтовок и безопасность.

## 1. Официальные геоданные (INEGI)

Главный источник данных в Мексике — **INEGI (Национальный институт статистики и географии)**.
*   **Масштабы:** INEGI предоставляет высокодетализированные топографические карты масштабов 1:50 000 и 1:20 000, которые включают мелкие грунтовки (dirt roads), недоступные в Google Maps.
*   **Использование:** Приложения вроде Atlogis, Gaia GPS и OsmAnd (через импорт в OSM) активно используют слои INEGI.
*   **Open Data:** Векторные данные (SHP) открыты для свободного скачивания, что позволяет использовать их для генерации собственных оффлайн-карт.

## 2. Специфика дорог: Cuota vs Libre

Маршрутизатор в Мексике должен уметь четко разделять два типа дорог:
*   **Cuotas (Платные):** Быстрые, безопасные, патрулируются "Зелеными ангелами" (Green Angels - техпомощь). Идеальны для транзита. Минусы — высокая цена (только наличные песо).
*   **Libres (Бесплатные):** Идут через деревни, живописны, но полны незаметных "лежачих полицейских" (topes). Значительно медленнее и менее безопасны ночью.

## 3. Безопасность и Картели

Безопасность — критический фактор. Картели иногда устраивают внезапные перекрытия дорог (блокады горящими машинами).
*   **Night Driving:** Езда ночью в Мексике **строго не рекомендуется** из-за риска наткнуться на криминальную активность, животных на дороге или незаметные `topes`. *(см. [Нюансы маршрутизации: Временные ограничения](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#9-ночные-ограничения-daylight-driving-only))*
*   **Маршрутизация:** Движок должен интегрировать карту рисков (State Advisories) и по умолчанию избегать прокладки второстепенных маршрутов (off-road) через штаты с высоким уровнем картельной активности (например, Мичоакан, Синалоа), предлагая там исключительно дороги Cuota.
