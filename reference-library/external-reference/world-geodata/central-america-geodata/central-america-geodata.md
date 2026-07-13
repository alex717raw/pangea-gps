---
type: Research Evidence
title: "Центральная Америка — геоданные (CA-4 и границы)"
description: "Бюрократия на границах (CA-4), ночные перекрытия и навигация (Гватемала, Белиз, Гондурас, Сальвадор, Никарагуа, Коста-Рика)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/central-america-geodata/central-america-geodata"
source_path: "reference-library/external-reference/world-geodata/central-america-geodata/central-america-geodata.md"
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

# Центральная Америка (от Белиза до Коста-Рики)

Главная сложность региона — обилие стран на небольшой площади. Расстояние в 500 км может включать три пересечения государственных границ.

## 1. Бюрократия и соглашение CA-4

*   **CA-4 (Гватемала, Гондурас, Сальвадор, Никарагуа):** Это соглашение о едином туристическом пространстве (90 дней на все 4 страны), однако **это не таможенный союз**!
*   Оверлендерам всё равно приходится оформлять *Temporary Importation Permit (TIP)* на машину на каждой границе, что занимает часы.
*   Никарагуа имеет самую сложную границу, часто требующую предварительного онлайн-согласования въезда.

## 2. Границы и время работы

Маршрутизатор должен учитывать часы работы границ. *(см. [Нюансы маршрутизации: Пограничные переходы](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#2-ветеринарные-заборы-vet-fences-и-пограничные-переходы))*
*   Многие сухопутные границы (особенно в Гондурасе) закрываются на ночь (с 22:00 до 06:00).
*   Приложение должно блокировать построение маршрута через закрытую границу и рассчитывать ETA так, чтобы пользователь приезжал на пункт пропуска в первой половине дня.

## 3. Картография и вулканы

*   Базовый слой: **OpenStreetMap (OSM)** является основным источником для навигации.
*   Местный рельеф сильно подвержен вулканической активности (Гватемала, Коста-Рика) и сезонам дождей (оползни). Оффроуд-треки в джунглях могут быть смыты дождями, поэтому для маршрутизации по второстепенным дорогам критична интеграция краудсорсинговых отчетов (например, из iOverlander).
