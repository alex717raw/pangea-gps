---
type: Research Evidence
title: "Австралия — Аутбэк и геоданные (Australia Geodata)"
description: "Обзор инфраструктуры пространственных данных (ASDI), Digital Atlas of Australia и данных для оверлендинга (Hema Maps, ExplorOz, OSM)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/australia-geodata/australia-outback-geodata"
source_path: "reference-library/external-reference/world-geodata/australia-geodata/australia-outback-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:australia-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/australia-geodata/README.md"]
tags: ["research-evidence", "reference-library", "australia-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Австралия — Аутбэк и геоданные

Австралия является одним из глобальных лидеров как в области государственного ГИС-регулирования, так и в индустрии оверлендинга (4x4). Езда по Аутбэку требует идеального планирования топлива, воды и учета закрытия дорог.

## 1. Государственные ГИС-порталы (ASDI)

В Австралии действует **ASDI (Australian Spatial Data Infrastructure)**, поддерживаемая советом ANZLIC.
*   **Digital Atlas of Australia / NationalMap:** Главный агрегатор пространственных данных страны. Заменил собой старый NationalMap. Позволяет визуализировать слои земельного кадастра, инфраструктуры и природных зон.
*   **Geoscience Australia (GA):** Главное геологическое и картографическое ведомство. Предоставляет доступ к высокоточным данным через WMS/WFS-сервисы (полезно для интеграции DEM-моделей рельефа в наше приложение).
*   **National Freight Data Hub:** Важнейший API для маршрутизации. Собирает данные о ремонтах, ограничениях по весу и **закрытиях дорог** от всех штатов в единый стандартизированный поток.

## 2. Региональные данные о закрытии дорог

Закрытие грунтовых дорог (unsealed roads) из-за дождей — обычная практика в Австралии, нарушение которой ведет к огромным штрафам (road damage). Каждое правительство штата имеет свой портал:
*   **South Australia:** Департамент инфраструктуры (DIT) и портал *Outback Road Warnings*.
*   **Queensland:** *QLDTraffic* отдает разработчикам GeoJSON-фиды с перекрытиями дорог и опасностями (flood warnings).
*   **Western Australia:** *Main Roads WA* содержит открытые данные по удаленным трассам Пилбары и Кимберли.

## 3. Коммерческие и открытые источники для 4x4

1.  **Hema Maps:** Стандарт индустрии в Австралии. Это коммерческие, "проверенные экспедициями" растровые карты. Интегрировать сырые векторы Hema в наше приложение невозможно из-за лицензий и закрытых форматов (например, OZF4 для OziExplorer).
2.  **ExplorOz (EOTopo):** Гибридный подход. Они используют базу OpenStreetMap, но накладывают поверх нее собственные треки и метаданные (кемпинги, сложность трасс).
3.  **OpenStreetMap (OSM):** Для нашего продукта это единственный бесплатный и юридически чистый источник векторных графов. Австралийское сообщество OSM активно обновляет теги покрытия (`surface=unpaved`, `sand`, `gravel`) и требования полного привода (`4wd_only=yes`).

## Применение для маршрутизатора
Маршрутизатор для Аутбэка должен:
1.  Уметь читать и парсить GeoJSON-фиды от штатов (QLDTraffic, SA Outback Roads), чтобы автоматически накладывать "красные кресты" (закрыто) на граф OSM в реальном времени. *(см. [Нюансы маршрутизации: Сезонные перекрытия](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#4-сезонные-перекрытия-flash-floods--winter-closures))*
2.  Штрафовать (увеличивать cost) движение по дорогам с тегом `4wd_only=yes`, если профиль транспортного средства пользователя не является полноприводным с высоким клиренсом.
