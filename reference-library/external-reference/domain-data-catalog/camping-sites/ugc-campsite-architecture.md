---
type: Research Evidence
title: "Краудсорсинг стоянок (UGC Architecture)"
description: "Архитектура пользовательского наполнения базы стоянок, пре-модерация и решение проблемы пустого старта (Cold Start)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/camping-sites/ugc-campsite-architecture"
source_path: "reference-library/external-reference/domain-data-catalog/camping-sites/ugc-campsite-architecture.md"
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
related_concepts: ["/reference-library/external-reference/domain-data-catalog/camping-sites/README.md", "/reference-library/external-reference/domain-data-catalog/specific-poi/mechanics-4x4-ugc.md"]
tags: ["ugc", "crowdsourcing", "moderation", "cold start", "enrichment", "research-evidence", "reference-library", "camping-sites"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Краудсорсинг стоянок (UGC Architecture)

Поскольку мы отказались от использования закрытых баз (iOverlander, Park4Night), нам необходима собственная система User-Generated Content (UGC), чтобы путешественники могли сами добавлять новые "дикие" стоянки и кемпинги.

## Проблема "Пустого старта" (Cold Start)

На старте наша база будет содержать только точки из OSM и полигоны из BLM/USFS. Пользователи, привыкшие к насыщенной базе iOverlander, могут разочароваться. Нам нужна сильная мотивация для добавления новых точек именно в наше приложение.

### Гипотеза: "1-Tap AI Creation" (On-Device LLM & Voice)
Вместо того чтобы просить пользователя заполнять огромные текстовые анкеты (как это делают конкуренты), мы сводим процесс создания точки к одному нажатию и использованию встроенного искусственного интеллекта на устройстве (Apple Intelligence / Google Gemini Nano).

**Механика создания (Пользовательский путь):**
1. **One-Tap:** Пользователь нажимает единственную кнопку "Добавить стоянку".
2. **Камера:** Сразу открывается интерфейс камеры — пользователь делает 1-3 фотографии места.
3. **Голосовой ввод (Voice-to-Text):** Находясь в том же окне, пользователь наговаривает свои впечатления голосом (например: *"Тут круто, очень тихо, но много комаров и дорога на подъезде сильно размыта"*).
4. **On-Device AI (Локальная обработка):**
   * *Текст:* Локальная LLM без интернета превращает сбивчивую речь в структурированное описание, автоматически выделяя теги (Тишина: Да, Насекомые: Много, Дорога: Сложная).
   * *Модерация:* Эта же LLM локально фильтрует мат и спам.
   * *Зрение (Vision):* Локальные AI-функции телефона проверяют фотографии, чтобы там не было лиц людей или запрещенного контента, а также могут автоматически распознать наличие кострища (fire pit) или воды.
5. **Обогащение (Auto-Enrichment):** Приложение автоматически пришивает к точке точную высоту (из GPS/DEM), текущую погоду и уровень сотовой связи.
6. **Подтверждение и Офлайн-кеш:** Пользователь видит готовую красивую карточку, нажимает "Подтвердить". Если интернета нет, точка ложится в очередь (Offline Sync Queue) и будет загружена на сервер автоматически при появлении связи.

*Ценность для пользователя:* Процесс занимает 10 секунд вместо 3 минут. Точка создается без набора текста на клавиатуре. Пользователь получает красивую запись в свой "цифровой дневник путешествий", а комьюнити получает качественные, модерированные данные.

## Схема данных (Campsite Schema)

При создании новой точки пользователем формируется следующий объект:
*   `uid` (Уникальный ID точки)
*   `coordinates` (Lat/Lon)
*   `type` (Дикая природа / Платный кемпинг)
*   `user_id` (Кто добавил)
*   `photos` (Массив ссылок на фото, минимум 1 обязательное)
*   `user_rating` (1-5 звезд)
*   `noise_level` (Тихо / Шумно от трассы)
*   `enriched_data` (Данные, собранные автоматически бекендом - см. выше)

## Модерация (Manual Pre-moderation)

Как и в случае со специфическими POI (Механики, Вода), мы придерживаемся классического ручного подхода для обеспечения высочайшего качества (Quality over Quantity). AI-модерация на данном этапе признана преждевременной и рискованной (галлюцинации).

1.  Точка загружается в статусе `Pending`.
2.  Она видна только самому автору (в его локальном кеше).
3.  Администратор проверяет фото (нет ли там спама/лиц людей), адекватность координат (не в океане ли точка) и нажимает `Approve`.
4.  Точка становится глобально доступной.
