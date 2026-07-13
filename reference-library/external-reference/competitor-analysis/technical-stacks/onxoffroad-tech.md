---
type: Research Evidence
title: "onX Offroad: Анализ технологий и возможностей"
description: "Технологический анализ onX Offroad, включая управление кадастровыми слоями и поддержку CarPlay."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/competitor-analysis/technical-stacks/onxoffroad-tech"
source_path: "reference-library/external-reference/competitor-analysis/technical-stacks/onxoffroad-tech.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:competitive-architecture"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/competitor-analysis/technical-stacks/competitor-tech-analysis.md"]
tags: ["competitors", "onx-offroad", "land-ownership", "mvum", "carplay", "mapbox-sdk", "research-evidence", "reference-library", "competitive-architecture"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Анализ конкурента: onX Offroad

Дата проверки: 2026-07-07  
Статус: benchmark

## Роль и рыночное позиционирование

Основное оверлендинговое и внедорожное навигационное приложение на рынке США. Фокусируется на обеспечении легального проезда по общественным землям (public lands) и информировании о границах частной собственности (private property boundaries).

## Вероятный технологический стек (Inference)

- **Картографический движок:** Собственный высокопроизводительный 2D/3D рендерер на базе коммерческих GIS-библиотек (активно используют технологии ArcGIS/Esri и Mapbox-совместимые векторные тайлы).
- **Спутниковые снимки:** Плотная интеграция с Planet (для получения свежих снимков изменений дорог) и Maxar (высокое разрешение).
- **Пользовательские интерфейсы:** CarPlay и Android Auto (основной сценарий использования во время движения в кабине внедорожника).
- **Синхронизация:** Облачный бэкенд на базе AWS для бесшовной синхронизации треков и точек между веб-версией (настольный планировщик) и мобильным приложением.

## Базы данных и слои (Confirmed)

onX Offroad не собирает все данные автоматически. Их сила — в агрегации и ручной проверке:
1. **Кадастровые границы участков (Parcels):** Лицензируют данные у коммерческих кадастровых агрегаторов (например, Regrid, LightBox) для показа владельцев частной земли.
2. **Государственные дороги и тропы:** Интеграция слоев лесной службы США (USFS Roads & Trails), бюро по управлению землями (BLM), национальных парков (NPS).
3. **MVUM (Motor Vehicle Use Map):** Специализированные карты лесной службы США, определяющие легальность проезда для квадроциклов, мотоциклов и внедорожников в разные сезоны.
4. **Собственная база проверенных маршрутов (Guided Trails):** Более 650 000 миль дорог, проверенных штатными картографами (с описанием сложности, препятствий и лучшими сезонами проезда).

## Сильные стороны для изучения

- **Кадастровый слой (Private Land):** Позволяет путешественникам избегать конфликтов с землевладельцами и находить легальные места для дикого кемпинга (dispersed camping).
- **Удобство CarPlay/Android Auto:** Отличная адаптация интерфейса под автомобильный экран.
- **Двухэтапный UX:** Планирование на большом экране компьютера (Web Planner) -> Автоматическая синхронизация -> Навигация с планшета/телефона в машине в офлайне.

## Риски для нашей стратегии

- onX имеет гигантский бюджет на ручную валидацию дорог и лицензирование кадастров (только в США).
- Нам сложно конкурировать с ними "в лоб" на территории США по точности частных границ без больших инвестиций.
- *Решение:* Наш фокус на кроссплатформенном оффлайне, лучшей погодной интеграции (чего нет у onX) и глобальном рынке (onX сильно сфокусирован на Северной Америке).
