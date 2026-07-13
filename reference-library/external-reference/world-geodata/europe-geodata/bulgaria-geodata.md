---
type: Research Evidence
title: "Болгария — геоданные, дорожные условия и кадастр"
description: "Источники геоданных, кадастра и дорожных условий Болгарии."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/bulgaria-geodata"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/bulgaria-geodata.md"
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
related_concepts: ["/reference-library/external-reference/world-geodata/europe-geodata/README.md", "/reference-library/external-reference/world-geodata/europe-geodata/balkans-geodata.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Болгария — геоданные, дорожные условия и кадастр

Болгария — единственная страна Балкан с полноценной системой дорожного мониторинга (LIMA) и развитым INSPIRE-порталом.

## 1. KAIS Portal (Кадастр)

*   **URL:** [kais.cadastre.bg](https://kais.cadastre.bg/)
*   **Организация:** AGKK — Агентство геодезии, картографии и кадастра.
*   **Сервисы:** WMS/WFS для кадастровых парцелей, INSPIRE-совместимые.
*   **Данные:** Кадастровые границы, специализированные карты.

## 2. LIMA — дорожные условия в реальном времени

*   **URL:** [lima.api.bg](https://lima.api.bg/)
*   **Организация:** Агентство «Пътна инфраструктура» (Road Infrastructure Agency).
*   **Данные:** Актуальные закрытия, ремонтные работы, ограничения, дорожные условия.
*   **Примечание:** Это наиболее структурированный источник дорожной информации на Балканах.

## 3. BG TOLL (Open Data — трафик)

*   **URL:** [bgtoll.bg](https://www.bgtoll.bg/)
*   **Данные:** Исторические данные о транспортном потоке (псевдонимизированные). CSV-формат.
*   **Применение:** Анализ загруженности дорог для оптимизации маршрутов.

## 4. Лесные данные (IAG)

*   **Организация:** Исполнительная лесная агенция (iag.bg).
*   **Данные:** Лесной кадастр, охраняемые территории.
*   **Инструменты:** [gorata.bg](https://gorata.bg/) — интерактивный Лесной Атлас Болгарии (от WWF Bulgaria).

## 5. INSPIRE / BSDI

*   **URL:** [inspire.bg](https://inspire.bg/) — Болгарская инфраструктура пространственных данных.
*   **Стандарты:** WMS/WFS, ISO 19115 метаданные.

## Применение

Болгария — лучше всех подготовлена на Балканах для интеграции дорожных данных. LIMA позволяет получать закрытия и условия дорог, а KAIS — кадастровые данные для отображения земельных слоёв.
