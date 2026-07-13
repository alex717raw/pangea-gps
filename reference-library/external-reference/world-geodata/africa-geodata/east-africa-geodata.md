---
type: Research Evidence
title: "Восточная Африка — геоданные (East Africa Geodata)"
description: "Обзор открытых геоданных, NSDI и состояния дорожных сетей в Восточной Африке (Кения, Танзания, Уганда, Руанда, Эфиопия)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/africa-geodata/east-africa-geodata"
source_path: "reference-library/external-reference/world-geodata/africa-geodata/east-africa-geodata.md"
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

# Восточная Африка — геоданные

Восточная Африка является одним из самых популярных регионов для сафари и оверлендинга (Серенгети, Масаи-Мара, Великая рифтовая долина). Уровень цифровизации геоданных здесь один из самых высоких на континенте.

## Ключевые страны и инфраструктура

### 1. Кения 🇰🇪
*   Кения — технологический лидер региона (Silicon Savannah).
*   **Kenya Roads Board (KRB) Map Portal:** Предоставляет инвентаризацию дорог и данные об их состоянии на основе национальных опросов.
*   Множество слоев доступно через публичные порталы ArcGIS (например, "Kenya Roads Network", где дороги классифицированы по типу покрытия).

### 2. Руанда 🇷🇼
*   **Rwanda GeoPortal / geodata.rw:** Руанда имеет отлично структурированный портал открытых пространственных данных, охватывающий как национальную сеть автомагистралей, так и районные (грунтовые) дороги. Страна активно применяет ГИС на государственном уровне.

### 3. Эфиопия 🇪🇹
*   **Ethio-NSDI:** Управляется Институтом космической науки и геопространственных данных (SSGI).
*   Эфиопия активно развивает портал (`geoportal.ssgi.gov.et`) для публикации данных об инфраструктуре, хотя транспортная сеть в горах и на границе с Сомали остается малоизученной в официальных источниках.

### 4. Танзания 🇹🇿 и Уганда 🇺🇬
*   В Танзании оцифровку ГИС-данных ведет Национальное бюро статистики (NBS), однако единого портала для скачивания сырых векторов пока нет. Оверлендеры используют OSM.
*   Уганда располагает порталами **Pearl Geo Portal** и данными Управления национальных дорог (UNRA).

## Региональные порталы и особенности маршрутизации

1.  **RCMRD Open Data Site:** Региональный центр картографирования ресурсов для развития (RCMRD) — важнейший хаб, базирующийся в Кении. Он предоставляет спутниковые снимки, классификацию земель и графы маршрутизации для стран Восточной и Южной Африки.
2.  **Национальные парки:** В Кении и Танзании маршрутизация внутри национальных парков (например, Серенгети) строго регламентирована. OSM содержит подробные треки для гейм-драйвов, но приложение должно учитывать "ворота парка" (Park Gates) и часы их работы, так как ночевка вне кемпингов запрещена.
3.  **Высотность:** Эфиопское нагорье (до 4500 м) и горы Кении требуют использования DEM-моделей (Цифровых моделей рельефа) для расчетов уклонов, которые после дождей становятся скользкими и непроходимыми.
