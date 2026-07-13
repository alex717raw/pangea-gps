---
type: Research Evidence
title: "Adventure Routing Scoring Algorithm"
description: "Математические формулы и источники данных для оценки приключенческого и живописного качества внедорожных маршрутов."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/ai-geo/adventure-scoring"
source_path: "reference-library/external-reference/technology-options/ai-geo/adventure-scoring.md"
owner: "project_owner"
maintainer: "ai_mentor_skill"
audience: "coding_agent"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: low
framework_levels: [2, 5]
source_ids: ["openstreetmap-docs", "offline-map-data"]
evidence_tier: 1
related_concepts: ["/reference-library/external-reference/technology-options/routing-navigation/README.md", "/reference-library/external-reference/technology-options/ai-geo/offline-ai-routing.md"]
tags: ["routing", "scoring", "dem", "algorithm", "off-road", "weather", "research-evidence", "reference-library", "ai-geo"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Функция оценки приключенческого маршрута

Для построения маршрута, сочетающего в себе красивые виды, безопасные броды и разнообразие бездорожья, используется функция многокритериальной оптимизации (Scoring Function):

$$\text{Route Score} = w_1 \cdot S_{\text{scenic}} + w_2 \cdot S_{\text{poi}} + w_3 \cdot S_{\text{variety}} + w_4 \cdot S_{\text{sunset}} - w_5 \cdot R_{\text{weather}} - w_6 \cdot R_{\text{vehicle}} - w_7 \cdot R_{\text{fatigue}} - w_8 \cdot R_{\text{access}}$$

Где:
- \(S_{\text{scenic}}\) — оценка живописности рельефа.
- \(S_{\text{poi}}\) — плотность точек интереса.
- \(S_{\text{variety}}\) — разнообразие типов бездорожья.
- \(S_{\text{sunset}}\) — прибытие в видовые точки на закате.
- \(R_{\text{weather}}\) — погодные риски (дождь на глине, ураганный ветер).
- \(R_{\text{vehicle}}\) — риск застревания/повреждения машины.
- \(R_{\text{fatigue}}\) — усталость водителя от сложного вождения.
- \(R_{\text{access}}\) — юридический риск проезда (границы частных земель).

---

## 🏔️ Признаки живописности рельефа (Scenic Score)

Оценка рельефа рассчитывается на основе цифровых моделей высот (DEM):
1. **Превышение над местностью:** Высота текущей точки относительно окружающего радиуса 2-5 км (показывает, находится ли дорога на хребте или в ущелье).
2. **Открытость горизонта (Viewshed):** Расчет зон прямой видимости. Дороги с открытым обзором получают высокий приоритет.
3. **Близость к природным объектам:** Водоемы, вершины, скальные выходы.

---

## 🚜 Признаки бездорожья (Off-road Score)

Рассчитываются на основе тегов OpenStreetMap:
- `highway=track`
- `surface=dirt | gravel | sand | mud`
- `smoothness=bad | very_bad | impassable`
- `tracktype=grade2..grade5`
- `ford=yes` (броды)
- Уклоны дорог, рассчитанные по DEM-сетке (градация 0–5%, 5–10%, 10–15%, >15%).

---

## ⚡ Погодные риски и корректировка (Weather-aware)

Погодный риск \(R_{\text{weather}}\) динамически увеличивает штрафы для дорожного графа:
- **Глинистые грунты + дождь:** Коэффициент проходимости падает в 3-4 раза. Роутер перенаправляет машину на песчаные или гравийные дороги.
- **Гроза / Ливень в горах:** Штрафуются все ребра графа с тегом `ford=yes` (риск внезапного подъема уровня воды).
- **Снег/лед на перевалах:** Блокируются крутые подъемы без асфальтового покрытия.
