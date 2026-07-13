---
type: Research Evidence
title: "Коммерческие аналоги картографических платформ"
description: "Сравнение MapTiler, Stadia Maps, HERE, TomTom и ArcGIS SDK для оверлендинга."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/cartography/maptiler-stadia-commercial"
source_path: "reference-library/external-reference/technology-options/cartography/maptiler-stadia-commercial.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:cartography"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md"]
tags: ["cartography", "maptiler", "stadia", "here", "tomtom", "arcgis", "commercial-sdk", "research-evidence", "reference-library"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Коммерческие аналоги картографических платформ (MapTiler, Stadia, HERE, TomTom, ArcGIS)

Дата проверки: 2026-07-07  
Статус: benchmark

## 1. MapTiler (Candidate)

- **Роль:** Основная альтернатива Mapbox для создания собственных карт и спутниковых подложек с возможностью self-hosting.
- **Документация:** [MapTiler Cloud API](https://docs.maptiler.com/cloud/)
- **Лицензия и цены:** Коммерческая (Freemium: до 100 000 бесплатных запросов к тайлам в месяц, далее pay-as-you-go). Позволяет выкупать готовые наборы данных (векторные карты, спутник) для локального развертывания на своих серверах (MapTiler Server).
- **Офлайн:** Да, поддерживает загрузку оффлайн-тайлов, совместимых с MapLibre.
- **Сильные стороны:** Мягкие условия лицензирования по сравнению с Mapbox; отличный спутниковый слой (MapTiler Satellite); поддержка Docker-контейнеров для развертывания карт на собственных серверах.

---

## 2. Stadia Maps (Benchmark)

- **Роль:** Облачный хостинг векторных и растровых тайлов для онлайн-режимов.
- **Документация:** [Stadia Maps Docs](https://docs.stadiamaps.com/)
- **Лицензия и цены:** Коммерческая (отсутствует бесплатный коммерческий лимит, цены начинаются от $20/мес за 250 000 тайлов).
- **Офлайн:** Ограничено условиями подписки.
- **Сильные стороны:** Отличная поддержка MapLibre-совместимых стилей и стабильное CDN-покрытие по миру.

---

## 3. Esri ArcGIS Maps SDK (Candidate)

- **Роль:** Вариант для сложных внедорожных экспедиций и полевых работ, требующих интеграции государственных геоданных.
- **Документация:** [ArcGIS Location Platform](https://location.arcgis.com/)
- **Лицензия и цены:** Коммерческая (Freemium: 2 млн бесплатных тайлов базовой карты в месяц, затем платно). Лицензии на оффлайн-аналитику и ГИС-функции продаются отдельно.
- **Офлайн:** Превосходно. Изначально разрабатывался для полевых исследований. Поддерживает сложные офлайн-пакеты (VTPK, MMPK), синхронизацию слоев ГИС.
- **Сильные стороны:** Глубокая интеграция с государственными базами данных (USGS, BLM, лесные хозяйства); мощнейшие инструменты пространственного анализа; поддержка CarPlay и Android Auto.

---

## 4. HERE SDK & TomTom SDK (Benchmark)

- **Роль:** Профессиональная навигация на асфальтированных дорогах и в автомобильных мультимедиа-системах.
- **Документация:** [HERE SDK Docs](https://docs.here.com/here-sdk/), [TomTom Developer](https://developer.tomtom.com/)
- **Лицензия и цены:** Коммерческие. Лицензирование по транзакциям или по количеству активных пользователей. Высокая стоимость интеграции.
- **Офлайн:** Отлично. Имеют собственные движки сжатия и хранения офлайн-карт для пошаговой навигации.
- **Сильные стороны:** Лидеры в дорожном трафике, автонавигации, поиске адресов и построении оптимальных маршрутов для грузовиков/легковых авто.
- **Риски:** Практически полностью отсутствует поддержка грунтовых дорог, троп и дикого бездорожья (off-road).

---

## Сводное сравнение коммерческих альтернатив

| Платформа | Офлайн-качество | Подходит для Off-road | Self-Hosting | Навигационный фокус |
| :--- | :--- | :--- | :--- | :--- |
| **MapTiler** | Отлично (MapLibre-совм.) | Да (на базе OSM) | **Да** (MapTiler Server) | Базовый рендеринг |
| **Stadia Maps** | Среднее | Да (на базе OSM) | Нет | Нет |
| **ArcGIS SDK** | **Великолепно** | **Да** (ГИС слои) | Нет | Профессиональный / ГИС |
| **HERE / TomTom**| Отлично | Нет | Нет | **Автомобильный / Трафик** |
