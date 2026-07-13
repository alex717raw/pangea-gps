---
type: Research Evidence
title: "Западная Африка — геоданные (West Africa Geodata)"
description: "Обзор ГИС-порталов, NSDI и состояния открытых данных в странах Западной Африки (Нигерия, Сенегал, Буркина-Фасо и др.)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/africa-geodata/west-africa-geodata"
source_path: "reference-library/external-reference/world-geodata/africa-geodata/west-africa-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:africa-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/africa-geodata/README.md"]
tags: ["research-evidence", "reference-library", "africa-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Западная Африка — геоданные

Западная Африка насчитывает 16 государств (Бенин, Буркина-Фасо, Кабо-Верде, Гамбия, Гана, Гвинея, Гвинея-Бисау, Кот-д'Ивуар, Либерия, Мали, Мавритания, Нигер, Нигерия, Сенегал, Сьерра-Леоне, Того). Регион активно развивает геоинформационные системы при поддержке ООН (UNECA) и Африканского банка развития (AfDB).

## Ключевые страны и их геоинфраструктура (NSDI)

### 1. Нигерия 🇳🇬
*   Нигерия является одним из лидеров региона по внедрению NSDI.
*   **Nigeria GeoPortal:** Развернут на базе ArcGIS Hub, этот портал служит "единым окном" для доступа к правительственным и кадастровым слоям.
*   Дорожный граф (OSM) в Нигерии детализирован лучше большинства соседей благодаря активному локальному комьюнити мапперов.

### 2. Сенегал 🇸🇳
*   **Senegal Data Portal:** Поддерживается инициативой Open Data for Africa (AfDB), содержит множество демографических и статистических датасетов.
*   **BaseGéo / ANSD:** Национальное агентство по статистике (ANSD) управляет порталом микро-данных и архивными ГИС-слоями. 
*   Сенегал также имеет отдельный хаб в рамках **Africa GeoPortal**, где публикуются экологические карты и мониторинг береговой линии.

### 3. Буркина-Фасо 🇧🇫 и Мали 🇲🇱
*   Эти страны имеют действующие рабочие группы по созданию Национальной инфраструктуры пространственных данных (NSDI).
*   В связи с вопросами безопасности в Сахеле, многие правительственные датасеты не публикуются в открытом доступе, и исследователям приходится полагаться на датасеты ООН (HDX).

### 4. Гана 🇬🇭 и Сьерра-Леоне 🇸🇱
*   Гана обладает развитыми порталами открытых данных, но ГИС-данные сильно фрагментированы между министерствами.
*   Сьерра-Леоне запустила **GoSL Integrated GIS Portal** для агрегации данных о ресурсах и инфраструктуре.

## Региональные ресурсы для оверлендинга
1.  **RCMRD Geoportal:** Региональный центр картографирования ресурсов (хотя в основном ориентирован на восток и юг, содержит общие датасеты для Африки).
2.  **Open Data for Africa (AfDB):** Платформа Африканского банка развития предоставляет статистические и инфраструктурные выгрузки для большинства стран ECOWAS (ЭКОВАС).
3.  **Состояние дорог:** В сезон дождей грунтовые дороги в Гвинее, Кот-д'Ивуаре и Нигерии размываются. Ни один местный API не дает актуальной информации о проходимости лесных дорог. Единственный выход — использование спутниковых снимков (Sentinel-1/2) для ИИ-предсказания затоплений или краудсорсинг (сообщения от других оверлендеров).
