---
type: Research Evidence
title: "ОАЭ — геоданные, пески и метеорология"
description: "Источники геоданных, пространственных сервисов и погодных предупреждений ОАЭ."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/middle-east-geodata/uae-geodata"
source_path: "reference-library/external-reference/world-geodata/middle-east-geodata/uae-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:44:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:middle-east-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/middle-east-geodata/README.md", "/reference-library/external-reference/world-geodata/middle-east-geodata/oman-geodata.md"]
tags: ["research-evidence", "reference-library", "middle-east-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# ОАЭ — геоданные, пески и метеорология

ОАЭ — высокотехнологичная страна с развитой инфраструктурой открытых данных и политикой «API-First». Основная оверлендинг-территория: пустыня Лива, горы Хаджар (Рас-Аль-Хайма), дюнный коридор Аль-Айн – Ливийские пески.

## 1. Bayanat (Национальный портал данных)

*   **URL:** [bayanat.ae](https://bayanat.ae)
*   **Данные:** Геопространственные датасеты (секция «Geo-Data»), демография, экономика, транспорт.
*   **API:** Функциональные REST API для разработчиков (документация на портале).
*   **Доступ:** Требует регистрации.

## 2. FGIC (Federal Geographic Information Center)

*   **URL:** [fgic.gov.ae](https://fgic.gov.ae)
*   **Назначение:** Федеральный центр географической информации, управляет национальной SDI (Spatial Data Infrastructure).
*   **1Map:** Национальная геопространственная платформа с ИИ-дашбордами. Интерактивные карты, статистика.
*   **Union Atlas:** Интерактивный атлас с геостатистическими данными.

## 3. Эмиратские порталы

### Абу-Даби (AD-SDI)

*   **Портал:** [data.abudhabi](https://data.abudhabi) — открытые данные.
*   **Инфраструктура:** ArcGIS-платформа, REST/SOAP API.
*   **Данные:** Землепользование, инфраструктура, экология.

### Дубай

*   **Dubai Pulse:** Основная цифровая платформа Дубая — открытые данные.
*   **Makani API:** API для геолокации и поиска объектов недвижимости.
*   **iPaaS Developer Portal:** API земельного реестра и транспорта.

## 4. UAE API Marketplace

*   **URL:** [api.gov.ae](https://api.gov.ae) (через UAE PASS).
*   **Назначение:** Единый каталог государственных API (федеральные ведомства).
*   **Доступ:** OAuth через UAE PASS; для коммерческих проектов может потребоваться MoU.

## 5. Метеорология (NCM)

*   **Организация:** National Center of Meteorology.
*   **URL:** [ncm.ae](https://www.ncm.ae)
*   **Данные:** Прогнозы, предупреждения о пыльных бурях (Shamal), экстремальной жаре, низкой видимости.
*   **API:** NCM API v2.0 — требует регистрацию (институциональный доступ).
*   **Альтернативы:**
    *   **OpenWeather One Call 4.0** — передаёт алерты NCM через стандартный REST.
    *   **Weatherbit Severe Weather API** — агрегация национальных предупреждений.

## 6. Оффроуд-данные

*   **OSM + Geofabrik:** Дорожная сеть, включая грунтовые дороги.
*   **Краудсорс:** Сообщество Carnity.com, GPS-треки от гайдбуков (UAE Off-Road, Desert Diva).
*   **Примечание:** Дюнные треки быстро устаревают из-за движения песков. Актуальность данных критически важна.

## Применение

ОАЭ — единственная страна региона с государственным API-маркетплейсом. Интеграция Bayanat + NCM позволяет отображать пыльные бури на карте и рассчитывать «тепловой стресс» (Heat Index) для планирования времени выезда. Предупреждения о Shamal с видимостью < 500 м автоматически блокируют пустынные маршруты.
