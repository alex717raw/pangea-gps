---
type: Research Evidence
title: "Нюансы маршрутизации для оверлендинга (Overlanding Routing Nuances)"
description: "Сводный реестр нестандартных географических и инфраструктурных барьеров (мины, вет. заборы, броды, лесовозные дороги), требующих особого учета в архитектуре маршрутизатора."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances"
source_path: "reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md"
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
related_concepts: ["/reference-library/external-reference/world-geodata/south-america-geodata/bolivia-peru-altiplano.md", "/reference-library/external-reference/world-geodata/south-america-geodata/chile-patagonia-geodata.md", "/reference-library/external-reference/world-geodata/africa-geodata/central-africa-geodata.md", "/reference-library/external-reference/world-geodata/africa-geodata/southern-africa-geodata.md", "/reference-library/external-reference/world-geodata/australia-geodata/australia-outback-geodata.md", "/reference-library/external-reference/world-geodata/se-asia-geodata/indonesia-geodata.md", "/reference-library/external-reference/world-geodata/se-asia-geodata/malaysia-geodata.md", "/reference-library/external-reference/world-geodata/new-zealand-geodata/new-zealand-geodata.md"]
tags: ["research-evidence", "reference-library", "routing-nuances"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Нюансы маршрутизации для оверлендинга (AI Co-driver)

Стандартные навигаторы (Google Maps, Maps.me) рассчитаны на движение по асфальту из точки А в точку Б. Для оверлендинга и 4x4 экспедиций маршрутизатор (routing engine) должен учитывать уникальные локальные ограничения, которые могут стоить пользователю штрафов, конфискации продуктов, потери техники или даже жизни.

Ниже представлен сводный реестр таких нюансов с привязкой к конкретным регионам, где они критичны.

## 1. «Бумажные дороги» (Unformed Legal Roads) и Частные земли
*   **Боль:** Риск заехать на частную ферму (штраф/конфликт) или пропустить легальный оффроуд-маршрут из-за отсутствия визуальной дороги.
*   **Решение:** Визуальная дифференциация статуса земли (Public, Private, Legal Road) на основе правительственных кадастров.
*   **Регионы-примеры:** [Новая Зеландия](/reference-library/external-reference/world-geodata/new-zealand-geodata/new-zealand-geodata.md) (LINZ).

## 2. Ветеринарные заборы (Vet Fences) и Пограничные переходы
*   **Боль:** Конфискация продуктов питания на внутренних блокпостах (мясо, молоко). Границы закрываются на ночь, ломая график.
*   **Решение:** Учет часов работы границ в расчете ETA. Особые POI вет. контроля с предупреждением: "Запланируйте обед до этой точки".
*   **Регионы-примеры:** [Южная Африка (Ботсвана, Намибия)](/reference-library/external-reference/world-geodata/africa-geodata/southern-africa-geodata.md).

## 3. Минные поля (Minefields) и Зоны конфликтов
*   **Боль:** Смертельная опасность при съезде с трассы (wild camping).
*   **Решение:** Интеграция гуманитарных данных (HDX/HALO Trust) как красных полигонов (Red Zones). Запрет построения маршрута вне асфальта в этих зонах и критические алерты при съезде.
*   **Регионы-примеры:** [Центральная Африка (Ангола)](/reference-library/external-reference/world-geodata/africa-geodata/central-africa-geodata.md), Западная Сахара.

## 4. Сезонные перекрытия (Flash Floods & Winter Closures)
*   **Боль:** Огромные штрафы за повреждение мокрой грунтовки (Австралия) или застревание на заваленном снегом перевале (Анды).
*   **Решение:** Парсинг GeoJSON-фидов от правительств в реальном времени. Автоматическое перекрытие графа OSM "красными крестами" с динамическим перестроением маршрута.
*   **Регионы-примеры:** [Австралия (Аутбэк)](/reference-library/external-reference/world-geodata/australia-geodata/australia-outback-geodata.md), [Чили (Carretera Austral)](/reference-library/external-reference/world-geodata/south-america-geodata/chile-patagonia-geodata.md).

## 5. Паромы (Ferries / Barcazas) как узкое горлышко
*   **Боль:** Навигатор строит путь "сквозь" воду, игнорируя то, что паром ходит 2 раза в неделю и требует бронирования за месяц.
*   **Решение:** Интеграция расписаний и ссылок на бронирование прямо в маршрут. Уведомление: "Требуется бронь парома X, следующий рейс через 3 дня".
*   **Регионы-примеры:** [Чили (Патагония)](/reference-library/external-reference/world-geodata/south-america-geodata/chile-patagonia-geodata.md), [Индонезия](/reference-library/external-reference/world-geodata/se-asia-geodata/indonesia-geodata.md).

## 6. Лесовозные дороги и Лесные заповедники (Forest Reserves)
*   **Боль:** Дороги не отмечены на официальных картах. Въезд на территорию заповедника без разрешения (Permit) грозит арестом техники.
*   **Решение:** Использование неофициальных треков комьюнити поверх полигонов заповедников. Предупреждение о необходимости пермита (геофенсинг).
*   **Регионы-примеры:** [Малайзия (Борнео)](/reference-library/external-reference/world-geodata/se-asia-geodata/malaysia-geodata.md), [Центральная Африка (Бассейн Конго)](/reference-library/external-reference/world-geodata/africa-geodata/central-africa-geodata.md).

## 7. Экстремальное покрытие (Deep Sand, Salt Flats, Corrugations)
*   **Боль:** Глубокий песок требует стравливания давления в шинах (1.0 bar). Солончак в сезон дождей растворяет машину. Навигатор ошибается в ETA.
*   **Решение:** Теги OSM `surface=sand` и `4wd_only=yes` радикально снижают расчетную скорость (до 15-20 км/ч). Контекстные подсказки: "Стравите шины".
*   **Регионы-примеры:** [Боливия (Уюни)](/reference-library/external-reference/world-geodata/south-america-geodata/bolivia-peru-altiplano.md), [Южная Африка (Ботсвана)](/reference-library/external-reference/world-geodata/africa-geodata/southern-africa-geodata.md).

## 8. Социальные блокады (Road Blockades / Piquetes)
*   **Боль:** Перекрытие главных трасс бастующими (камни, горящие покрышки). Риск застрять на недели.
*   **Решение:** Парсинг локальных краудсорс-ресурсов для отметки блокад и принудительное построение объездов по мелким грунтовкам.
*   **Регионы-примеры:** [Боливия / Перу](/reference-library/external-reference/world-geodata/south-america-geodata/bolivia-peru-altiplano.md).

## 9. Разрывы континентов (Darien Gap)
*   **Боль:** Невозможность проехать по земле из-за отсутствия дорог, джунглей и парамилитарных группировок. Маршрутизатор выдает "Путь не найден".
*   **Решение:** Мультимодальная маршрутизация с интеграцией морских портов как "виртуальных мостов" (Ro-Ro или контейнерная отправка). Навигатор должен закладывать запас времени на портовую бюрократию и вести пользователя к терминалам погрузки.
*   **Регионы-примеры:** [Панама (Дарьенский пробел)](/reference-library/external-reference/world-geodata/central-america-geodata/panama-darien-gap.md).
