---
type: Research Evidence
title: "Африка — геоданные по регионам (Africa Geodata)"
description: "Сводный раздел об открытых геоданных, NSDI и дорожных инфраструктурах для всех 54 стран Африки, разбитых на 5 макрорегионов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/africa-geodata/README"
source_path: "reference-library/external-reference/world-geodata/africa-geodata/README.md"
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
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/world-geodata/south-america-geodata/README.md"]
tags: ["africa", "geodata", "nsdi", "gis", "sahara", "overlanding", "osm", "research-evidence", "reference-library", "africa-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Африка — геоданные по регионам (54 страны)

Африка — самый сложный континент для оффлайн-навигации. Официальные геопорталы (NSDI) развиты лишь в нескольких странах (ЮАР, Кения, Руанда, Нигерия), тогда как в других (ДРК, Ливия, ЦАР) полагаться можно исключительно на спутниковые снимки и гуманитарные выгрузки (HDX / OSM).

Ввиду огромного количества стран (54 суверенных государства), исследование разбито на 5 макрорегионов.

## Содержание раздела

| Файл | Охват стран | Ключевые хабы / Специфика |
|---|---|---|
| [north-africa-geodata.md](north-africa-geodata.md) | Алжир, Египет, Ливия, Марокко, Судан, Тунис, Западная Сахара (7) | Africa GeoPortal, пустыня Сахара, дефицит NSDI |
| [west-africa-geodata.md](west-africa-geodata.md) | Нигерия, Сенегал, Буркина-Фасо, Гана, Мали и др. (16) | Nigeria GeoPortal, BaseGéo Senegal, ECOWAS |
| [central-africa-geodata.md](central-africa-geodata.md) | ДРК, Ангола, Камерун, ЦАР, Габон и др. (9) | GRID3, CARPE, непроходимые джунгли, речные броды |
| [east-africa-geodata.md](east-africa-geodata.md) | Кения, Танзания, Уганда, Руанда, Эфиопия и др. (18) | RCMRD Geoportal, Rwanda GeoPortal, национальные парки |
| [southern-africa-geodata.md](southern-africa-geodata.md) | ЮАР, Намибия, Ботсвана, Лесото, Эсватини (5) | SASDI (ЮАР), развитый кадастр, пески (deep sand) |

## Общеконтинентальные платформы (The "Big Three")
Если вы не можете найти локальный геопортал страны, данные следует искать здесь:
1. **[Africa GeoPortal](https://www.africageoportal.com/)**: Платформа от Esri, агрегирующая официальные датасеты для правительств и исследователей.
2. **[Humanitarian Data Exchange (HDX)](https://data.humdata.org/)**: Платформа ООН (OCHA). Самый быстрый способ скачать выгрузки дорог OSM в форматах `.shp` или `.geojson` для любой африканской страны.
3. **[Open Data for Africa](https://opendataforafrica.org/)**: Инициатива Африканского банка развития (AfDB), ориентированная больше на социо-экономическую статистику, но содержащая пространственные реестры.
