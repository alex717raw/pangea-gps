---
type: Research Evidence
title: "Балканы и Юго-Восточная Европа — геоданные"
description: "Источники дорожных и геопространственных данных для Балканских стран."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/balkans-geodata"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/balkans-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:34:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:europe-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/global-geodata/openstreetmap.md", "/reference-library/external-reference/world-geodata/europe-geodata/README.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Балканы и Юго-Восточная Европа — геоданные

Балканы — один из самых интересных регионов для оверлендинга в Европе (Хорватия, Черногория, Албания, Северная Македония, Босния, Сербия, Косово), но инфраструктура открытых данных здесь значительно слабее, чем в Скандинавии или Альпах.

## 1. OpenStreetMap + Geofabrik (основной источник)

*   OSM является **единственным надёжным унифицированным** источником дорожных данных по всему региону Балкан.
*   Региональные экстракты: [download.geofabrik.de](https://download.geofabrik.de/) — файлы `.osm.pbf` по каждой стране.
*   Качество OSM на Балканах: неравномерное. Хорватия покрыта хорошо. Албания и Косово — с пробелами.

## 2. Национальные порталы (INSPIRE-совместимые)

*   **Хорватия:** Геопортал дорожных данных (INSPIRE WMS/WFS), гармонизирован с директивой ЕС.
*   **Сербия:** ГИС-портал «Путеви Србије» (Putevi Srbije) — геоданные государственных дорог с атрибутами трафика.
*   **Албания, Босния, Северная Македония:** Собственные геопорталы минимальны или отсутствуют. Основной ресурс — OSM и данные Humanitarian Data Exchange (HDX).

## 3. Время ожидания на границах

*   **BorderAlarm:** Сервис трекинга очередей на ключевых пограничных переходах (Хорватия–Сербия, Албания–Косово и др.). Полезен для расчёта ETA (estimated time of arrival) в маршрутизации.

## Применение

Для Балкан стратегия — максимально использовать OSM (и краудсорс вклад наших пользователей), дополняя INSPIRE-данными Хорватии и Сербии. Данные пограничных очередей интегрируются в расчёт времени маршрута.
