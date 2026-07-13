---
type: Research Evidence
title: "API Визовых требований (Visa Requirements APIs)"
description: "Анализ агрегаторов данных о визовых требованиях для путешественников (sherpa°, Travel Buddy, Zyla)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/border-logistics/visa-requirements-api"
source_path: "reference-library/external-reference/domain-data-catalog/border-logistics/visa-requirements-api.md"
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
related_concepts: ["/reference-library/external-reference/domain-data-catalog/border-logistics/README.md"]
tags: ["visa", "api", "sherpa", "passports", "borders", "research-evidence", "reference-library", "border-logistics"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# API Визовых требований (Visa Requirements APIs)

Сложность интеграции визовых правил заключается в огромной матрице возможных комбинаций: `~200 видов паспортов * ~200 стран назначения = 40 000+ правил`, которые постоянно меняются. Для приложения это критическая функция, позволяющая маршрутизатору отсекать непроходимые для пользователя страны или выводить предупреждения ("Требуется E-Visa до прибытия на границу").

## 1. sherpa° (Enterprise B2B)
**sherpa°** — это отраслевой стандарт, используемый крупнейшими авиакомпаниями и OTA (Online Travel Agencies).
- **Что дает:** Структурированные данные о визовых требованиях, паспортах, вакцинациях. Поддерживает покупку E-Visa и eTA прямо через API (white-label).
- **Документация:** [sherpa° API](https://apply.joinsherpa.com/)
- **Плюсы:** Максимальная надежность, обновление данных из 2000+ правительственных источников.
- **Минусы:** Ориентирован на Enterprise. Высокий порог входа, сложный процесс получения ключей для стартапов.

## 2. Travel Buddy AI (через RapidAPI)
- **Что дает:** Структурированный JSON ответ по комбинации паспорта и страны. Выдает статусы (Visa Required, Visa on Arrival, e-Visa, Visa Free), разрешенный срок пребывания, ссылки на правительственные порталы.
- **Документация:** [Travel Buddy AI на RapidAPI](https://rapidapi.com/travel-buddy-ai-travel-buddy-ai-default/api/visa-requirement)
- **Плюсы:** Доступен сразу, есть бесплатный лимит (Freemium), удобен для MVP. Возвращает исторические изменения правил.
- **Минусы:** Зависимость от стороннего агрегатора (риск устаревания данных).

## 3. Альтернативы: Скрейперы (Apify) и Базы данных (VisaDB)
- **Apify Visa Checker:** Парсеры (Actors) на Apify, которые регулярно собирают данные с правительственных сайтов и открытых источников (IATA). Полезно для периодического экспорта статичной базы в наше приложение.
- **VisaDB.io:** База данных, ориентированная на номадов и длительные путешествия.

## 💡 Стратегия для приложения
1. **Для MVP:** Интегрировать **Travel Buddy AI** (RapidAPI) для валидации маршрута на лету по гражданству, указанному в профиле пользователя.
2. **Оффлайн работа:** Периодически (раз в месяц) выгружать через API матрицу основных визовых правил в компактный JSON и скачивать на устройство, чтобы ИИ-ассистент мог отвечать на вопросы о визах без подключения к сети в глуши.
3. **Маршрутизация:** Добавить в граф алгоритма "штраф" (penalty) за пересечение границ, требующих сложного получения физической визы в консульстве, если у пользователя ее нет.
