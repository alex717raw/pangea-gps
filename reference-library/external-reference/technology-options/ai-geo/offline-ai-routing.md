---
type: Research Evidence
title: "Offline AI Routing Concept"
description: "Архитектура локального ИИ-планировщика маршрутов для навигации в диких условиях и оверлендинга без доступа к сети."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-geo/offline-ai-routing"
source_path: "reference-library/external-reference/technology-options/ai-geo/offline-ai-routing.md"
owner: "project_owner"
maintainer: "ai_mentor_skill"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["technology-map", "api-source-evaluation"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/routing-navigation/README.md", "/reference-library/external-reference/technology-options/ai-geo/routing-engines.md", "/reference-library/external-reference/technology-options/ai-geo/adventure-scoring.md"]
tags: ["ai", "routing", "offline", "agent", "architecture", "edge-llm", "research-evidence", "reference-library", "ai-geo"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Офлайн-ИИ в приключенческой навигации

В экспедиционных и оффлайн-приложениях локальная языковая модель (on-device LLM) используется не для прямого построения маршрута (что привело бы к галлюцинациям координат), а как **интеллектуальный оркестратор и планировщик (Planner/Explainer)**.

---

## 🏗️ Базовая архитектура системы

Локальный ИИ управляет детерминированными гео-движками и алгоритмами через интерфейсы вызова функций (Tool Calling):

```
Пользователь ("Хочу красивый маршрут с бродами и закатом на горе")
  ↓
Локальная LLM (Edge-модель)
  ↓ [Интерпретация намерений в ограничения (Constraints)]
  - include_fords = true
  - scenic_weight = high
  - sunset_arrival = 19:42 (точка X)
  ↓
Детерминированные движки
  - Routing Engine (Поиск путей по графу дорог)
  - Scoring Engine (Расчет рельефа DEM, уклонов, погодного риска)
  ↓
Оптимизатор маршрутов (Route Optimizer)
  ↓ [Генерация нескольких вариантов]
Локальная LLM (Формирование объяснений человеческим языком)
  ↓
UI (Выбор и подтверждение пользователем) -> Навигация
```

---

## 🛠️ edge-модели на устройстве (On-Device LLM)

Для запуска оффлайн-планировщика на планшетах или автомобильных одноплатниках (на базе Android/Linux) используются следующие классы моделей через среды выполнения **LiteRT / LiteRT-LM** (TensorFlow Lite):

| Класс устройства | Допустимые модели | Производительность |
| :--- | :--- | :--- |
| **Планшеты 8–12 GB RAM** | Малые LLM (2B–4B параметров, например Gemma 2B, Phi-3) | Хорошая скорость парсинга простых команд |
| **Планшеты 16 GB RAM** | Средние LLM (4B–8B, например Llama 3 8B, Gemma 7B) | Качественный tool use и развернутые объяснения |
| **Edge-вычислители (Jetson 32-64 GB)** | Тяжелые LLM (8B–12B) | Высокая точность оркестрации сложных маршрутов |

---

## 🛡️ Безопасность и правила валидации (Safety Gates)

Для обеспечения безопасности в диких условиях действуют строгие ограничения:
1. **Принцип подтверждения:** Локальный ИИ предлагает варианты, но окончательную валидацию проходимости бродов и безопасности перевалов осуществляют жесткие детерминированные алгоритмы (на основе актуального погодного кэша и характеристик автомобиля).
2. **Запретные зоны:** ИИ не имеет права строить маршруты через закрытые заповедники или частные территории (слой access BLM/пакетов) без явного предупреждения пользователя.

---

## 🔗 Выделенные модули исследования

- Детальный анализ оффлайн-движков маршрутизации: [routing-engines.md](/reference-library/external-reference/technology-options/ai-geo/routing-engines.md).
- Математический алгоритм оценки живописности и проходимости пути: [adventure-scoring.md](/reference-library/external-reference/technology-options/ai-geo/adventure-scoring.md).
