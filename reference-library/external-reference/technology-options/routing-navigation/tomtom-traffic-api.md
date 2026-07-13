---
type: Research Evidence
title: "TomTom Traffic API"
description: "Проверка TomTom Traffic API как источника скоростей, пробок, перекрытий и инцидентов для собственного движка маршрутизации."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/routing-navigation/tomtom-traffic-api"
source_path: "reference-library/external-reference/technology-options/routing-navigation/tomtom-traffic-api.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-12"
timestamp: "2026-07-12T00:00:00Z"
last_reviewed: "2026-07-12"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["tomtom-traffic-api-docs", "tomtom-intermediate-traffic-docs", "tomtom-pricing"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/routing-navigation/README.md", "/reference-library/external-reference/technology-options/routing-navigation/here-traffic-api.md", "/reference-library/external-reference/technology-options/source-evaluation/api-source-evaluation.md"]
tags: ["routing", "traffic", "tomtom", "traffic-flow", "incidents", "openlr", "external-service", "research-evidence", "reference-library"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# TomTom Traffic API

Дата проверки: 2026-07-12  
Статус исследования: `reading` (изучение документации)

## Роль

Источник текущей скорости, свободной скорости, задержек, перекрытий и дорожных инцидентов для весов собственного серверного графа маршрутизации. Карточка не рассматривает готовый TomTom Routing API (интерфейс маршрутизации) как замену нашему движку.

## Документация

- [Обзор Traffic API](https://docs.tomtom.com/traffic-api/documentation/tomtom-maps/v1/product-information/introduction)
- [Flow Segment Data v4](https://docs.tomtom.com/traffic-api/documentation/tomtom-maps/v1/traffic-flow/flow-segment-data)
- [Incident Details v5](https://docs.tomtom.com/traffic-api/documentation/tomtom-maps/v1/traffic-incidents/incident-details)
- [Orbis Vector Flow Tiles](https://docs.tomtom.com/traffic-api/documentation/tomtom-orbis-maps/v1/traffic-flow/vector-flow-tiles)
- [Intermediate Traffic API](https://docs.tomtom.com/intermediate-traffic-service/documentation/product-information/introduction)
- [Покрытие Orbis Traffic API](https://docs.tomtom.com/traffic-api/documentation/tomtom-orbis-maps/v2/product-information/market-coverage)
- [Покрытие Intermediate Traffic API](https://docs.tomtom.com/intermediate-traffic-service/documentation/tomtom-orbis-maps/product-information/market-coverage/)
- [Тарифы](https://docs.tomtom.com/pricing)

## Подтверждено

### Поток скорости

- Дорожный поток обновляется каждую минуту.
- `Flow Segment Data v4` возвращает ближайший к одной точке сегмент: `currentSpeed`, `freeFlowSpeed`, `currentTravelTime`, `freeFlowTravelTime`, `confidence`, `roadClosure` и геометрию.
- Параметр `openLr=true` добавляет OpenLR (независимую ссылку на участок дороги).
- Геометрия сегмента сдвигается для визуализации и зависит от масштаба. Для привязки к собственному графу OpenLR надёжнее использовать как основной идентификатор, а геометрию — как проверку.
- Стандартная конечная точка одного сегмента документирована прежде всего для клика по дорожному слою, а не для массового обновления графа.

### Инциденты

- `Incident Details v5` принимает прямоугольную область до 10 000 км² или идентификаторы инцидентов.
- Возвращаются геометрия, тип события, начало и конец, длина, задержка, перекрытия полос или дорог, вероятность и время последнего сообщения.
- Модель дорожной обстановки обновляется каждую минуту; её идентификатор действителен две минуты.

### Массовая серверная выдача

- `Intermediate Traffic API` предназначен для загрузки дорожных данных серверными системами.
- Доступны страновые потоки инцидентов и детального движения; ответы сжимаются `gzip` (сжатием), поддерживается условное обновление через `If-Modified-Since` (загрузка только изменившегося снимка).
- Для детального потока документированы прогнозы на 15, 30 и 45 минут.
- Доступ оформляется отдельно; публичной цены нет.

### Orbis

- Векторные тайлы Orbis могут отдавать относительную и абсолютную скорость, перекрытие и OpenLR.
- Orbis v2 на дату проверки имеет статус `Public Preview` (публичная предварительная версия). Это риск изменения схемы и конечных точек.
- TomTom рекомендует новые интеграции строить на Orbis, но для промышленного запуска требуется проверить выход нужных конечных точек из предварительного статуса.

## Лицензия и цена

- Коммерческое использование API (программного интерфейса) допускается по условиям выбранного тарифного плана.
- Бесплатно в месяц: 20 000 запросов `Flow Segment Data`, 2 500 запросов `Incident Details`, 200 000 векторных или растровых тайлов дорожной обстановки.
- `Intermediate Traffic API`, историческая статистика и аналитика требуют отдельного доступа или контакта с отделом продаж.
- Типичный публичный лимит Traffic API: 10 QPS (запросов в секунду); договор может устанавливать другие значения.
- Ответ `Flow Segment Data` содержит `Cache-Control: public, max-age=0` (требование немедленной перепроверки свежести). Право сохранять, агрегировать и превращать данные в постоянные веса графа необходимо подтвердить договором.
- Vendor lock-in (зависимость от поставщика): высокий для исторических профилей и идентификаторов TomTom; ниже при использовании OpenLR и собственного внутреннего формата.

## Offline (офлайн)

- Текущие пробки без интернета не работают.
- Последний ответ быстро устаревает и не должен считаться актуальным офлайн.
- Допустимый офлайн-резерв: собственные статические скорости и отдельно лицензированные исторические профили.
- Скачивание странового потока на устройство не подтверждено условиями; `Intermediate Traffic API` предназначен для серверной обработки.

## Привязка к собственному графу

```text
TomTom OpenLR + направление
        ↓
декодирование и сопоставление с рёбрами нашего графа
        ↓
проверка геометрии, времени и confidence (достоверности)
        ↓
текущая скорость / свободная скорость / перекрытие
        ↓
временный вес ребра маршрутизации
```

Рекомендуемый порядок применения данных:

1. Перекрытие блокирует ребро только при достаточной свежести и достоверности.
2. Свежая текущая скорость заменяет базовое время проезда.
3. При низкой достоверности используется исторический или статический резерв.
4. Инцидент хранится отдельно от скорости, чтобы объяснять пользователю причину изменения маршрута.

## Сильные стороны

- Явные числовые скорости и времена проезда.
- OpenLR присутствует в сегментной выдаче и тайлах.
- Отдельный промышленный серверный поток.
- Прозрачные бесплатные лимиты для прототипа.
- Покрытие многих целевых стран Pangea, включая Болгарию, Турцию, Оман, ОАЭ, Казахстан, Индонезию, США и Канаду.

## Риски

- Один запрос `Flow Segment Data` возвращает один ближайший сегмент. Массовый обход маршрута быстро превышает бесплатную квоту.
- Пример масштаба: 1 000 расчётов маршрута × 100 проверяемых точек = 100 000 запросов, то есть в пять раз больше бесплатной квоты, ещё до перерасчётов во время поездки.
- Для промышленного собственного роутинга вероятен отдельный договор на `Intermediate Traffic API`.
- Orbis v2 пока предварительный продукт.
- Покрытие страны не гарантирует фактическое покрытие удалённых грунтовых дорог; это надо измерять на маршрутах Pangea.
- Лицензия на сохранение производных скоростей и совместное использование с графом OSM требует письменного подтверждения.

## Мини-прототип

- Данные: одинаковые городские, магистральные и удалённые маршруты с HERE; без пользовательских координат.
- Проверки: доля сопоставленных рёбер, возраст данных, точность направления, число запросов, объём ответа, задержка p95 (95-й процентиль), ложные перекрытия и изменение рассчитанного времени.
- Быстрый этап: `Flow Segment Data` и `Incident Details`.
- Промышленный этап: тестовый доступ к `Intermediate Traffic API` или Orbis-тайлам с OpenLR.
- Результат: не выполнен; ключ и договор не запрашивались.

## Решение

- Статус: поставщик не выбран; вариант допущен только к сравнительному прототипу.
- Сильнейший сценарий: массовый серверный поток через `Intermediate Traffic API`.
- Слабейшее звено: цена и права на хранение производных данных подтверждаются только коммерческим договором.
- Когда пересмотреть: после получения предложения TomTom, проверки условий кэширования и измерения покрытия на реальных маршрутах Pangea.
