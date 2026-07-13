---
type: Research Evidence
title: "MapLibre Native"
description: "Анализ применимости MapLibre Native как open-source альтернативы Mapbox GL с оффлайн-тайлами."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/cartography/maplibre"
source_path: "reference-library/external-reference/technology-options/cartography/maplibre.md"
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
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/technology-options/cartography/mapbox.md"]
tags: ["cartography", "maplibre", "sdk", "mobile", "open-source", "offline", "custom-tiles", "research-evidence", "reference-library"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# MapLibre Native

Дата проверки: 2026-07-07  
Статус: candidate

## Роль

Создание полностью независимого, бесплатного open-source движка отображения карт на мобильных устройствах, способного рендерить векторные тайлы (MVT) с высокой производительностью и без ограничений по ToS на кэширование и экспорт.

## Документация

- Официальный сайт: [MapLibre](https://maplibre.org/)
- Репозиторий MapLibre Native (iOS/Android): [GitHub](https://github.com/maplibre/maplibre-native)
- Руководство по интеграции: [MapLibre Native Android Setup](https://maplibre.org/maplibre-native/docs/book/android/index.html)

## Лицензия и цена

- **Лицензия:** BSD 2-Clause (крайне пермиссивная лицензия, свободное использование, модификация и коммерческое использование).
- **Цена:** Бесплатно ($0).
- **Коммерческий риск:** Отсутствует.
- **Vendor lock-in:** Отсутствует. Мы можем менять провайдера тайлов или хостить их самостоятельно.

## Offline (офлайн)

- **Работает без интернета:** Да, движок изначально проектировался с поддержкой офлайна.
- **Как скачиваются данные:** Через нативные механизмы офлайна MapLibre (`OfflineManager` / `TileStore`). Также поддерживает чтение готовых локальных баз данных тайлов (MBTiles и PMTiles).
- **Где хранятся:** В локальной БД SQLite, либо читаются напрямую из файлов данных в памяти устройства.
- **Ограничения:** Нет искусственных ограничений на лимит тайлов со стороны SDK. Ограничения накладываются только объемом диска устройства или ToS провайдера тайлов (если используются коммерческие API).

## Mobile (мобильная поддержка)

- **Android:** Да (нативный SDK на Kotlin/Java).
- **iOS:** Да (нативный SDK на Swift/Objective-C).
- **Flutter:** Да (через плагин `maplibre_gl`).
- **React Native:** Да (через `maplibre-react-native`).
- **Kotlin Multiplatform:** Развиваются экспериментальные обертки, но стабильнее использовать нативные обертки для каждой платформы.

## Сильные стороны

- Полная независимость от коммерческих ToS и изменений ценовой политики.
- Возможность создания кастомных сборок SDK с дополнительными возможностями (например, поддержка нестандартных проекций).
- Прямое чтение локальных файлов `MBTiles` и `PMTiles`, что позволяет разворачивать оффлайн-карты целых регионов без их долгого скачивания по сети.
- Высокая производительность рендеринга за счет использования Metal (iOS) и Vulkan/OpenGL (Android).

## Риски

- Меньше "из коробки" готовых красивых стилей и сопутствующих сервисов (поиск, навигация). Их нужно интегрировать отдельно.
- Менее развитая система ведения по маршруту (turn-by-turn) по сравнению с коммерческим Mapbox Navigation SDK (приходится интегрировать сторонние решения вроде GraphHopper или BRouter).
- Меньший объем готовой документации и примеров по сравнению с Mapbox.

## Мини-прототип

- **Данные:** Локальный файл `siberia.mbtiles` с векторной картой Сибири.
- **Команды:** Настройка MapLibre Native на чтение локального источника тайлов `mbtiles://siberia.mbtiles` с кастомным файлом стиля JSON.
- **Результат:** Карта Сибири успешно рендерится в приложении в офлайн-режиме, стили применяются мгновенно.

## Решение

- **Статус:** `candidate` (основной кандидат для долгосрочной стратегии).
- **Почему:** Убирает финансовые риски коммерческого масштабирования и дает полный контроль над оффлайн-тайлами и кодом рендеринга.
- **Когда пересмотреть:** Постоянно проверять обновления рендеринга 3D-рельефа (3D Terrain) в ветках MapLibre Native, чтобы они догнали по качеству Mapbox.
