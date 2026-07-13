---
type: Research Evidence
title: "Питьевая вода (Potable Water via OSM)"
description: "Архитектура извлечения и рендеринга данных о питьевой воде из OpenStreetMap (Overpass API)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/specific-poi/potable-water-osm"
source_path: "reference-library/external-reference/domain-data-catalog/specific-poi/potable-water-osm.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:specific-poi"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/domain-data-catalog/specific-poi/README.md"]
tags: ["water", "osm", "overpass", "potable", "overlanding", "research-evidence", "reference-library", "specific-poi"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Питьевая вода (Potable Water via OSM)

Глобальных корпоративных API для питьевой воды не существует (за исключением региональных правительственных реестров в США/ЕС). Первоисточником глобальных данных о питьевой воде де-факто является сообщество **OpenStreetMap (OSM)**.

## Интеграция с Overpass API

Для получения данных о воде наше приложение (или наш бэкенд, агрегирующий данные в MBTiles) должно использовать Overpass API.

### Целевые теги (OSM Tags)
Мы парсим следующие комбинации тегов для извлечения водных POI:

1.  **`amenity=drinking_water`** (Основной тег для питьевых фонтанчиков и общественных кранов).
2.  **`amenity=water_point`** (Точки забора воды большого объема, критично для залива 100-литровых баков в автодомах через шланг).
3.  **`man_made=water_tap` + `drinking_water=yes`** (Уличные краны, часто встречаются на кладбищах в Европе или у мечетей на Ближнем Востоке).
4.  **`natural=spring` + `drinking_water=yes`** (Природные родники. Если `drinking_water=unknown`, выводить с предупреждением).

## Архитектура фильтрации в UI

Качество воды в диких условиях — вопрос безопасности. В UI приложения каждая точка воды должна иметь индикатор "Уровня доверия" (Trust Level), основанный на UGC (пользовательских отчетах).

### Паттерн "Уведомление об очистке"
Если точка имеет тег `natural=spring` или находится в регионе с низким качеством водопроводной воды (определяется по Geo-Fence), приложение обязано выводить системное предупреждение:
> ⚠️ **Требуется очистка:** Даже безопасные на вид источники в этом регионе могут содержать патогены. Рекомендуется использовать встроенный осмос, УФ-очиститель или кипячение.

## Архитектура кэширования
Поскольку вода нужна в оффлайне, все водные POI в радиусе 500 км от пользователя или вдоль его сохраненного маршрута должны предварительно скачиваться в локальную базу (SQLite/Room/CoreData) устройства.
