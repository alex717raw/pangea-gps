---
type: Research Evidence
title: "Carnet de Passages en Douane (CPD)"
description: "Архитектурные решения для работы с таможенными документами Carnet de Passages (FIA/AIT) в условиях отсутствия открытых API."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/border-logistics/carnet-de-passages"
source_path: "reference-library/external-reference/domain-data-catalog/border-logistics/carnet-de-passages.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:border-logistics"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/domain-data-catalog/border-logistics/README.md", "/reference-library/external-reference/world-geodata/africa-geodata/README.md", "/reference-library/external-reference/world-geodata/middle-east-geodata/README.md"]
tags: ["carnet", "cpd", "customs", "fia", "ait", "logistics", "borders", "research-evidence", "reference-library", "border-logistics"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Carnet de Passages en Douane (CPD)

**Carnet de Passages en Douane (Карнет де Пассаж)** — это международный таможенный документ, который служит гарантией уплаты таможенных пошлин в случае, если транспортное средство (ТС) не будет вывезено из страны. Это "паспорт для автомобиля". Без него въезд в такие страны, как Египет, Иран, Индия, Япония, ЮАР и многие другие, невозможен или требует уплаты колоссальных депозитов прямо на границе (от 100% до 800% стоимости авто).

## Проблема данных (Отсутствие API)
Наше исследование показало, что **не существует публичного API или открытого датасета** для проверки статусов CPD или актуальных требований по странам.

*   **Причины:** Система строго администрируется *Международной автомобильной федерацией (FIA)* и *Международным туристским альянсом (AIT)*. Данные закрыты и доступны только таможенным органам и национальным автоклубам (например, ADAC в Германии или RAC в Великобритании) через защищенные EDI-каналы для предотвращения мошенничества.

## Архитектурное решение для приложения

Поскольку мы не можем динамически запрашивать требования к CPD через внешние API, нам необходимо реализовать статичную бизнес-логику внутри приложения.

### 1. Статичная матрица стран (CPD Requirements Matrix)
Мы должны поддерживать собственный JSON-файл или таблицу в БД с перечнем стран.
У каждой страны должен быть статус:
*   `REQUIRED`: Въезд без CPD невозможен (Иран, Пакистан, большинство стран Африки).
*   `RECOMMENDED`: CPD не обязателен, но сильно ускоряет проход границы или заменяет покупку местного *Temporary Import Permit (TIP)* (многие страны Южной Америки).
*   `NOT_REQUIRED`: CPD не используется (США, Европа, Россия).

*Источники для ручного наполнения:* Официальные сайты FIA, overlandingassociation.org, WikiOverland.

### 2. Модель пользователя (User Profile)
В профиле пользователя (раздел "Мой автомобиль") необходимо добавить чекбокс/поле: `[x] У меня есть действующий Carnet de Passages`.

### 3. ИИ-маршрутизация и предупреждения
При построении трансграничного маршрута (например, из Европы в ЮАР через Восточную Африку), алгоритм маршрутизации должен:
1.  Пересечь геометрию маршрута с границами стран.
2.  Проверить статусы стран по нашей CPD-матрице.
3.  Если на пути есть страна `REQUIRED`, а в профиле пользователя CPD не отмечен — **ИИ-ассистент должен заблокировать/предупредить**:
    > "Внимание: Ваш маршрут проходит через Египет и Судан, где строго обязателен Carnet de Passages. Получение этого документа в вашей стране может занять месяцы и потребовать банковского депозита. Вы хотите проложить маршрут в обход (если это возможно) или подробнее узнать о процедуре получения?"

Это защитит пользователя от фатальной ошибки планирования экспедиции.
