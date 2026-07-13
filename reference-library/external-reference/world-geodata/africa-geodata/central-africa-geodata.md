---
type: Research Evidence
title: "Центральная Африка — геоданные (Central Africa Geodata)"
description: "Обзор ГИС-порталов, инфраструктурных данных (GRID3, CARPE) и состояния дорожных сетей в Центральной Африке (ДРК, Ангола, Камерун)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/africa-geodata/central-africa-geodata"
source_path: "reference-library/external-reference/world-geodata/africa-geodata/central-africa-geodata.md"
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

# Центральная Африка — геоданные

Центральная Африка (Ангола, Камерун, ЦАР, Чад, Республика Конго, ДРК, Экваториальная Гвинея, Габон, Сан-Томе и Принсипи) — один из самых труднопроходимых регионов мира. Единого хаба NSDI здесь нет. Основные препятствия: бассейн реки Конго, густые экваториальные джунгли, разрушенная или отсутствующая инфраструктура (ДРК) и минные поля (Ангола).

## Ключевые источники геоданных

### 1. Демократическая Республика Конго (ДРК) 🇨🇩
*   Транзит через ДРК часто невозможен в сезон дождей (сентябрь-май), так как дороги превращаются в непроходимые грязевые траншеи.
*   **GRID3 (Geo-Referenced Infrastructure and Demographic Data for Development):** Относительно точный и регулярно обновляемый источник инфраструктурных данных для ДРК.
*   **WFP / Logistics Cluster:** Всемирная продовольственная программа ведет мониторинг "физической проходимости" (Physical Access Constraints) дорог ДРК. Эти данные публикуются на HDX и крайне важны для логистики оверлендеров.

### 2. Бассейн Конго (CARPE)
*   **CARPE Open Data Portal:** Программа USAID по окружающей среде Центральной Африки предоставляет обширные ГИС-слои (леса, дороги лесозаготовителей, охраняемые территории) для Камеруна, Габона, Конго и ДРК.
*   **Дороги лесорубов:** В Габоне и Конго многие грунтовые трассы — это временные дороги лесозаготовительных компаний. Они есть на спутниковых снимках, но могут быть перекрыты шлагбаумами или зарасти джунглями за пару сезонов. Карты CARPE помогают отслеживать их актуальность. *(см. [Нюансы маршрутизации: Лесовозные дороги](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#6-лесовозные-дороги-и-лесные-заповедники-forest-reserves))*

### 3. Ангола 🇦🇴
*   Ангола обладает огромной территорией и восстанавливающейся после войны инфраструктурой.
*   Основная проблема для оверлендеров за пределами основных трасс — неразорвавшиеся мины. *(см. [Нюансы маршрутизации: Минные поля](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#3-минные-поля-minefields-и-зоны-конфликтов))*
*   **HALO Trust / HDX:** В открытых источниках (HDX) можно найти примерные карты разминированных территорий, однако езда по "срезкам" (off-track) в определенных провинциях Анголы смертельно опасна. Доверять можно только официальным, проверенным OSM-графам.

## Рекомендации для навигации
1.  **Спутниковая база (Basemaps):** Карты Google или Mapbox в джунглях ДРК или Камеруна часто устарели на 5-10 лет. OSM (благодаря гуманитарным миссиям HOT) имеет лучшее покрытие удаленных деревень и троп.
2.  **Речные переправы:** Большинство мостов через притоки Конго разрушены. В OSM необходимо критически проверять теги `ford=yes` (брод) и паромные переправы `route=ferry`, без которых маршрутизация невозможна.
