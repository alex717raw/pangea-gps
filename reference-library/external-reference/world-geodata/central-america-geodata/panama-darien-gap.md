---
type: Research Evidence
title: "Панама и Дарьенский пробел (Panama & Darien Gap)"
description: "Логистика обхода Дарьенского пробела (Ro-Ro отправка машин) и интеграция мультимодальной маршрутизации."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/central-america-geodata/panama-darien-gap"
source_path: "reference-library/external-reference/world-geodata/central-america-geodata/panama-darien-gap.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:central-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/central-america-geodata/README.md", "/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md"]
tags: ["research-evidence", "reference-library", "central-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Панама и Дарьенский пробел (Darien Gap)

Панама — конечная точка североамериканского участка Панамериканского шоссе. Дорога обрывается в Явисе (Yaviza), после чего начинается Дарьенский пробел — около 100 км непроходимых джунглей, контролируемых картелями и парамилитарными группировками, до границы с Колумбией.

## 1. Дарьенский пробел как "Мертвая зона" маршрутизации

Наземного пути нет. Если пользователь строит маршрут из Панамы в Колумбию, классический маршрутизатор либо выдаст ошибку "Маршрут не найден", либо (что хуже) проложит прямую линию. *(см. [Нюансы маршрутизации: Дарьенский пробел](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#10-разрывы-континентов-darien-gap))*

## 2. Логистика отправки (Ro-Ro и Контейнеры)

Для преодоления Дарьена используется мультимодальная (морская) маршрутизация между портами **Colón / Manzanillo (Панама)** и **Cartagena (Колумбия)**.
*   **Ro-Ro (Roll-on/Roll-off):** Машина заезжает на судно (как на паром). Требует разделения багажника металлической решеткой от кабины (воровство в портах — бич этого метода).
*   **Контейнер (Container):** Машина запечатывается в 20ft или 40ft (High Cube) контейнер. Надежнее, но машина должна пройти по высоте (до 2.58м).
*   **Оформление:** Занимает около недели на панамской стороне (осмотр полицией DIJ, таможня) и несколько дней на колумбийской. 

## 3. Требования к приложению

Наше приложение должно:
1.  **Интегрировать морские порты как "виртуальные мосты":** Пользователь должен мочь проложить сквозной маршрут Панама-Сити -> Богота.
2.  **Запрашивать буфер времени:** Алгоритм должен закладывать +10 дней к ETA на логистику (отправка, перелет пассажиров, получение в порту).
3.  **Выдавать инструкции:** В районе Колона навигатор должен переключаться в режим "Помощника", выдавая POI портовых агентов, полицейских участков (DIJ) и таможни, необходимых для оформления машины.
