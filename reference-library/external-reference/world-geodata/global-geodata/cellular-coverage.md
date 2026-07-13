---
type: Research Evidence
title: "Карты сотового покрытия (Cellular Coverage Data)"
description: "Независимые B2D/открытые источники данных о зонах покрытия сотовых сетей."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/cellular-coverage"
source_path: "reference-library/external-reference/world-geodata/global-geodata/cellular-coverage.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:25:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/technology-options/ai-geo/offline-ai-routing.md"]
tags: ["research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Карты сотового покрытия (Cellular Coverage)

В контексте оверлендинга и автономных экспедиций, прогноз зон "мертвой" сети (off-grid) является критически важным для переключения логики приложения (сохранение карт, перестройка роутинга). Ниже представлены независимые, не конкурирующие гео-базы.

## 1. OpenCelliD
[OpenCelliD](https://opencellid.org) — крупнейшая в мире открытая краудсорсинговая база данных вышек сотовой связи и базовых станций.

*   **Тип:** Открытые данные (API и дампы CSV).
*   **Особенности:**
    *   Позволяет по координатам (или MCC/MNC) определять положение и характеристики вышек сотовой связи (LTE, 5G, GSM).
    *   На основе этих точек можно строить буферные полигоны покрытия и рендерить векторные слои зон без связи.
*   **Условия:** Бесплатно, но требует от разработчиков делиться краудсорс-данными (сбор локаций с устройств пользователей).

## 2. Ookla / FCC Broadband Data (США)
*   **Ookla Cell Maps API:** Коммерческий API (B2B), предоставляющий точные слои сетевого покрытия (HSPA, LTE, 5G), собранные с миллионов устройств.
*   **FCC Mobile Coverage Data (США):** Государственная открытая база данных полигонов сотового покрытия (в формате Shapefile / GeoJSON). Предоставляется операторами связи правительству США в обязательном порядке.

## Применение в архитектуре
Данные покрытия используются для рендеринга тайловых оверлеев на карту (зон связи) и для работы оффлайн-оркестратора маршрутов, предупреждающего пользователя о выезде из зоны покрытия сети.
