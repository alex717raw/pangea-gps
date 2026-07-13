---
type: Research Evidence
title: "Закрытия дорог и дорожные условия (Road Closures)"
description: "API и стандарты для получения данных о закрытиях и состоянии дорог."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-road-closures"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-road-closures.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:28:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/routing-navigation/README.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-mvum-roads.md"]
tags: ["research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Закрытия дорог и дорожные условия (Road Closures)

Многие грунтовые и лесные дороги сезонно закрываются (снег, распутица, пожары). Актуальные данные о закрытиях критически важны для оффлайн-маршрутизации.

## Государственные 511 API (США)

Каждый штат США управляет собственной системой 511 (Traveler Information System), часто с REST API.

*   **Данные:** Инциденты, закрытия, ремонтные работы, камеры, дорожные условия (снег, лёд).
*   **Примеры:** 511WI (Висконсин), 511NY (Нью-Йорк), WSDOT (Вашингтон), Caltrans (Калифорния).
*   **Проблема:** Каждый штат имеет свой формат (GeoJSON, ArcGIS, XML), что делает прямую интеграцию дорогой.

## Road511 (агрегатор)

[Road511](https://road511.com/) — B2D сервис, нормализующий данные от 65+ юрисдикций (США и Канада) в единый REST API.

## WZDx и Open511 (стандарты)

*   **WZDx (Work Zone Data Exchange):** Федеральный стандарт Минтранса США для обмена данными о рабочих зонах и закрытиях полос.
*   **Open511:** Открытый стандарт, используемый в Канаде (DriveBC) для формализации данных о дорожных событиях.

## Применение

Данные о закрытиях конвертируются в «barrier» сегменты для графа маршрутизации GraphHopper/OSRM. Пользователь получает предупреждение: «Дорога Forest Road 123 закрыта до 15 июня».
