---
type: Research Evidence
title: "Малайзия (и Борнео) — геоданные (Malaysia Geodata)"
description: "Обзор MyGDI, открытых данных, а также специфика маршрутов в Сабахе и Сараваке (Borneo Safari)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/se-asia-geodata/malaysia-geodata"
source_path: "reference-library/external-reference/world-geodata/se-asia-geodata/malaysia-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:se-asia-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/se-asia-geodata/README.md"]
tags: ["research-evidence", "reference-library", "se-asia-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Малайзия — геоданные и 4x4

Малайзия разделена на две принципиально разные части: полуостровную Малайзию (с отличными асфальтированными дорогами) и Восточную Малайзию на острове Борнео (штаты Сабах и Саравак), которая является меккой хардкорного оффроуда.

## 1. Официальная ГИС-инфраструктура (MyGDI)

*   **MyGDI (Malaysia Geospatial Data Infrastructure):** Национальный портал пространственных метаданных (mygeoportal.gov.my). Позволяет находить датасеты от различных ведомств.
*   **Ограничения:** Многие детализированные топографические карты и лесные кадастры требуют официального запроса или являются платными/закрытыми для нерезидентов и негосударственных проектов.
*   **Региональные узлы:** Сабах имеет свой **Sabah Geo Hub**, а Саравак — базу данных **State Geomatics Centre**. Однако сырые векторные графы дорог для свободного скачивания там представлены слабо.

## 2. Борнео (Сабах и Саравак) — Специфика оверлендинга

Восточная Малайзия знаменита экстремальными условиями для 4x4:
*   **Logging Roads (Лесовозные дороги):** Основная сеть путей в джунглях Борнео — это старые лесовозные просеки. Они размываются дождями (monsoon season) и покрываются глубокой грязью. *(см. [Нюансы маршрутизации: Лесовозные дороги](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#6-лесовозные-дороги-и-лесные-заповедники-forest-reserves))*
*   **Borneo Safari:** Ежегодное международное соревнование, треки которого формируют базу данных "проходимых" маршрутов Сабаха. На картах они не отмечены, данные передаются через GPX-треки экспедиционных сообществ.
*   **Hutanwatch:** Полезный открытый ресурс, который картографирует границы лесных заповедников (Forest Reserves). Для навигатора важно понимать, где трек заходит в заповедную зону, так как въезд туда без разрешения Лесного департамента (Forestry Department) нелегален. *(см. [Нюансы маршрутизации: Лесные заповедники](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#6-лесовозные-дороги-и-лесные-заповедники-forest-reserves))*

## 3. Выводы для архитектуры
*   Официальные карты полуостровной Малайзии точны, но для джунглей Борнео они бесполезны.
*   Базой для навигации является OpenStreetMap, при этом необходимо накладывать геозоны из Hutanwatch, чтобы предупреждать пользователя о въезде в Forest Reserve.
