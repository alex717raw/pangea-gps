---
type: Research Evidence
title: "Кыргызстан — геоданные, Tunduk и горные перевалы"
description: "Источники геоданных, информации о состоянии дорог и платформы данных Кыргызской Республики."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/central-asia-geodata/kyrgyzstan-geodata"
source_path: "reference-library/external-reference/world-geodata/central-asia-geodata/kyrgyzstan-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:50:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:central-asia-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/central-asia-geodata/README.md"]
tags: ["research-evidence", "reference-library", "central-asia-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Кыргызстан — геоданные и горные перевалы

Кыргызстан — страна высоких гор (Тянь-Шань и Памиро-Алай), где более 90% территории находится на высоте свыше 1000 метров. Для оверлендинга ключевыми проблемами являются снежные заносы на перевалах, лавины и качество дорожного покрытия.

## 1. Платформа электронного правительства "Tunduk"

*   **Tunduk (Түндүк):** Национальная система электронного межведомственного взаимодействия (на базе эстонского X-Road).
*   **Специфика:** Это **не портал открытых данных** для широкой публики, а защищенная шина G2G / G2B. Интеграция возможна только для авторизованного бизнеса с использованием SOAP/REST через слой безопасности (Security Server).
*   **Открытые данные:** Для публичного доступа используется портал [data.gov.kg](https://data.gov.kg/), предоставляющий статистические и ведомственные датасеты в форматах JSON/XML.

## 2. Горные перевалы и состояние дорог

Самые важные узлы транспортной сети — перевалы Тёо-Ашуу (Too-Ashuu, 3150 м), Ала-Бель (Ala-Bel, 3175 м), Отмок (Otmok, 3326 м) и Долон (Dolon, 3030 м).
*   **Источники данных о статусе:** ❌ **API реального времени отсутствует.** Официальная информация публикуется Министерством транспорта и коммуникаций (пресс-релизы) или МЧС.
*   **Как получать данные:** В приложениях можно использовать парсинг RSS/новостей Минтранса или интегрировать погодные алерты (снег, лавинная опасность) по координатам перевалов.

## 3. Геоданные и картография

*   **Kyrgyz Data Cube (KDC):** Платформа (caiag.kg) для доступа к спутниковым данным и производным продуктам (состояние пастбищ, снеговой покров, мониторинг засухи). Доступно через сервисы WMS/WCS. Отличный инструмент для оценки проходимости грунтовок весной.
*   **OSM:** В горных регионах OpenStreetMap остаётся наиболее полным источником геометрии дорог и троп.
*   **HDX:** Гуманитарные данные, содержащие актуальные административные границы (ADM0-ADM2).

## Применение

Из-за отсутствия прямого API дорожных условий, архитектура приложения должна базироваться на:
1.  **Оффлайн-картах (OSM):** Связь в горах Тянь-Шаня нестабильна или отсутствует.
2.  **Погодных триггерах:** Использовать высотные погодные API (например, Open-Meteo) для точек горных перевалов. При прогнозе обильных снегопадов приложение должно помечать маршрут через перевал как "рискованный" или "вероятно закрытый".
