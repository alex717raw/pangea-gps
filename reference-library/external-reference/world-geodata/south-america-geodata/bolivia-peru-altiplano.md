---
type: Research Evidence
title: "Боливия и Перу — Альтиплано, Уюни и перекрытия дорог"
description: "Интеграция ГИС-данных, мониторинг перекрытий дорог (Blockades) и навигация в пустынях Боливии и Перу."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/south-america-geodata/bolivia-peru-altiplano"
source_path: "reference-library/external-reference/world-geodata/south-america-geodata/bolivia-peru-altiplano.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:south-america-geodata"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/world-geodata/south-america-geodata/README.md"]
tags: ["research-evidence", "reference-library", "south-america-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Боливия и Перу — Альтиплано и Уюни

Маршрут через пустыню Атакама (Северное Чили) на Альтиплано (Боливия), включая солончак Уюни и переход в Перу, является сложнейшим оверлендинг-испытанием из-за экстремальных высот (4000–5000 м) и политической нестабильности.

## 1. Геоданные и порталы Боливии

*   **Dateno:** Поисковая система, агрегирующая наборы геоданных с боливийских порталов (IIGEO-UMSA, SIARH).
*   **MapBiomas Bolivia:** Доступ к историческим картам земного покрова (Land Cover), сгенерированным в Google Earth Engine.
*   **HDX (Humanitarian Data Exchange):** Отличный ресурс для получения унифицированных административных границ и базовых карт.

## 2. Мониторинг перекрытий дорог (Blockades)

В Боливии и Перу главной угрозой для логистики являются не погодные условия, а социальные протесты, блокирующие основные трассы камнями на несколько дней или недель. *(см. [Нюансы маршрутизации: Социальные блокады](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#8-социальные-блокады-road-blockades--piquetes))*
*   **Официальный трекер (Боливия):** **Administradora Boliviana de Carreteras (ABC)** поддерживает интерактивную карту с цветовой кодировкой (проходимо, закрыто из-за протестов, закрыто из-за погоды).
*   **API:** Официального публичного REST API нет. Данные карты ABC загружаются через внутренние GeoJSON/ArcGIS endpoints, которые можно использовать для построения скраперов.
*   **Краудсорс:** Проекты вроде *Bolivia Blockade Tracker* часто более оперативны, чем государственные сервисы.

## 3. Навигация на солончаках (Уюни)

*   **Солончак Уюни:** Не имеет фиксированных дорог. В сухой сезон навигация идет "по азимуту" или по следам других машин. В сезон дождей солончак покрывается слоем воды, и маршрутизация возможна только по самым краям. *(см. [Нюансы маршрутизации: Экстремальное покрытие](/reference-library/external-reference/technology-options/routing-strategy/overlanding-routing-nuances.md#7-экстремальное-покрытие-deep-sand-salt-flats-corrugations))*
*   **OSM:** В OpenStreetMap основные "накатанные" колеи на солончаке размечены, но слепо доверять им в сезон дождей опасно.

## Применение

Разработка приложения для этого региона требует нестандартных решений:
1.  **Blockade Alert System:** Скрипты, парсящие карту ABC (Боливия) на предмет новых "красных" зон перекрытий, и автоматический пересчет весов графа маршрутизации, чтобы обводить пользователя вокруг заблокированных городов.
2.  **Высотный профиль (DEM):** Жесткая интеграция данных о высотах. На высоте 5000 м двигатели машин теряют до 40% мощности, а люди подвергаются горной болезни. Маршрут должен визуализировать точки высот.
