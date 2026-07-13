---
type: Research Evidence
title: "Архитектура предиктивного роутинга (Predictive Routing)"
description: "Концепция превращения навигатора в штурмана (Weather by ETA, Daylight Stops, Scenic Routing, Surface Profile)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/predictive-routing/predictive-routing-architecture"
source_path: "reference-library/external-reference/technology-options/predictive-routing/predictive-routing-architecture.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:predictive-routing"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/predictive-routing/README.md", "/reference-library/external-reference/technology-options/vehicle-routing-dimensions/graphhopper-custom-models.md", "/reference-library/external-reference/technology-options/weather/README.md"]
tags: ["predictive", "routing", "eta", "weather", "sunset", "scenic", "elevation", "research-evidence", "reference-library", "predictive-routing"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Архитектура Предиктивного Роутинга

В отличие от классических навигаторов, которые строят маршрут только в пространстве, наша система работает в координатах "Пространство + Время". 

Эта концепция базируется на идеях из пользовательского бэклога: предсказание погоды по ETA, расчет заката для поиска ночевок и отображение сложности покрытия.

## 1. Погода по времени прибытия (Weather by ETA)

Вместо того чтобы показывать пользователю погоду "сейчас" на всем протяжении маршрута (что бессмысленно для маршрутов длительностью 8-10 часов), система рассчитывает ETA (Estimated Time of Arrival) для контрольных точек маршрута и подтягивает прогноз погоды именно на этот час.

### Открытые гипотезы архитектуры
На этапе проектирования мы закладываем два варианта реализации (гипотезы), выбор между которыми будет сделан после тестов нагрузки:

*   **Гипотеза А (Client-side Stitching):** GraphHopper отдает маршрут со списком Waypoints и ETA. Само мобильное приложение (клиент) делает batch-запрос к Open-Meteo API, запрашивая погоду для каждой точки на нужный час, и "сшивает" данные в UI.
    *   *Плюсы:* Нет нагрузки на наш бекенд.
    *   *Минусы:* Тратится лишний трафик и батарея телефона.
*   **Гипотеза B (Backend-side Stitching):** Клиент запрашивает маршрут у нашего шлюза. Наш шлюз опрашивает GraphHopper, получает ETA, сам обращается к метео-шлюзу (Open-Meteo), сшивает геометрию с погодой и отдает клиенту готовый обогащенный JSON.
    *   *Плюсы:* Идеально для слабых мобильных устройств и плохого интернета. Один запрос — один богатый ответ.

## 2. Умные остановки и учет светового дня (Daylight & Smart Stops)

Оверлендинг в темноте крайне опасен (ямы, дикие животные, невозможность оценить ландшафт).
*   Система использует локальные алгоритмы (например, легковесную библиотеку `SunCalc`) для расчета времени заката (Sunset) в каждой точке маршрута.
*   **Алерт Безопасности:** Если роутер GraphHopper понимает, что впереди участок с низким классом покрытия (`surface=dirt`, `smoothness=bad`), а `SunCalc` показывает, что заход солнца через 40 минут — система выдает предупреждение: *"Впереди сложный участок, до темноты 40 минут. Рекомендуем искать место для ночевки"*, и подсвечивает на карте ближайшие стоянки (UGC/OSM).

## 3. Интересный маршрут (Scenic Routing)

Альтернатива самому быстрому (Fastest) маршруту. Предназначена для тех, кто никуда не спешит и хочет получить красивый опыт.

### Открытые гипотезы (варианты реализации)
*   **Гипотеза 1 (Простая — GraphHopper Custom Model):** Использовать готовые теги OSM (`scenic=yes`, `tourism=viewpoint`, проезд через границы `boundary=national_park`). В JSON-модели GraphHopper мы даем этим тегам высокий приоритет (`multiply by: 2.0`), а магистралям (`highway=motorway`) — сильный штраф.
*   **Гипотеза 2 (Сложная — POI Density Heuristic):** Отдельный сервис пре-процессинга разбивает дороги на сегменты и высчитывает "вес интереса" (расстояние от дороги до ближайших озер, гор, лесов и кемпингов). Затем этот вес подается в GraphHopper. Более дорогой, но более точный метод.

## 4. Совмещенный профиль (Surface-Elevation Profile)

Классические навигаторы показывают график высоты просто линией. Наша задача — показать, *каким* будет покрытие на конкретном уклоне.
*   По оси Y: Высота (Elevation).
*   По оси X: Расстояние (Distance).
*   **Цвет линии:** Зависит от тега `surface` на этом отрезке маршрута (например: черный — асфальт, серый — гравий, коричневый — грунт, желтый — песок).
*   *Ценность:* Водитель заранее видит: "Ага, впереди подъем на 1000 метров, и он весь покрыт песком. Нужно будет сдуть шины перед подъемом".
