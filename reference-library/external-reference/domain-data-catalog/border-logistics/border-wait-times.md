---
type: Research Evidence
title: "Время ожидания на границах (Border Wait Times)"
description: "Анализ получения данных о времени ожидания на границах, парсинг XML-фидов CBP (США/Мексика/Канада)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/border-logistics/border-wait-times"
source_path: "reference-library/external-reference/domain-data-catalog/border-logistics/border-wait-times.md"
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
related_concepts: ["/reference-library/external-reference/domain-data-catalog/border-logistics/README.md", "/reference-library/external-reference/world-geodata/north-america-geodata/usa-geodata.md", "/reference-library/external-reference/world-geodata/central-america-geodata/mexico-geodata.md"]
tags: ["border", "wait times", "cbp", "usa", "mexico", "canada", "xml", "parsing", "research-evidence", "reference-library", "border-logistics"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Время ожидания на границах (Border Wait Times)

Знание времени ожидания на границе (особенно между США, Мексикой и Канадой) критически важно для планирования дневного пробега экспедиции. Пересечение популярного пункта (например, San Ysidro между Сан-Диего и Тихуаной) может занять от 30 минут до 6 часов в зависимости от времени суток и дня недели.

## 1. Официальные источники США (CBP)
У Погранично-таможенной службы США (CBP - Customs and Border Protection) **отсутствует современный REST API** для разработчиков, возвращающий JSON.

Вместо этого данные отдаются в устаревших форматах:
*   **XML Feeds:** Официальные сырые данные выкладываются на [bwt.cbp.gov](https://bwt.cbp.gov/) в виде обновляемых XML-файлов.
*   **RSS Feeds:** Кастомизируемые RSS-каналы по конкретным пунктам пропуска и типам полос (Commercial, Passenger, Pedestrian, SENTRI, Nexus, Ready Lane).

### Архитектура получения данных
Поскольку мобильному приложению дорого и медленно парсить XML/RSS напрямую в рантайме (особенно на слабом соединении у границы), нам требуется:
1.  **Backend Worker (Скрейпер):** Микросервис на нашем бэкенде, который раз в 15 минут опрашивает XML-фиды CBP.
2.  **База данных (Кэш):** Сохранение распарсенных данных (Port ID, Vehicle Type, Wait Time Minutes, Lanes Open) в базу (например, Redis или Firebase Firestore).
3.  **REST/GraphQL API:** Наш собственный эндпоинт, который отдает мобильному клиенту чистый и легкий JSON.

### Альтернативы (Open Source Wrappers)
На GitHub существует множество неофициальных проектов-оберток (wrappers), которые делают то же самое. Мы можем развернуть один из проверенных open-source контейнеров (поиск по "CBP border wait times scraper"), чтобы не писать парсинг XML с нуля.

## 2. Глобальные границы (За пределами Северной Америки)
Для границ в Центральной Америке, Африке или Азии государственных XML-фидов в реальном времени, как правило, не существует.

Здесь применяется другой архитектурный подход:
*   **Краудсорсинг (UGC):** Опора на пользовательские отчеты (см. [crowdsourced-borders.md](crowdsourced-borders.md)).
*   **Исторические паттерны:** Накопление статистики времени прохождения пользователями (через фоновую геолокацию, если дано разрешение) для предсказания: "Обычно проход этой границы в субботу утром занимает 4 часа".

## 💡 Использование в маршрутизации
Маршрутизатор (например, GraphHopper) должен учитывать время на границе как `time_penalty` на ребре графа (edge cost). Если ожидание на границе A составляет 5 часов, а на границе B — 1 час (и до нее ехать лишние 2 часа), ИИ-ассистент должен предложить объезд через границу B.
