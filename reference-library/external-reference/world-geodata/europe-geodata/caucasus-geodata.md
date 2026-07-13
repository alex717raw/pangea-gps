---
type: Research Evidence
title: "Грузия и Армения — геоданные Кавказа"
description: "Источники геоданных, кадастра и дорожных условий Грузии и Армении."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/caucasus-geodata"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/caucasus-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:39:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:europe-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/europe-geodata/README.md", "/reference-library/external-reference/world-geodata/europe-geodata/turkey-geodata.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Грузия и Армения — геоданные Кавказа

Кавказ — один из самых сложных и зрелищных регионов для оверлендинга. Военно-Грузинская дорога (Jvari Pass, 2395 м), Тушетия, армянские горы — всё требует знания горных перевалов и их сезонности.

---

## 🇬🇪 Грузия

### NSDI Geoportal (Национальный геопортал)

*   **URL:** [nsdi.gov.ge](https://nsdi.gov.ge)
*   **Организация:** NAPR — Национальное агентство публичного реестра.
*   **API:** RESTful API с поддержкой GeoJSON. Земельные участки, адреса, ортофото, транспортная инфраструктура.
*   **GeoNetwork:** [geonetwork.napr.gov.ge](http://geonetwork.napr.gov.ge/geonetwork) — каталог метаданных (CSW, OpenSearch).
*   **Maps.gov.ge:** [maps.gov.ge](https://maps.gov.ge) — интерактивная карта (кадастр, ортофото, топография).

### Дорожные условия

*   **GeoRoad:** [georoad.ge](http://georoad.ge) — Департамент дорог Грузии. Публикует предупреждения о закрытиях и ограничениях.
*   **API:** ❌ Публичного REST API нет. Оповещения через сайт и Facebook-страницу GeoRoad.

### ⛰️ Jvari Pass (Военно-Грузинская дорога)

*   Формально открыт круглый год, но зимой (декабрь–апрель) — частые закрытия из-за снега и лавин.
*   Ограничения зимой: обязательные цепи, запрет прицепов и фур.
*   **Мониторинг:** Только через georoad.ge и Facebook-страницу GeoRoad (нет API).

### Министерство окружающей среды

*   **GIS:** [gis.moe.gov.ge](https://gis.moe.gov.ge) — лесоуправление, охраняемые территории, почвенные карты.

---

## 🇦🇲 Армения

### Кадастровый комитет

*   **Геопортал:** [maparmenia.am](https://maparmenia.am) — Национальный геопортал.
*   **Сервисы:** WMS, WFS (OGC-совместимые). Слои: гидрография, транспорт, рельеф, кадастр.
*   **e-Cadastre:** [e-cadastre.am](https://e-cadastre.am) — электронная кадастровая система.

### Данные о дорогах

*   **API:** ❌ Публичного API нет.
*   **OSM:** [Geofabrik → Armenia](https://download.geofabrik.de/asia/armenia.html) — основной источник дорожной сети. Качество OSM для Армении — среднее.
*   **HDX:** [Humanitarian Data Exchange](https://data.humdata.org/) — очищенные датасеты дорог и зданий.

### Правовой контекст

В 2023 году принят **Закон о пространственных данных**, регулирующий сбор, обработку и обмен геоданными. При интеграции официальных данных необходимо учитывать лицензионные ограничения.

---

## Применение для обеих стран

Для Кавказа основная стратегия — OSM (Geofabrik) + краудсорсинг статуса перевалов от пользователей приложения. Геопортал Грузии (nsdi.gov.ge) используется как дополнительный кадастровый слой. Зимние закрытия перевалов кэшируются при наличии связи.
