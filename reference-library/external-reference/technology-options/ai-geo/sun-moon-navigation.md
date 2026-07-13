---
type: Research Evidence
title: "Солнце, луна и навигационные расчёты (Ephemeris & Geomagnetic)"
description: "Инструменты для расчёта положения солнца, золотого часа и магнитного склонения."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-geo/sun-moon-navigation"
source_path: "reference-library/external-reference/technology-options/ai-geo/sun-moon-navigation.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:28:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:ai-geo"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/ai-geo/adventure-scoring.md", "/reference-library/external-reference/world-geodata/global-geodata/light-pollution-data.md"]
tags: ["research-evidence", "reference-library", "ai-geo"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Эфемериды и навигационные расчёты

В приключенческих путешествиях расчёт астрономических событий (закат, рассвет, золотой час, фазы луны) и геомагнитных поправок (магнитное склонение) являются важной частью функциональности.

## 1. SunCalc (библиотека)

[SunCalc](https://github.com/mourner/suncalc) — компактная JS-библиотека (работает оффлайн на устройстве), рассчитывающая:
*   Точное время восхода, заката, сумерек, золотого и синего часа.
*   Азимут и высоту солнца/луны для любой точки и даты.
*   Фазы и освещённость луны.

**Почему важно:** Параметр `sunset_alignment` в формуле adventure scoring использует данные SunCalc, чтобы прокладывать маршрут так, чтобы пользователь оказался на панорамной точке именно к закату.

## 2. NOAA WMM API (магнитное склонение)

[NOAA Geomagnetic Calculators](https://www.ngdc.noaa.gov/geomag/calculators/magcalc.shtml) — REST API на основе World Magnetic Model (WMM), возвращающий магнитное склонение по координатам.

*   **Зачем:** Компас мобильного устройства показывает магнитный, а не истинный север. Поправка (declination) необходима для корректного наведения пользователя при навигации по азимуту, особенно в высоких широтах.
*   **Альтернатива:** На Android — встроенный `android.hardware.GeomagneticField`. На iOS — `CLLocationManager.headingFilter` уже учитывает WMM.

## 3. Оффлайн-подход

SunCalc и WMM-коэффициенты (файл `WMM.COF`, ~15 KB) могут быть встроены напрямую в приложение, обеспечивая полный оффлайн-расчёт без обращения к API.
