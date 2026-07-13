---
type: "query"
date: "2026-07-12T21:16:02.871176+00:00"
question: "Итоговое архитектурное решение Pangea GPS для track-first MVP"
contributor: "graphify"
source_nodes: ["Architecture Contract", "Mapbox Maps SDK v11", "Kotlin Multiplatform (KMP)", "mod-tracks", "mod-routing", "BRouter", "mod-guidance", "Regional Offline Package", "SQLite FTS5"]
---

# Q: Итоговое архитектурное решение Pangea GPS для track-first MVP

## Answer

Mapbox Maps SDK v11 используется только для мобильного отображения улиц, спутника с подписями, слоёв, камеры и офлайн-карт. Треки, региональные данные, поиск, координаты, маршрутизация и ведение принадлежат Pangea GPS и работают в общем Kotlin Multiplatform-ядре. Маршрутизация — выборочный перенос BRouter в commonMain; оригинал служит эталоном. Rust, UniFFI, GraphHopper, Ferrostar и платные Mapbox Search, Directions, Navigation и Map Matching исключены. Первая поставка приоритетно закрывает полный трековый сценарий. При общем мобильном MAU до 25 000 стоимость Mapbox Maps SDK по тарифу 2026-07-13 равна нулю, независимо от 1 000 платящих пользователей; собственные операции не имеют платы Mapbox за вызов.

## Source Nodes

- Architecture Contract
- Mapbox Maps SDK v11
- Kotlin Multiplatform (KMP)
- mod-tracks
- mod-routing
- BRouter
- mod-guidance
- Regional Offline Package
- SQLite FTS5