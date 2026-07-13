---
type: Research Evidence
title: "Универсальный протокол безопасности и маршрутизации (Global Security Routing Protocol)"
description: "Архитектурные паттерны и алгоритмические стратегии для обеспечения безопасности оверлендеров на основе динамического уровня угрозы регионов по всему миру (картели, мины, дикие животные, бандитизм)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/routing-strategy/security-routing-strategies"
source_path: "reference-library/external-reference/technology-options/routing-strategy/security-routing-strategies.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:routing-nuances"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md", "/reference-library/external-reference/world-geodata/central-america-geodata/mexico-geodata.md", "/reference-library/external-reference/world-geodata/south-america-geodata/bolivia-peru-altiplano.md", "/reference-library/external-reference/world-geodata/africa-geodata/central-africa-geodata.md"]
tags: ["research-evidence", "reference-library", "routing-nuances"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Универсальный протокол безопасности (Global Security Routing)

Система маршрутизации не должна ориентироваться только на один конкретный регион (например, Мексику). Для глобального оверлендинга алгоритм использует **Систему динамических уровней риска (Dynamic Risk Scoring System)**. Географические полигоны (страны, штаты, муниципалитеты или кастомные зоны) помечаются тегами уровня опасности (Risk Level 1-4), и при пересечении этих зон движок автоматически применяет соответствующие протоколы безопасности.

## 1. Архитектура: Динамические уровни угрозы (Risk Scoring)

Вместо попыток предсказать каждую засаду, маршрутизатор накладывает на гео-граф "Слой рисков" (Risk Data Layer), формируемый из:
*   **Официальных данных:** U.S. State Department Travel Advisories (Level 1-4), UK FCDO.
*   **Гуманитарных данных:** HDX (Humanitarian Data Exchange), HALO Trust (базы минных полей).
*   **Аналитики конфликтов:** ACLED API (Armed Conflict Location & Event Data).
*   **Краудсорсинга:** iOverlander (POI с отметками "Warning", "Blockade", "Theft").

Каждый полигон в системе получает свой `risk_level` (от 1 — Безопасно, до 4 — Критическая угроза).

## 2. Универсальные протоколы безопасности (Алгоритмы)

Ниже приведены универсальные стратегии, которые автоматически активируются в зависимости от типа и уровня угрозы в полигоне.

### Протокол A: Принудительное ограничение по времени (Daylight Driving Only)
**Описание:** Запрет или сильная пенализация маршрутизации в темное время суток.
*   **Триггер:** Маршрут пересекает зону с `risk_level >= 3` или со специальным тегом угрозы (картели, дикие животные).
*   **Алгоритм:** Движок запрашивает `sunset_time` для координат маршрута. Если ETA превышает время заката, маршрутизатор разрывает маршрут и принудительно предлагает безопасные POI для ночевки (отели, кемпинги) до наступления темноты.
*   **Где применяется (примеры):** 
    *   *Мексика (Картели):* Избежание ночных блокпостов.
    *   *Австралия / Африка:* Избежание столкновений с дикими животными (кенгуру, слоны) ночью.

### Протокол B: Пенализация бесплатных и грунтовых дорог (Forced Safe Corridors)
**Описание:** Изоляция маршрута на патрулируемых трассах в обход сельских дорог и джунглей, где высока вероятность засад.
*   **Триггер:** Зоны конфликтов, высокой криминальной активности или картелей (`risk_level >= 3`).
*   **Алгоритм:** При расчете графа веса (`cost`) для ребер с тегами `toll=no` (бесплатные) и `surface=unpaved` (грунтовки) умножаются на штрафной коэффициент (x100). Это заставляет алгоритм прокладывать путь по трассам `toll=yes` (например, Cuotas), которые патрулируются армией и полицией.
*   **Где применяется (примеры):** 
    *   *Мексика:* Обязательное использование Cuotas вместо Libres в штатах Мичоакан, Тамаулипас.
    *   *Бразилия:* Избежание маршрутизации через фавелы.

### Протокол C: Исключение зон и Динамические объезды (Dynamic Obstacles & No-Go Zones)
**Описание:** Полный запрет на маршрутизацию через определенные геометрии.
*   **Триггер 1 (Абсолютный):** Минные поля, территории парамилитарных группировок (`risk_level = 4` или тег `minefield / conflict_zone`).
    *   **Алгоритм:** Полигон полностью удаляется из графа маршрутизации (вес граней = ∞). Если точка назначения внутри, выдается "Путь не найден" с предупреждением о смертельной опасности.
    *   **Примеры:** Минные поля в Анголе / Западной Сахаре. Дарьенский пробел (Колумбия/Панама).
*   **Триггер 2 (Динамический):** Социальные блокады (Piquetes), забастовки.
    *   **Алгоритм:** Парсинг локальных фидов. При появлении блокады на главной трассе, алгоритм ищет объезд по мелким `unpaved` дорогам (временно снимая с них пенализацию, если зона не имеет криминального риска).
    *   **Примеры:** Боливия и Перу.

### Протокол D: Фильтрация POI "Safe Havens"
**Описание:** Предотвращение случайного дикого кемпинга в зонах риска.
*   **Триггер:** Поиск места для ночлега внутри полигона `risk_level >= 3`.
*   **Алгоритм:** Алгоритм жестко отсекает POI категорий `Wild Camping` и `Informal Campsite`. Разрешена выдача только категорий `Established Campground` или `Hotel` с подтвержденной охраной.

## Резюме для архитектуры

Движок маршрутизации не имеет жестко захардкоженных стран. Он оперирует **Риск-Слоем (Risk Layer)**. Если завтра в ранее безопасной стране N произойдет переворот, обновление Risk Layer через API автоматически применит "Протокол A" (никакой ночной езды) и "Протокол D" (запрет дикого кемпинга) к полигонам этой страны, защищая пользователей мгновенно.
