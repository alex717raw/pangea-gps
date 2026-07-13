---
type: Research Evidence
title: "Аргентина — Рута 40 и дорожные данные DNV"
description: "Доступ к геоданным Аргентины, официальным открытым данным DNV и информации о дорожных условиях на Ruta 40."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/south-america-geodata/argentina-geodata"
source_path: "reference-library/external-reference/world-geodata/south-america-geodata/argentina-geodata.md"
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

# Аргентина — геоданные и Рута 40

Национальный маршрут 40 (Ruta 40) — самая длинная автомагистраль Аргентины (более 5000 км), проходящая параллельно Андам. Она включает в себя экстремальные перепады высот и длительные участки жесткой гравийки (ripio).

## 1. Официальные источники (DNV)

*   **Организация:** Dirección Nacional de Vialidad (DNV).
*   **Open Data Portal:** [datosabiertos.vialidad.gob.ar](https://datosabiertos.vialidad.gob.ar/) — официальный портал открытых данных.
*   **Форматы:** Данные доступны в виде JSON, CSV, а также ГИС-векторов (Shapefiles) для инфраструктуры.

## 2. Состояние дорог (Estado de Rutas)

*   **API:** ❌ Прямого высокочастотного REST API для перекрытий нет.
*   **Веб-портал:** Информация о транзитности (Estado de Rutas) доступна на официальном сайте DNV, где можно фильтровать статус по маршруту (например, RN 40) и провинции.
*   **Фрагментация:** Поскольку трасса огромна, часть ответственности лежит на провинциальных дирекциях. Для агрегации данных в приложении часто требуются парсеры официальных страниц или подключение краудсорсинга.

## 3. Картография и базовые сервисы

*   **API Georef:** Стандартный государственный API (`datos.gob.ar/series/api/georef`) для работы с административно-территориальным делением Аргентины.
*   **OpenStreetMap:** Наиболее надежный источник для маршрутизации. Содержит теги типа покрытия, которые критически важны для планирования времени прохождения гравийных участков Руты 40.
*   **Сообщества:** Проекты вроде *Ruta0* агрегируют статус трассы от самих водителей.

## Применение

Приложение для путешествий по Аргентине должно использовать официальные Shapefile от DNV для точного отображения километровых столбов (Milestones), но базироваться на оффлайн-графе OSM для навигации. Важным функционалом будет возможность пользователям помечать участки "ripio" (плохого грунта) для предупреждения других машин на маршруте.
