---
type: Research Evidence
title: "Канада — Геоданные для оверлендинга (Canada Geodata)"
description: "Использование открытых данных провинций (Crown Lands, FSR) и Backroad Mapbooks для навигации в Канаде."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/canada-geodata"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/canada-geodata.md"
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
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/north-america-geodata/README.md"]
tags: ["research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Канада — Картография и Геоданные

Оверлендинг в Канаде сильно зависит от понимания лесовозных дорог и границ общественных земель. В отличие от США с их федеральными ведомствами (USFS, BLM), в Канаде управление землей децентрализовано.

## 1. Коронные земли (Crown Lands)

В Канаде аналогом общественных земель США являются Crown Lands (около 89% территории страны).
*   **Архитектурная сложность:** Единой национальной карты не существует. Данные хранятся на уровне провинций.
*   **Интеграция:** Маршрутизатору необходимо забирать WMS/Vector Tiles с провинциальных порталов. Например:
    *   **Онтарио:** *Crown Land Use Policy Atlas (CLUPA)*.
    *   **Британская Колумбия / Альберта:** Собственные GeoHub порталы.
*   Алгоритм маршрутизатора должен визуально выделять эти зоны для легального дикого кемпинга (wild camping).

## 2. Лесовозные дороги (Forest Service Roads - FSR)

В таких провинциях как Британская Колумбия (BC), огромная сеть дорог создана для лесозаготовки. 
*   **Источники данных:** BC Data Catalogue предоставляет "Forest Tenure Road Segment Lines".
*   **Проблематика:** Эти данные часто запаздывают. Дорога может быть "открыта" в GIS-файле, но по факту размыта или перекрыта шлагбаумом (deactivated).
*   **Решение:** Для BC существует комьюнити-проект *Service Road Atlas*, который позволяет агрегировать статусы дорог в реальном времени.

## 3. Золотой стандарт: Backroad Mapbooks (BRMB)

Для коммерческих приложений золотым стандартом канадской топографии является **Backroad Mapbooks (BRMB)**.
*   **Доступность:** BRMB предоставляет самую точную закрытую базу ресурсных дорог, троп для снегоходов и ATV, а также POI для рыбалки.
*   **Интеграция:** BRMB не предоставляет открытого API для инди-разработчиков (они продают подписку через свое приложение или интегрируются с гигантами вроде Gaia GPS). Для стартапа потребуется заключать B2B-соглашение о лицензировании их слоев.

## 4. Общие рекомендации для движка

*   **Offline First:** Сотовая связь в Канаде пропадает практически сразу при съезде с трансканадской магистрали. Офлайн-карты критичны.
*   **Сезонность:** Большинство FSR в Скалистых горах закрыты или завалены снегом до конца июня. Интеграция с локальными метеостанциями или слоем `snowpack` обязательна.
