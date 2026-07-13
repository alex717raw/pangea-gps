---
type: Research Evidence
title: "Турция — геоданные, сейсмика и картография"
description: "Источники геоданных, сейсмической активности и картографии Турции."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/turkey-geodata"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/turkey-geodata.md"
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
related_concepts: ["/reference-library/external-reference/world-geodata/europe-geodata/README.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Турция — геоданные, сейсмика и картография

Турция — гигантская территория с горным рельефом (восточная Анатолия, Каппадокия, побережья). Для оверлендинга критически важны сейсмические данные: Турция лежит на одном из самых активных разломов мира.

## 1. HGM ATLAS API (Картография)

*   **URL:** [harita.gov.tr](https://www.harita.gov.tr)
*   **Организация:** HGM — Генеральная дирекция картографии.
*   **API:** JavaScript API (HGM ATLAS) для встраивания карт. Базовые карты, аэрофото, топографические слои.
*   **Геопортал:** [geoportal.harita.gov.tr](https://geoportal.harita.gov.tr) — каталог OGC WMS сервисов.

## 2. AFAD — Сейсмические данные

*   **URL:** [deprem.afad.gov.tr](https://deprem.afad.gov.tr)
*   **Организация:** AFAD — Управление по чрезвычайным ситуациям и стихийным бедствиям.
*   **Данные:** Магнитуда, глубина, координаты, время землетрясений в реальном времени.
*   **Формальный API:** Нет публичного REST API. Данные парсятся из веб-портала.
*   **FDSN:** Сеть AFAD совместима со стандартами FDSN (International Federation of Digital Seismograph Networks) для профессионального доступа.
*   **GitHub-обёртки:** Сообщество поддерживает неофициальные JSON API (искать: `AFAD earthquake API`).

## 3. KGM — Дорожные условия

*   **URL:** [kgm.gov.tr](https://www.kgm.gov.tr)
*   **Организация:** KGM — Генеральная дирекция автомобильных дорог.
*   **API:** ❌ Публичного API нет. Информация доступна через мобильное приложение «KGM Türkiye Trafik» и веб-портал.

## 4. Альтернативные источники

*   **TurkiyeAPI:** [api.turkiyeapi.dev](https://api.turkiyeapi.dev/) — open-source REST API с административными данными (провинции, районы, координаты, население).
*   **İBB Open Data:** [data.ibb.gov.tr](https://data.ibb.gov.tr/) — открытые данные Стамбула (трафик, транспорт, экология).

## Применение

Сейсмический слой AFAD отображается как предупредительный оверлей. При землетрясении M ≥ 4.0 в радиусе 50 км от маршрута пользователь получает push-уведомление. Карты используют HGM ATLAS как альтернативу MapTiler на территории Турции.
