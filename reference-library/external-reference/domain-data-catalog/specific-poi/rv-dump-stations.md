---
type: Research Evidence
title: "Сливные станции для автодомов (RV Dump Stations)"
description: "Архитектура поиска точек слива серых и черных вод для RV и Vanlife."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/domain-data-catalog/specific-poi/rv-dump-stations"
source_path: "reference-library/external-reference/domain-data-catalog/specific-poi/rv-dump-stations.md"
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
tags: ["rv", "vanlife", "dump station", "black water", "grey water", "osm", "research-evidence", "reference-library", "specific-poi"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Сливные станции для автодомов (RV Dump Stations)

Огромная часть оверлендинга, особенно в Северной Америке и Европе, представлена автодомами (RV) и переоборудованными фургонами (Vanlife). Утилизация "серой" (вода из раковины) и "черной" (туалет) воды в лесу строго запрещена и вредит экологии. Поиск легальных станций слива — постоянная задача.

## Первоисточники данных

### 1. OpenStreetMap (Глобально)
OSM является превосходным агрегатором станций утилизации, особенно в Европе.
*   **Основной тег:** `amenity=sanitary_dump_station`

Приложение должно парсить и отображать в UI дополнительные (Secondary) теги, чтобы пользователь понимал тип станции:
*   `sanitary_dump_station:gravity=yes/no` (Стандартный слив самотеком в решетку)
*   `sanitary_dump_station:suction=yes/no` (Требуется ли насос-откачка — чаще встречается на лодочных маринах, но бывает и для RV)
*   `sanitary_dump_station:chemical_toilet=yes/no` (Принимает ли станция кассеты биотуалетов типа Thetford/Porta Potti — критично для Vanlife в Европе)

### 2. Муниципалитеты (Северная Америка)
В США и Канаде бесплатные dump stations часто расположены на rest areas (зонах отдыха на трассах) или при очистных сооружениях (Water Treatment Plants). Часто эти данные открыты в GIS-порталах штатов.

## Социальный аспект (UGC)

Как и с любой инфраструктурой для путешественников, станции часто ломаются или закрываются на зиму.
Карточка Dump Station в приложении должна поддерживать микро-репорты:
*   👍 Работает (Working)
*   👎 Засорено/Закрыто (Clogged / Closed)
*   ❄️ Закрыто на зиму (Winterized)

Пользователи должны видеть метку времени последней проверки: *"Успешный слив подтвержден другим путешественником 2 дня назад"*.
