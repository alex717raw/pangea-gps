---
type: Research Evidence
title: "Исландия — дорожные условия и F-roads (Vegagerðin)"
description: "API дорожных условий Исландии, включая сезонные горные F-дороги."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/iceland-roads"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/iceland-roads.md"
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
related_concepts: ["/reference-library/external-reference/world-geodata/north-america-geodata/usa-road-closures.md", "/reference-library/external-reference/world-geodata/europe-geodata/README.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Исландия — дорожные условия и F-roads

Исландская горная система F-дорог (F-roads) — культовые маршруты для оверлендинга. Однако они сезонны (конец июня – сентябрь), а проезд по закрытой F-дороге незаконен и аннулирует страховку.

## Vegagerðin (IRCA) — Дорожная администрация Исландии

*   **Портал данных:** [gagnaveita.vegagerdin.is](https://gagnaveita.vegagerdin.is) — основной хаб для структурированных данных о дорогах.
*   **Стандарт:** Данные транслируются по протоколу **DATEX II** (CEN 16157) — европейскому промышленному стандарту для дорожной телематики.
*   **Метод доступа:** HTTP GET (Snapshot PULL) и SOAP.
*   **Данные:** Статус каждой дороги (открыта / закрыта / трудная / непроходима), погодные условия на трассах, предупреждения.
*   **Визуальный портал:** [umferdin.is](https://umferdin.is) — для просмотра актуальной карты.

## apis.is (неофициальный JSON-слой)

Сообщество-проект, парсящий официальные данные Vegagerðin и отдающий их в простом JSON по REST. Подходит для прототипирования, но не для production-критичных решений.

## Применение

Перед запуском маршрута по хайлендам приложение запрашивает DATEX II feed и показывает пользователю актуальный статус каждого сегмента F-дороги. Закрытые сегменты автоматически блокируются в графе маршрутизации.
