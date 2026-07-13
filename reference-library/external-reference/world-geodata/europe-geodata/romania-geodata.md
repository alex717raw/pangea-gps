---
type: Research Evidence
title: "Румыния — геоданные и горные перевалы"
description: "Источники геоданных, кадастра и дорожных условий Румынии для оверлендинга."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/romania-geodata"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/romania-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:39:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:europe-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/europe-geodata/README.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-road-closures.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Румыния — геоданные и горные перевалы

Румыния — один из культовых регионов европейского оверлендинга: Трансфэгэрашан, Трансальпина, горные дороги Карпат. Инфраструктура данных развита слабо, но INSPIRE-порталы присутствуют.

## 1. Геопортал ANCPI (Кадастр и ГИС)

*   **URL:** [geoportal.ancpi.ro](https://geoportal.ancpi.ro/)
*   **Организация:** ANCPI — Национальное агентство кадастра и регистрации земель.
*   **Сервисы:** WMS, WMTS, WCS, WFS — стандарты OGC + ArcGIS REST API.
*   **Данные:** Кадастровые границы, топографические карты, ортофото.
*   **Соответствие:** INSPIRE-совместимый геопортал (директива ЕС).

## 2. Open Data Romania

*   **URL:** [data.gov.ro](https://data.gov.ro) — построен на CKAN.
*   **API:** `https://data.gov.ro/api/3/action/package_search` — поиск и загрузка датасетов.

## 3. Горные перевалы (Transfăgărășan / Transalpina)

⚠️ **Официального API статуса перевалов не существует.** Статус публикуется CNAIR (Национальная администрация дорожной инфраструктуры) в виде пресс-релизов.

*   **Transfăgărășan (DN7C):** Сезонный (обычно конец июня – октябрь). Ограничения: 30 км/ч, движение с 07:00 до 21:00.
*   **Transalpina (DN67C):** Сезонный. Ночное закрытие (21:00–07:00), ограничение по массе — 3.5 тонны.
*   **Мониторинг:** Сайт [cnair.ro](https://www.cnair.ro/) — ручная проверка; парсинг бюллетеней.
*   **Природные риски:** Медведи на дорогах — реальная опасность, упоминаемая в каждом официальном предупреждении.

## Применение

Для Румынии приложение будет работать на OSM + ANCPI-слоях. Статус перевалов придётся парсить из CNAIR-бюллетеней (или краудсорсить через пользователей).
