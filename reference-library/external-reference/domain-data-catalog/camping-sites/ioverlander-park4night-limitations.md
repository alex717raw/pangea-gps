---
type: Research Evidence
title: "Ограничения коммерческих баз (iOverlander, Park4Night)"
description: "Анализ невозможности использования сторонних закрытых баз стоянок и обоснование независимой архитектуры."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/camping-sites/ioverlander-park4night-limitations"
source_path: "reference-library/external-reference/domain-data-catalog/camping-sites/ioverlander-park4night-limitations.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:camping-sites"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/domain-data-catalog/camping-sites/README.md"]
tags: ["ioverlander", "park4night", "api", "vendor lock-in", "limitations", "research-evidence", "reference-library", "camping-sites"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Ограничения коммерческих баз (iOverlander, Park4Night)

Самыми популярными приложениями для поиска стоянок среди оверлендеров и ванлайферов являются **iOverlander** (доминирует в Америке и Африке) и **Park4Night** (доминирует в Европе). 

Для создания универсального навигационного приложения существует сильный соблазн "просто подключить их базу данных". Однако архитектурное исследование показывает, что это невозможно.

## Анализ ограничений

### 1. Отсутствие публичных и B2B API
Обе платформы являются закрытыми экосистемами (Walled Gardens):
*   **iOverlander:** База данных формируется сообществом, но не подлежит экспорту. Официального API для разработчиков не существует. Существует только официальная интеграция с проприетарными навигаторами Garmin.
*   **Park4Night:** Платформа не предоставляет коммерческого B2B API для сторонних сервисов. Бизнес-модель строится на B2C подписках (Park4Night+) и B2B продаже "Place Premium" (баннеры и прямые ссылки на бронирование для владельцев кемпингов внутри самого приложения).

### 2. Запрет на Scraping (Парсинг)
Автоматизированный сбор данных (скрапинг) с этих сайтов или реверс-инжиниринг их мобильного API (например, эндпоинтов `guest.park4night.com/services/`) является прямым нарушением их Terms of Service.
Такой подход не может быть фундаментом для надежного коммерческого продукта (высокий риск банов и судебных исков).

## Архитектурное решение

Приложение не будет зависеть от iOverlander или Park4Night. Наша база данных стоянок будет строиться на трех независимых, легальных "столпах":

1.  **OpenStreetMap (OSM):** Глобальная база базовых кемпингов и туристических точек (fallback слой).
2.  **Открытые государственные данные (Gov GIS):** Векторные слои публичных земель (BLM, USFS), где по умолчанию разрешен бесплатный дикий кемпинг (Dispersed Camping).
3.  **Собственный UGC (User-Generated Content):** Наша собственная база краудсорсинга с уникальным ценностным предложением (enrichment) для преодоления проблемы "пустого старта".
