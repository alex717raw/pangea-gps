---
type: Research Evidence
title: "Краудсорсинг Механиков (4x4 Mechanics UGC)"
description: "Архитектура базы данных специфических СТО и модерация краудсорсингового контента."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/specific-poi/mechanics-4x4-ugc"
source_path: "reference-library/external-reference/domain-data-catalog/specific-poi/mechanics-4x4-ugc.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: medium
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:specific-poi"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/domain-data-catalog/specific-poi/README.md", "/reference-library/external-reference/domain-data-catalog/border-logistics/crowdsourced-borders.md"]
tags: ["mechanics", "4x4", "ugc", "crowdsourcing", "ai-moderation", "research-evidence", "reference-library", "specific-poi"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Краудсорсинг Механиков (4x4 Mechanics UGC)

В удаленных уголках мира (Африка, Патагония, Центральная Азия) найти механика, способного качественно обслужить современный дизель Common Rail (например, Toyota D-4D) или грамотно заварить алюминиевый поддон картера — сложнейшая задача.

## Проблема "Первоисточников"

В отличие от кафе, первоисточником информации о *надежных 4x4 механиках* не может быть Google Places или бизнес-справочник. Единственным достоверным первоисточником является **Overlanding Community (сообщество путешественников)**. Приложение iOverlander держит монополию именно благодаря UGC (User-Generated Content).

## Архитектура "Посева" (Seeding) и UGC

Чтобы избежать "Проблемы холодного старта" (пустой карты на старте приложения), применяется двухэтапная архитектура:

### Этап 1. Первичный посев (Google Places API)
Мы импортируем базовую сетку мастерских через Google Places `Text Search API`.
*   **Запросы:** `4x4 mechanic`, `Land Rover specialist`, `Off-road fabrication`, `welding shop`.
*   Эти точки помечаются как "Unverified (Из справочника)".

### Этап 2. Пользовательский контент (The Community Core)
Пользователи добавляют новые точки (в глуши) или подтверждают (Claim) точки из посева, оставляя развернутые отзывы.

**Специфическая схема данных (Data Schema):**
Для карточки Механика в нашей БД вводятся обязательные теги, критичные для оверлендеров:
*   `vehicle_expertise`: Array (Toyota, Land Rover, Jeep, Mercedes Sprinter, Unimog)
*   `can_weld_aluminum`: Boolean (очень важно для экспедиционных багажников и бамперов)
*   `has_obd_scanner`: Boolean (могут ли они сбросить ошибки ЭБУ)
*   `allows_sleeping_in_yard`: Boolean (можно ли переночевать в машине во дворе СТО, пока ждут запчасти — частая практика в Африке).

## Модерация контента
На начальном этапе (MVP) автоматическая AI-модерация признана преждевременной из-за высоких рисков "галлюцинаций" и необходимости сложной настройки.
Будет применяться классический подход:
1.  Пользователь отправляет новую точку или отзыв о механике (в оффлайне, синхронизируется при появлении интернета).
2.  Отзыв помечается статусом `Pending` и виден только автору.
3.  Команда модераторов (в будущем — доверенные члены комьюнити с высоким рейтингом) проверяет текст на спам и релевантность.
4.  После подтверждения (Approval) точка публикуется на глобальной карте.
