---
type: Research Evidence
title: "Европейские лавинные сервисы (EAWS / Varsom / Lawinen)"
description: "API лавинных прогнозов для Альп, Скандинавии и Исландии."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/world-geodata/europe-geodata/eu-avalanche-services"
source_path: "reference-library/external-reference/world-geodata/europe-geodata/eu-avalanche-services.md"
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
related_concepts: ["/reference-library/external-reference/world-geodata/north-america-geodata/usa-avalanche-forecast.md", "/reference-library/external-reference/world-geodata/europe-geodata/README.md"]
tags: ["research-evidence", "reference-library", "europe-geodata"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Европейские лавинные сервисы

В Европе лавинные прогнозы стандартизированы через EAWS (European Avalanche Warning Services). Данные доступны в машинночитаемых форматах (JSON/XML CAAML v6).

## 1. Avalanche.report (EAWS / Euregio)

*   **Покрытие:** Альпийский регион (Тироль, Зальцбург, Южный Тироль, Тренто и др.).
*   **Открытые данные:** JSON и CAAML v6 XML бюллетени.
*   **Эндпоинт:** `https://static.avalanche.report/bulletins/latest/EUREGIO_de_CAAMLv6.json`
*   **GitLab:** [gitlab.com/eaws/eaws-regions](https://gitlab.com/eaws/eaws-regions) — полигоны зон прогнозирования.

## 2. Varsom (Норвегия — NVE)

*   **Покрытие:** Вся территория Норвегии (снег, паводки, оползни).
*   **API v5:** [api.regobs.no/v5](https://api.regobs.no/v5) — лавинные бюллетени и наблюдения (Regobs).
*   **Аутентификация:** Чтение открытое; запись наблюдений требует OAuth2 (NVE account).

## 3. SLF / WSL (Швейцария)

*   **Покрытие:** Швейцарские Альпы.
*   **Data Service:** Институт исследования снега и лавин (WSL/SLF) предоставляет данные метеостанций и снежного покрова через специализированный портал данных.

## Применение

Лавинные полигоны из EAWS и Varsom интегрируются в оверлей карты. При уровне опасности ≥ 3 (Considerable) зоны маркируются красным, а маршруты через них штрафуются в adventure scoring.
