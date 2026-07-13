---
type: Research Evidence
title: "Индонезия — геоданные (Indonesia Geodata)"
description: "Обзор картографии в Индонезии, инициативы One Map Policy, Геопортала 2.0 и особенностей треков в джунглях для оверлендинга."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/se-asia-geodata/indonesia-geodata"
source_path: "reference-library/external-reference/world-geodata/se-asia-geodata/indonesia-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:se-asia-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/se-asia-geodata/README.md"]
tags: ["research-evidence", "reference-library", "se-asia-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Индонезия — геоданные и 4x4

Индонезия, как огромный архипелаг с густыми джунглями и вулканическим рельефом, представляет уникальные вызовы для оффлайн-навигации. Официальные ГИС-системы страны ориентированы на кадастр, а не на навигацию.

## 1. Государственные инициативы (NSDI)

### One Map Policy (Kebijakan Satu Peta) и Geoportal 2.0
*   Правительство Индонезии запустило масштабную инициативу **One Map Policy** для унификации всех пространственных данных различных министерств на одной платформе с масштабом 1:50 000.
*   **Цель:** Разрешение конфликтов землепользования (лесные концессии, добыча полезных ископаемых, плантации пальмового масла).
*   **Применимость для оверлендинга:** Официальный геопортал (one-map.go.id) **не подходит** в качестве навигационной базы для 4x4. Он полезен исключительно для проверки "legal status" (легальности) нахождения на территории (не является ли лес закрытым заповедником или частной концессией).

## 2. Данные для маршрутизации и 4x4

1.  **Зависимость от OpenStreetMap (OSM):** OSM является главным и наиболее точным вектором для индонезийских дорог, так как активно обновляется местным комьюнити и гуманитарными проектами (например, во время стихийных бедствий). 
2.  **Грунтовые и лесовозные дороги:** Огромное количество оффроуд-маршрутов на Суматре, Яве и Калимантане (Борнео) представляют собой бывшие или действующие лесовозные дороги. Официально они часто не картографируются агентством BIG (Badan Informasi Geospasial).
3.  **Локальные комьюнити:** В Индонезии крайне развита культура оффроуда. Реальные треки (GPX) и данные о проходимости рек часто можно получить только через локальные клубы (IOF - Indonesia Off-Road Federation) и их форумы. 

## 3. Выводы для архитектуры
*   Для Индонезии наш движок должен опираться строго на граф OSM.
*   Крайне важен слой **паромов (ferry routes)**, так как перемещение между тысячами островов на автомобиле невозможно без учета паромных переправ (ASDP Indonesia Ferry), расписание которых часто меняется из-за погоды. *(см. [Нюансы маршрутизации: Паромы](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#5-паромы-ferries--barcazas-как-узкое-горлышко))*
