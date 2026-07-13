---
type: Research Evidence
title: "Чили — Патагония, Карретера Аустраль и геоданные"
description: "Обзор источников ГИС-данных Чили, включая портал Minvu, MOP ArcGIS REST сервисы и навигацию по Carretera Austral."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/south-america-geodata/chile-patagonia-geodata"
source_path: "reference-library/external-reference/world-geodata/south-america-geodata/chile-patagonia-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:south-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/south-america-geodata/README.md"]
tags: ["research-evidence", "reference-library", "south-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Чили — Патагония и Карретера Аустраль

Чили — одно из топовых направлений для оверлендинга в мире, в первую очередь благодаря **Карретере Аустраль (Ruta 7)** в Патагонии и экстремальным условиям пустыни Атакама на севере.

## 1. Официальные геопорталы и открытые данные

*   **Geoportal Minvu:** Открытые геоданные Министерства жилья и градостроительства (Minvu). Доступны форматы GeoJSON, KML, CSV, а также потоки WMS/WFS.
*   **MOP (Ministerio de Obras Públicas):** Министерство общественных работ управляет дорожной инфраструктурой.
*   **API и ArcGIS:** Чили активно использует инфраструктуру Esri. Множество государственных данных (кадастр, статус строительных проектов) доступно через открытые конечные точки **ArcGIS REST Services** (например, `DOP/CATASTRO_DOP`).

## 2. Дорожные условия (Ruta 7)

*   **Carretera Austral (Ruta 7):** Это трасса протяженностью более 1200 км, которая находится в состоянии перманентной реконструкции (перевод из грунта в асфальт).
*   **Статус дорог в реальном времени:** ❌ Единого публичного API реального времени (в стиле 511) нет. Статус паромов и перекрытий дорог обычно публикует Министерство транспорта (MTT) в соцсетях.
*   **Альтернативы:** Для актуальной информации о типе покрытия разработчики приложений полагаются на теги `surface` в OpenStreetMap (OSM), которые обновляются сообществом по мере завершения асфальтирования участков.

## 3. Картография для оверлендинга

*   **OpenStreetMap (OSM):** Стандарт де-факто для Патагонии. Доступен через экспорты Geofabrik.
*   **Специфика:** Важно наличие в навигационной базе точек паромных переправ (ferry routes), так как Карретера Аустраль разорвана фьордами, и маршрутизация невозможна без учета расписания паромов.

## Применение

Интеграция Чили в оверлендинг-приложение требует надежного оффлайн-графа OSM, умения движка маршрутизации (GraphHopper/OSRM) обрабатывать паромные переправы как узкие горлышки *(см. [Нюансы маршрутизации: Паромы](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#5-паромы-ferries--barcazas-как-узкое-горлышко))*, и поддержки погодных алертов, так как в Патагонии часто случаются обвалы и наводнения из-за обильных осадков *(см. [Нюансы маршрутизации: Сезонные перекрытия](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#4-сезонные-перекрытия-flash-floods--winter-closures))*.
