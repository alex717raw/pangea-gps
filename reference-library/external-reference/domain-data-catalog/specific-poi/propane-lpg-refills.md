---
type: Research Evidence
title: "Газ и Пропан (LPG Refills)"
description: "Решение проблемы \"Автогаз vs Бытовой газ\" и интеграция первоисточников данных по заправке."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/specific-poi/propane-lpg-refills"
source_path: "reference-library/external-reference/domain-data-catalog/specific-poi/propane-lpg-refills.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: medium
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:specific-poi"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/domain-data-catalog/specific-poi/README.md"]
tags: ["lpg", "propane", "autogas", "afdc", "gas", "research-evidence", "reference-library", "specific-poi"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Газ и Пропан (LPG Refills)

Для оверлендеров газ жизненно важен для готовки еды и отопления палаток/фургонов зимой.

## Ключевая проблема: "Autogas vs Propane Bottle"
Самая частая ошибка навигационных приложений (вкл. Google Maps) — они смешивают заправку машин с Газобаллонным Оборудованием (ГБО / Autogas) и заправку переносных баллонов (Propane Bottle Exchange/Refill).
*   Во многих странах Европы (например, Испания, Франция) **запрещено** заправлять бытовые баллоны на автогазовых заправках без стационарного крепления.
*   Приложение должно **жестко разделять** эти две категории разными иконками на карте.

## Архитектура сбора данных (Первоисточники)

### 1. Северная Америка (США и Канада)
*   **Первоисточник:** Министерство энергетики США (DOE).
*   **Интеграция:** Используется официальный **AFDC (Alternative Fuels Data Center) API**. Это высоконадежный первоисточник, предоставляющий точные локации заправок пропана.
*   **Обогащение:** Данные из AFDC API дополняются через Google Places API (для подтягивания свежих часов работы и фотографий).

### 2. Европа и мир
*   **Первоисточник:** Топливные компании (Repsol, Total) и партнерские агрегаторы газовых синдикатов (например, база `myLPG.eu`, которая получает данные напрямую от сетей и юзеров).
*   **Интеграция:** Так как единого открытого API для всего мира нет, мы разрабатываем систему импорта (ETL Pipeline), которая:
    1. Парсит CSV/KML файлы от европейских ассоциаций автогаза.
    2. Позволяет пользователям (UGC) репортить новые точки "Bottle Exchange" (где можно просто обменять пустой баллон на полный).

### Адаптеры и переходники
В UX приложения (в карточке POI газовой заправки) необходимо добавить метаданные о **типе коннектора**. В Европе существует 4 разных стандарта газовых пистолетов (ACME, Dish, Bayonet, Euronozzle). Пользователь должен знать, какой переходник ему понадобится на конкретной заправке.
