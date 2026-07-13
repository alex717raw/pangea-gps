---
type: Research Evidence
title: "Скандинавские геоданные (Nordic National Mapping)"
description: "Открытые геопорталы Норвегии, Швеции и Финляндии для топографии и навигации."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/nordic-geodata"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/nordic-geodata.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:34:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:europe-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/cartography/README.md", "/reference-library/external-reference/world-geodata/europe-geodata/README.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Скандинавские национальные геопорталы

Скандинавские страны — мировые лидеры по открытости геоданных. Их национальные картографические службы предоставляют бесплатные API с топографическими картами, рельефом и кадастром. Качество значительно выше, чем OSM в тех же регионах.

## 1. Норвегия — Kartverket (Geonorge)

*   **Портал:** [geonorge.no](https://www.geonorge.no) — национальный геопортал.
*   **API:** WMS, WFS, OGC-совместимые сервисы. Топографические карты N50–N5000, DEM (цифровая модель рельефа), дорожная сеть, границы.
*   **Лицензия:** CC BY 4.0 — бесплатно для коммерческого и некоммерческого использования.
*   **GitHub:** [github.com/kartverket](https://github.com/kartverket) — инструменты и библиотеки для формата SOSI.

## 2. Швеция — Lantmäteriet

*   **Портал:** [lantmateriet.se](https://www.lantmateriet.se) — API-портал.
*   **API:** Требует Consumer Key / Secret → Access Token. Топография, кадастр, высоты, ортофото.
*   **Лицензия:** CC0 (большая часть) — фактически Public Domain.
*   **INSPIRE:** Данные доступны через [geodata.se](https://www.geodata.se/geodataportalen).

## 3. Финляндия — Maanmittauslaitos (NLS)

*   **Портал:** [avoin-paikkatieto.maanmittauslaitos.fi](https://avoin-paikkatieto.maanmittauslaitos.fi/) — API-ключи.
*   **API:** OGC API Features, WMTS, WCS. Топографическая база, геокодинг, высотная модель.
*   **Геопортал:** [Paikkatietoikkuna](https://kartta.paikkatietoikkuna.fi/) — построен на open-source фреймворке Oskari.

## Применение

Скандинавские тайлы используются как альтернативный (и более точный) базовый слой вместо стандартного MapTiler/Mapbox в зонах покрытия Норвегии, Швеции и Финляндии. Особенно ценны для хайкинга и грунтовых дорог в лесах.
