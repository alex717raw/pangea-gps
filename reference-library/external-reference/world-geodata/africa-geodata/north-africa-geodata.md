---
type: Research Evidence
title: "Северная Африка — геоданные (North Africa Geodata)"
description: "Обзор источников открытых данных, NSDI и дорожных сетей для Алжира, Египта, Ливии, Марокко, Судана, Туниса и Западной Сахары."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/africa-geodata/north-africa-geodata"
source_path: "reference-library/external-reference/world-geodata/africa-geodata/north-africa-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:africa-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/africa-geodata/README.md"]
tags: ["research-evidence", "reference-library", "africa-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Северная Африка — геоданные

Регион Северной Африки (Магриб и Сахель) включает огромные пространства пустыни Сахара. Здесь нет единого континентального хаба геоданных, а государственные инфраструктуры (NSDI) находятся на разных стадиях развития.

## Страны региона

### 1. Алжир 🇩🇿
Алжир обладает крупнейшей территорией в Африке, большая часть которой — пустыня. 
*   Официальные порталы ГИС закрыты для широкой публики из соображений безопасности.
*   **Источники для оверлендинга:** Данные о сахарских трассах (например, Транссахарское шоссе) берутся исключительно из **OpenStreetMap (OSM)** и спутниковых снимков. 

### 2. Египет 🇪🇬
*   **NSDI:** Египет активно развивает национальную инфраструктуру пространственных данных через CAPMAS (Центральное агентство по общественной мобилизации и статистике) и Military Survey Department, однако сырые векторные данные редко публикуются в открытом доступе.
*   Дорожная сеть вдоль Нила детализирована отлично, но пустынные маршруты (Белая пустыня, Синай) требуют краудсорс-треков.

### 3. Ливия 🇱🇾
*   Из-за сложной политической ситуации государственные открытые данные практически отсутствуют. 
*   **HDX (Humanitarian Data Exchange):** Является единственным надежным источником данных по Ливии, агрегирующим выгрузки дорожной сети OSM для гуманитарных миссий.

### 4. Марокко 🇲🇦 (и Западная Сахара)
Марокко — самая популярная страна Северной Африки для оверлендинга.
*   **Данные:** Высокая степень детализации в OSM, включая классификацию дорог (paved/unpaved) в горах Атласа.
*   **Africa GeoPortal:** Марокко активно представлено на платформе Esri Africa GeoPortal, где можно найти экологические и инфраструктурные датасеты.

### 5. Судан 🇸🇩
*   **Суданский центр геопространственных данных (Sudan Geospatial Data Center):** Участвует в международных инициативах, но доступ к данным нестабилен.
*   Для логистики применяются выгрузки HDX и gROADS.

### 6. Тунис 🇹🇳
*   Относительно развитая ГИС-инфраструктура. Министерство оборудования, жилищного строительства и территориального планирования публикует часть открытых данных.
*   Отличный гравийный и асфальтовый дорожный граф на юге страны (Сахара).

## Общие инструменты для региона
*   **Africa GeoPortal (Esri):** Лучший агрегатор официальных слоев и базовых карт.
*   **Humanitarian Data Exchange (HDX):** Надежный источник экспортов графа дорог для стран с кризисными ситуациями (Ливия, Судан).
*   **Спутниковая аналитика (AI):** Поскольку пески постоянно заметают пустынные дороги, использование радарных данных (Sentinel-1) или машинного обучения (как в инициативе "First Road Surface Type Dataset for 50 African Countries") критически важно для определения типа поверхности.
