---
type: Research Evidence
title: "Южная Африка — геоданные (Southern Africa Geodata)"
description: "Обзор развитых инфраструктур пространственных данных (NSDI), открытых порталов и состояния дорог в ЮАР, Намибии, Ботсване, Эсватини и Лесото."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/africa-geodata/southern-africa-geodata"
source_path: "reference-library/external-reference/world-geodata/africa-geodata/southern-africa-geodata.md"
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

# Южная Африка — геоданные

Регион Южной Африки (ЮАР, Намибия, Ботсвана, Эсватини, Лесото) обладает наиболее развитой картографической базой и инфраструктурой на континенте. Это главный центр коммерческого оверлендинга, где аренда оборудованных внедорожников 4x4 поставлена на поток.

## Инфраструктура пространственных данных (NSDI)

### 1. Южно-Африканская Республика (ЮАР) 🇿🇦
*   ЮАР обладает полностью сформированным кадастром и ГИС-инфраструктурой.
*   **CD: NGI (National Geo-spatial Information):** Официальный орган, предоставляющий топографические карты, DEM (цифровые модели рельефа) и аэроснимки.
*   **SASDI (South African Spatial Data Infrastructure):** Электронный каталог метаданных, через который можно найти практически любые правительственные слои.
*   Дорожный граф в OSM для ЮАР не уступает по точности европейским странам.

### 2. Намибия 🇳🇦
*   Намибия известна огромными пространствами гравийных дорог (сеть D- и C-дорог) и пустыней Намиб.
*   **Digital Namibia (NSDI Portal):** Координируется Статистическим агентством Намибии (NSA). Позволяет загружать официальные слои (административные границы, парки).
*   **Состояние дорог:** Roads Authority (RA) публикует карту дорог, но для оверлендеров критически важен тип гравия (гладкий или с жесткой "стиральной доской" - corrugation). Эта информация часто собирается только через краудсорс-приложения.

### 3. Ботсвана 🇧🇼
*   Главная логистическая проблема Ботсваны — национальные парки (Чобе, Мореми), где дороги проходят через глубокий песок (deep sand) или затапливаются в дельте Окаванго.
*   **Департамент геодезии и картографии (DSM):** Официальный орган. Открытых веб-порталов для скачивания сырых векторов мало, поэтому базой для навигации является OSM.
*   OSM содержит крайне важные теги `surface=sand` и `4wd_only=yes`, без которых машины вязнут в национальных парках.

### 4. Лесото 🇱🇸 и Эсватини 🇸🇿
*   Лесото — высокогорное королевство (Драконовы горы). **ReNOKA GIS Data Hub** предоставляет отличные тематические карты по землепользованию и экологии. Высотный профиль маршрутов обязателен.
*   Эсватини: базовые данные легко выкачиваются через NextGIS или HDX.

## Специфика маршрутизации
1.  **Пограничные переходы (Border Crossings):** При построении трансграничных маршрутов движок должен знать время работы пограничных пунктов, так как в Африке большинство границ закрывается на ночь. *(см. [Нюансы маршрутизации: Пограничные переходы](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#2-ветеринарные-заборы-vet-fences-и-пограничные-переходы))*
2.  **Ветеринарные заборы (Vet Fences):** В Ботсване и Намибии существуют ветеринарные кордоны, запрещающие провоз сырого мяса. Эти точки должны быть размечены на карте (тег `barrier=border_control`). *(см. [Нюансы маршрутизации: Ветеринарные заборы](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#2-ветеринарные-заборы-vet-fences-и-пограничные-переходы))*
