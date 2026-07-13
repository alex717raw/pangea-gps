---
type: Research Evidence
title: "Качество воздуха и дым пожаров (Air Quality Data)"
description: "API для мониторинга качества воздуха (PM2.5, дым от лесных пожаров)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/air-quality-data"
source_path: "reference-library/external-reference/world-geodata/global-geodata/air-quality-data.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:28:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/weather/README.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-wildfire.md"]
tags: ["research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Качество воздуха и дым пожаров (Air Quality / Smoke)

Лесные пожары генерируют мелкодисперсные частицы (PM2.5), которые могут сделать пребывание на открытом воздухе опасным для здоровья даже на расстоянии сотен километров от очага. AQI (Air Quality Index) — критический фактор для планирования кемпинга.

## EPA AirNow API

[AirNow API](https://docs.airnowapi.org/) — бесплатный REST API от Агентства по охране окружающей среды США (EPA), предоставляющий данные о качестве воздуха в реальном времени.

*   **Данные:** PM2.5, PM10, озон (O₃) и общий индекс AQI.
*   **Покрытие:** Вся территория США и части Канады/Мексики.
*   **Эндпоинты:**
    *   По координатам (Lat/Lon) — текущие наблюдения.
    *   По ZIP-коду — текущие + прогноз на следующий день.
*   **Доступ:** Бесплатный API-ключ после регистрации.

## Fire and Smoke Map (расширенные данные)

[AirNow Fire and Smoke Map](https://www.airnow.gov/fires/) интегрирует официальные станции мониторинга и сеть низкостоимостных датчиков (PurpleAir), скорректированных по формуле EPA. Для автоматизации можно парсить фид этих данных.

## Применение

*   **Кемпинговый слой:** Если AQI > 100 (Unhealthy for Sensitive Groups), на карте точка кемпинга помечается предупреждением.
*   **Маршрутный фильтр:** Adventure scoring штрафует маршруты, проходящие через зоны задымления.
