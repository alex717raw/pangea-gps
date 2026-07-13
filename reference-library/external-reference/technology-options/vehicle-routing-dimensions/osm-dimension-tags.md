---
type: Research Evidence
title: "OSM Теги габаритов (maxheight, maxweight)"
description: "Архитектура парсинга тегов габаритов из OpenStreetMap и обработка отсутствующих данных."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/vehicle-routing-dimensions/osm-dimension-tags"
source_path: "reference-library/external-reference/technology-options/vehicle-routing-dimensions/osm-dimension-tags.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: high
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:vehicle-routing-dimensions"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/vehicle-routing-dimensions/README.md", "/reference-library/external-reference/technology-options/vehicle-routing-dimensions/graphhopper-custom-models.md"]
tags: ["osm", "maxheight", "maxweight", "missing data", "routing", "research-evidence", "reference-library", "vehicle-routing-dimensions"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# OSM Теги габаритов (maxheight, maxweight)

Базовые теги OpenStreetMap для ограничения физических габаритов (`maxheight`, `maxweight`, `maxwidth`, `maxlength`) являются основой для GraphHopper Custom Models.

## Проблема "Отсутствующих данных" (Missing Data)

Если в Европе (Германия, Швейцария) почти каждый мост и туннель имеет тег `maxheight` и `maxweight`, то в регионах популярного оверлендинга (Африка, Патагония, Памирский тракт) эти теги отсутствуют в 95% случаев.

Движок маршрутизации (включая GraphHopper) по умолчанию использует оптимистичную логику: **Если тега нет, значит проезд разрешен.**

Для 12-тонного грузовика (например, MAN KAT) заезд на старый деревянный мост с неизвестной грузоподъемностью — это фатальный риск.

## Архитектура обработки неизвестных мостов (Warn Mode)

Вместо жесткого запрета проезда (Strict Mode), который сделает невозможной навигацию в странах третьего мира (так как маршруты будут прерываться у каждого моста), мы применяем **Warn Mode**.

### Алгоритм Warn Mode
1.  **Детектирование:** Во время построения графа (Graph Building) бекенд помечает все ребра (edges), имеющие тег `bridge=yes`, но не имеющие тега `maxweight` или `maxheight`.
2.  **Маршрутизация:** GraphHopper прокладывает основной маршрут через такие мосты, не блокируя их. 
3.  **Альтернативы (Bypass):** Параллельно GraphHopper генерирует альтернативные маршруты (Alternative Routes), в которых такие мосты блокируются. Эти маршруты могут включать переправы вброд (ford=yes) или длинные объезды.
4.  **UI Индикация:** В мобильном приложении основной маршрут с неизвестным мостом подсвечивается **желтым цветом**. Пользователю предлагаются альтернативные безопасные маршруты на выбор.
5.  **Уведомление:** Выводится системный алерт:
    > ⚠️ На основном маршруте присутствуют мосты (3 шт.) с неизвестной грузоподъемностью. Вы можете выбрать этот маршрут под свою ответственность (рекомендуется пешая разведка) или выбрать безопасный объезд (+45 км).
6.  **Конечный выбор:** Финальное решение всегда остается за пользователем. Автоматических жестких блокировок не происходит.
