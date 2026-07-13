---
type: Research Evidence
title: "Mapbox Maps SDK"
description: "Анализ применимости Mapbox Maps SDK для универсальной мобильной навигации, 3D-рендеринга и офлайн-карт."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/cartography/mapbox"
source_path: "reference-library/external-reference/technology-options/cartography/mapbox.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-13T00:00:00Z"
last_reviewed: "2026-07-13"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:cartography"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/technology-options/cartography/maplibre.md"]
tags: ["cartography", "mapbox", "sdk", "mobile", "terrain-rgb", "pricing", "research-evidence", "reference-library"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Mapbox Maps SDK

Дата проверки: 2026-07-07  
Статус: candidate

## Роль

Быстрый запуск универсального мобильного MVP GPSBOX с высококачественной 3D-картой и готовыми слоями Outdoors (для природы) и Satellite (спутник). Маршрутизация и ведение остаются собственными и не зависят от Navigation SDK (набора средств навигации) Mapbox.

## Документация

- Официальный сайт: [Mapbox](https://www.mapbox.com/)
- Mapbox Maps SDK для Android: [Docs](https://docs.mapbox.com/android/maps/guides/)
- Офлайн-карты на Android: [Offline Guides](https://docs.mapbox.com/android/maps/guides/offline/)
- Mapbox Navigation SDK: [Navigation Docs](https://docs.mapbox.com/android/navigation/guides/)

## Лицензия и цена

- **Лицензия:** Проприетарная.
- **Бесплатный лимит:** 
  - Mobile Maps SDK: до 25 000 MAU (Monthly Active Users) бесплатно.
  - Navigation SDK: до 3 000 бесплатных поездок в месяц.
- **Коммерческий риск:** При росте масштабов приложения цена растет экспоненциально. 
- **Vendor lock-in:** Высокий. Стили и навигационные сервисы жестко привязаны к инфраструктуре Mapbox.

## Offline (офлайн)

- **Работает без интернета:** Да, поддерживается оффлайн-кэширование тайлов.
- **Как скачиваются данные:** Через `OfflineManager` и `TileStore`. Можно скачивать предопределенные регионы (Bounding Box) в виде векторных тайлов и рельефа (Terrain-RGB).
- **Где хранятся:** В локальной базе данных SQLite на устройстве.
- **Ограничения:** Лимит на количество скачиваемых тайлов на одно устройство (по умолчанию 250 000 тайлов), жесткие правила ToS, запрещающие прямое копирование или экспорт скачанных баз данных тайлов для использования вне SDK.

## Mobile (мобильная поддержка)

- **Android:** Да (нативный SDK).
- **iOS:** Да (нативный SDK).
- **Flutter:** Да (через неофициальные плагины, например `flutter_mapbox_navigation` или официальный wrapper, если доступен).
- **React Native:** Да (официальный `RNMapbox`).
- **Kotlin Multiplatform:** Прямой поддержки нет, требуются нативные обертки.

## Сильные стороны

- Исключительное качество рендеринга 3D-рельефа и карт высот (Terrain-RGB).
- Отличные готовые слои спутниковых снимков (Mapbox Satellite) и карт для активного отдыха (Mapbox Outdoors).
- Готовое навигационное решение с поддержкой ведения по маршруту и голосовых подсказок (Navigation SDK), которое GPSBOX не использует.

## Риски

- Финансовые риски при масштабировании.
- Риск блокировки аккаунта при нарушении ToS (например, при попытке кэшировать спутниковые снимки в обход стандартного API).
- Ограниченный контроль над собственными правилами маршрутизации на стороне облака Mapbox; поэтому GPSBOX использует собственный движок.

## Мини-прототип

- **Данные:** Тестовый Bounding Box вокруг Алтая.
- **Команды:** Запуск тестового Android-приложения с интеграцией `TileStore` и скачиванием офлайн-региона.
- **Результат:** Карта отображается и зумится в авиарежиме, 3D-рельеф работает корректно.

## Решение

- **Статус:** `candidate` (кандидат для MVP).
- **Почему:** Позволяет сократить время разработки первой версии приложения в 3 раза, предоставляя готовый UI карт и навигации.
- **Когда пересмотреть:** При достижении 20 000 MAU или при необходимости внедрить полностью кастомный офлайн-роутинг по дорогам лесного фонда.
