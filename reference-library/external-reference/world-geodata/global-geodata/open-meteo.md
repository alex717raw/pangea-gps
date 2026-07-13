---
type: Research Evidence
title: "Open-Meteo API"
description: "Анализ применимости Open-Meteo для получения бесплатных прогнозов погоды по точкам и вдоль трека."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/global-geodata/open-meteo"
source_path: "reference-library/external-reference/world-geodata/global-geodata/open-meteo.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:global-geodata"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/weather/README.md", "/reference-library/external-reference/world-geodata/global-geodata/other-weather-apis.md"]
tags: ["weather", "open-meteo", "api", "forecast", "free-limit", "flatbuffers", "research-evidence", "reference-library", "global-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Open-Meteo API

Дата проверки: 2026-07-07  
Статус: candidate

## Роль

Получение бесплатных, точных и глобальных погодных прогнозов (включая почасовой прогноз по маршруту) без необходимости авторизации по API-ключам для быстрого прототипирования.

## Документация

- Официальный сайт: [Open-Meteo](https://open-meteo.com/)
- Документация по API прогнозов: [Open-Meteo Forecast API](https://open-meteo.com/en/docs)
- GitHub-репозиторий (open-source ядро): [GitHub](https://github.com/open-meteo/open-meteo)

## Лицензия и цена

- **Лицензия:** Данные распространяются по лицензии CC-BY 4.0 (требуется атрибуция). Код самого сервера прогнозов — GPLv3.
- **Бесплатный лимит:** Бесплатно для некоммерческого использования (до 10 000 запросов в день).
- **Коммерческие тарифы:** Для коммерческих приложений доступен платный API (без ограничений и с SLA) по цене от $29/мес. Также можно хостить сервер самостоятельно (self-host) бесплатно.
- **Vendor lock-in:** Низкий. API использует стандартные форматы JSON, легко заменяется на другие погодные API.

## Offline (офлайн)

- **Работает без интернета:** Нет (требует сетевых запросов).
- **Стратегия для оффлайна:** 
  - Перед выходом на внедорожный маршрут приложение скачивает прогноз на 7-10 дней для ключевых путевых точек (POI) или вдоль линии трека.
  - Скачанные данные сохраняются в локальную базу данных SQLite на устройстве.
  - В пути приложение отображает сохраненный прогноз с указанием точного времени последнего обновления (age of data).

## Mobile (мобильная поддержка)

- **Использование:** Поддерживается любыми мобильными фреймворками (Flutter, Kotlin, Swift, React Native) через стандартные HTTP-клиенты. Доступны официальные Swift и Kotlin SDK для парсинга ответов (в формате FlatBuffers для сверхбыстрой десериализации).

## Сильные стороны

- **Сборка моделей:** Объединяет прогнозы лучших национальных метеослужб (ECMWF, NOAA GFS, DWD ICON, MeteoFrance AROME, GEM).
- Не требует API-ключей для тестов и разработки.
- Поддерживает получение исторических данных погоды (с 1940 года), что полезно для планирования сезонности путешествий.
- Высокая точность пространственного разрешения (модели локализованы по сеткам до 2 км).

## Риски

- Для коммерческого использования требуется платная подписка (хотя цены крайне демократичны по сравнению с конкурентами).
- Отсутствуют готовые погодные растровые тайлы (Precipitation Radar overlays) для карт (их нужно собирать из других источников).

## Мини-прототип

- **Данные:** Координаты Горно-Алтайска (51.95, 85.96).
- **Команды:** Запрос почасового прогноза температуры и осадков:
  `curl "https://api.open-meteo.com/v1/forecast?latitude=51.95&longitude=85.96&hourly=temperature_2m,precipitation"`
- **Результат:** Получен JSON-пакет с почасовым прогнозом на 7 дней.

## Решение

- **Статус:** `candidate` (основной источник прогнозов).
- **Почему:** Сочетание бесплатного старта, объединения лучших мировых моделей (ECMWF/DWD/NOAA) и высокой производительности через FlatBuffers делает Open-Meteo идеальным выбором.
- **Когда пересмотреть:** При необходимости масштабирования коммерческого API или при покупке официального SLA.
