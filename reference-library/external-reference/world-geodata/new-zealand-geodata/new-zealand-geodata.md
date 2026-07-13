---
type: Research Evidence
title: "Новая Зеландия — геоданные (New Zealand Geodata)"
description: "Обзор открытых геоданных Новой Зеландии, порталов LINZ Data Service, DOC (Департамент охраны природы) и специфики 4x4 маршрутов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/new-zealand-geodata/new-zealand-geodata"
source_path: "reference-library/external-reference/world-geodata/new-zealand-geodata/new-zealand-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:new-zealand-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/new-zealand-geodata/README.md"]
tags: ["research-evidence", "reference-library", "new-zealand-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Новая Зеландия — геоданные и 4x4

Новая Зеландия обладает одной из лучших в мире систем открытых геоданных. Для оверлендинга и 4x4 здесь существует множество потрясающих маршрутов (особенно на Южном острове), однако главная сложность — определение **легальности доступа** (много частных земель и зон строгого экологического контроля).

## 1. Официальные правительственные порталы

### LINZ Data Service (LDS)
*   **Land Information New Zealand (LINZ)** — главный источник топографических данных (серия Topo50).
*   Портал (data.linz.govt.nz) позволяет выгружать слои "NZ Road Centrelines", которые содержат все дороги страны. Однако государственная база не делит грунтовые дороги на "проходимые" и "требующие лебедки", что делает ее недостаточной для хардкорного 4x4.

### Department of Conservation (DOC)
*   **DOC Open Spatial Data Portal** — критически важный ресурс для оверлендеров. 
*   Департамент охраны природы предоставляет данные о Public Conservation Areas, туристических тропах (Tracks) и расположении хижин (Huts). 
*   **Важно:** Многие грунтовые дороги, ведущие к DOC-хижинам, разрешены для 4x4, но могут закрываться на зиму. 

### Herenga ā Nuku (Outdoor Access Commission)
*   Предоставляет "Outdoor Access Maps".
*   Отображает уникальное для Новой Зеландии явление — **Unformed Legal Roads** (или "бумажные дороги"). Это участки земли, которые юридически являются дорогами общего пользования, но физически могут быть заросшими лесом или проходить по пастбищам. Они часто используются оффроуд-энтузиастами, но могут вызывать конфликты с фермерами. *(см. [Архитектура: Бумажные дороги и частные земли](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#1-бумажные-дороги-unformed-legal-roads-и-частные-земли))*

## 2. Коммерческие и комьюнити-источники

*   **Overland Navigator:** Локальное NZ-приложение, предоставляющее тщательно курируемую базу 4x4 треков с описанием сложности, бродов и кемпингов. Сырые векторы закрыты, но их модель показывает идеальный UX для нашего приложения.
*   **OpenStreetMap (OSM):** Как и в других регионах, OSM является базовым слоем. Новозеландское сообщество активно мапит броды (fords), брошенные пути (abandoned tracks) и сезонные перекрытия.

## 3. Выводы для архитектуры
1.  **Топология:** Необходима глубокая интеграция графа OSM с полигонами земельного кадастра LINZ. 
2.  **Слой Legal Access:** Движок должен уметь подсвечивать разницу между Public Conservation Land, Unformed Legal Roads и Private Land. Пользователь должен четко видеть, когда маршрут заходит на частную фермерскую территорию (чтобы спросить разрешения).
3.  **Слой Huts:** Обязательна интеграция POI (точек интереса) с координатами DOC Huts, так как ночевки в бэккантри Новой Зеландии строятся вокруг этой системы хижин.
