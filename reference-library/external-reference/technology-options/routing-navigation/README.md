---
type: Research Evidence
title: "Маршрутизация и навигация"
description: "Обзор движков маршрутизации, источников дорожной обстановки и принципов построения приключенческих маршрутов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/routing-navigation/README"
source_path: "reference-library/external-reference/technology-options/routing-navigation/README.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-12T00:00:00Z"
last_reviewed: "2026-07-12"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:routing-navigation", "tomtom-traffic-api-docs", "here-traffic-api-v7-docs"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/ai-geo/routing-engines.md", "/reference-library/external-reference/technology-options/ai-geo/adventure-scoring.md", "/reference-library/external-reference/domain-data-catalog/specific-poi/README.md", "/reference-library/external-reference/technology-options/routing-navigation/tomtom-traffic-api.md", "/reference-library/external-reference/technology-options/routing-navigation/here-traffic-api.md"]
tags: ["routing", "navigation", "graphhopper", "brouter", "osrm", "traffic", "adventure-scoring", "research-evidence", "reference-library", "routing-navigation"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Маршрутизация и навигация

Наша задача отличается от обычного routing (маршрутизации): нужен не только быстрый путь, а adventure route (приключенческий маршрут) с красотой, сложностью, погодой и безопасностью.

## Движки

| Движок | Документация | Сильные стороны | Риск |
|---|---|---|---|
| GraphHopper | [GitHub](https://github.com/graphhopper/graphhopper) | Java, OSM, mobile navigation, custom models (настраиваемые модели), road attributes (атрибуты дороги). | Надо тестировать офлайн на Android и кастомные веса для off-road. |
| OSRM | [Project](https://project-osrm.org/), [API](https://project-osrm.org/docs/) | Очень быстрый C++ движок, профили Lua. | Больше про fastest/shortest (быстрее/короче), меньше про сложный scenic scoring. |
| BRouter | [Site](https://brouter.de/brouter/), [GitHub](https://github.com/abrensch/brouter) | Настраиваемые офлайн-профили, Android, учет высот. | Исторически силен в bike/hike, надо проверять car/off-road. |
| Mapbox Navigation | [Docs](https://docs.mapbox.com/android/navigation/guides/) | Готовый mobile navigation SDK, Mapbox ecosystem (экосистема). | Vendor lock-in (зависимость от поставщика), цена, ограничения кастомизации. |
| HERE/TomTom | [HERE](https://www.here.com/platform/here-sdk), [TomTom](https://developer.tomtom.com/documentation) | Автомобильный уровень, офлайн-карты/навигация. | Коммерческая лицензия и неочевидная пригодность для бездорожья; дорожные данные исследованы отдельно ниже. |

## Дорожная обстановка для собственного роутинга

Карточки исследования:

- [TomTom Traffic API](tomtom-traffic-api.md)
- [HERE Traffic API v7](here-traffic-api.md)

Оба источника являются внешними коммерческими данными. Они не выбраны как зависимость и не меняют архитектурный контракт.

| Критерий | TomTom | HERE |
|---|---|---|
| Быстрый прототип | Один ближайший сегмент по точке; инциденты по области | Поток и инциденты сразу по коридору маршрута |
| Числовые данные | Текущая/свободная скорость и время, достоверность, перекрытие | Текущая/свободная скорость, загруженность, достоверность, проходимость |
| Привязка к нашему графу | OpenLR; геометрия сдвинута для визуализации | OpenLR, геометрия или внутренние сегменты HERE |
| Массовая серверная выдача | Отдельный `Intermediate Traffic API` | Основной API принимает область, коридор или список сегментов |
| Свежесть | Поток и инциденты обновляются каждую минуту | Поток — каждую минуту, инциденты — каждые две минуты |
| Публичная цена | Есть бесплатные квоты; промышленный поток по отдельному доступу | Точная цена и квота Traffic API публично не указаны |
| Офлайн | Текущие данные недоступны; права кэширования уточнять | Предварительное хранение только по заголовкам и договору |
| Слабейшее звено | Масштаб запросов и договор на серверный поток | Цена, кэширование и производные данные |

### Недоминируемые варианты

- HERE — наиболее прямой вариант для проверки дорожной обстановки вдоль уже рассчитанного маршрута.
- TomTom `Intermediate Traffic API` — отдельный вариант массового серверного потока для постоянного обновления графа.
- TomTom `Flow Segment Data` — только дешёвый способ проверить качество отдельных сегментов, не промышленная схема.

Выбор поставщика запрещено фиксировать до одинакового прототипа на реальных данных и юридической проверки хранения производных скоростей рядом с графом OSM.

### Одинаковый протокол сравнения

1. Использовать одни маршруты, время запросов и ширину коридора.
2. Проверить город, автомагистраль, пограничный участок и удалённую грунтовую дорогу.
3. Измерить покрытие рёбер, успешность OpenLR, возраст данных, задержку p95 (95-й процентиль), объём ответа и ложные перекрытия.
4. Получить коммерческие предложения на одинаковый месячный объём.
5. Отдельно подтвердить права на кратковременное хранение, производные веса и совместимость с ODbL (открытой лицензией базы данных OSM).

## Adventure scoring

Маршрут должен оцениваться отдельным scoring engine (движком оценки):

```text
score =
  scenic_score
  + offroad_variety
  + poi_value
  + sunset_alignment
  - weather_risk
  - vehicle_risk
  - fatigue
  - legal/access_risk
```

## Данные для scoring

- OSM: `highway=track`, `surface`, `smoothness`, `tracktype`, `ford`, `access`, `motor_vehicle`.
- DEM (цифровая модель высот): уклон, набор высоты, перевалы, видимость.
- POI: `tourism=viewpoint`, `natural=peak`, вода, кемпинги, музеи, заправки.
- Weather (погода): дождь, снег, ветер, грозы, жара, паводки.
- Community signals (сигналы сообщества): отзывы, закрытия, сложность, фото, сезонность.

## Первый порядок тестов

1. GraphHopper: кастомная модель для `gravel/dirt/track/ford`.
2. BRouter: профиль для overlanding.
3. OSRM: baseline (эталон) по скорости.
4. Сравнить маршруты на одинаковой области и одинаковых OSM-данных.
