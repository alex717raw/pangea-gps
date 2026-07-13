---
type: Research Evidence
title: "Данные границ земель и кадастра (Land Ownership & Parcel Data)"
description: "Анализ независимых источников кадастровых границ и статусов земель для планирования стоянок и маршрутов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/north-america-geodata/usa-land-ownership"
source_path: "reference-library/external-reference/world-geodata/north-america-geodata/usa-land-ownership.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:20:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:north-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/world-geodata/global-geodata/offline-map-data.md"]
tags: ["cartography", "land-ownership", "parcel-data", "public-lands", "blm", "regrid", "map-layers", "research-evidence", "reference-library", "north-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Данные границ земель и кадастра

При планировании поездок на бездорожье и оверлендинга критически важно понимать правовой статус земель: публичные они (открытые для посещения) или частные (проезд запрещен). Для этого используются специализированные кадастровые ГИС-источники.

---

## 1. Regrid (Parcel Data API)

Regrid — ведущий независимый коммерческий агрегатор кадастровых данных (Parcel Data) в США.

- **Покрытие:** Более 150 млн участков (свыше 99% населения США).
- **Форматы:** REST API (GeoJSON), тайлы (ArcGIS Feature Server/Mapbox Vector Tiles), bulk-загрузки (Shapefile, CSV).
- **Использование в проекте:** Предоставляет стандартизированные данные о границах участков, именах владельцев (частные лица, компании, ведомства) и почтовых адресах. Это позволяет не интегрировать ГИС-базы 3000+ отдельных округов вручную.

---

## 2. ReportAll (National Parcel Map API)

ReportAll — альтернативный независимый провайдер кадастровых границ.

- **Покрытие:** >98.5% населения США.
- **Интеграция:** RESTful API с поддержкой JSON/GeoJSON и стандартов Slippy-карт (XYZ).
- **Использование в проекте:** Удобный точечный API для быстрого получения кадастрового отчета по клику на координаты.

---

## 3. PAD-US (Protected Areas Database of the United States)

PAD-US — официальная государственная база охраняемых природных территорий США от Геологической службы (USGS).

- **Суть:** Векторный ГИС-набор данных всех земель общего пользования.
- **Категории земель:** 
  - BLM (Bureau of Land Management) — бюро управления землями (разрешен проезд и дикий кемпинг).
  - USFS (US Forest Service) — лесная служба.
  - NPS (National Park Service) — национальные парки.
  - State Parks — парки штатов.
  - Wilderness Areas / Tribal Lands — закрытые заповедники или земли индейских резерваций.
- **Использование в проекте:** Первоисточник для создания оффлайн-карты «публичных земель» (Public Lands overlay), раскрашенной по категориям владельцев. Данные полностью свободны для использования.
