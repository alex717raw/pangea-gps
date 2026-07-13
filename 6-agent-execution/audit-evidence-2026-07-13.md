---
type: Audit Evidence
title: Доказательства аудита архитектурного контракта 2026-07-13
description: Матрица трассируемости уровня 2 к пунктам контракта, итоги верификации технологий по первоисточникам и поправки повторного ревью - доказательная база пакета исполнения 2026-07-13.
status: active
authority: active_context
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: 6-agent-execution/audit-evidence-2026-07-13
source_path: 6-agent-execution/audit-evidence-2026-07-13.md
owner: project_owner
maintainer: project_team
audience: coding_agent
created: "2026-07-13"
timestamp: "2026-07-13T00:00:00Z"
last_reviewed: "2026-07-13"
lifecycle: active_package
risk_scope: medium
framework_levels: [5, 6]
source_ids: [owner-goal-2026-07-13, review-round-2026-07-13, rfc-5870, supabase-storage-js-source, androidx-sqlite-bundled-source, proj-9-8-1-epsg-registry, android-kmp-library-plugin-docs]
evidence_tier: primary
related_concepts:
  - /6-agent-execution/execution-2026-07-13-architecture-audit-and-core-foundation.md
  - /5-app-skeleton-and-architecture/architecture-contract.md
  - /2-product-scope-and-execution/technical-hypotheses.md
tags: [audit-evidence, traceability-matrix, source-verification, level-6]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Доказательства аудита 2026-07-13

Приложение к [пакету исполнения](execution-2026-07-13-architecture-audit-and-core-foundation.md). Независимая верификация (independent verification) выполняется повторением ссылочных проверок этого файла.

## 1. Матрица трассируемости (уровень 2 → контракт)

Статусы: OK — покрыто исходным контрактом; FIX — пробел закрыт правкой 2026-07-13.

| # | Требование/гипотеза уровня 2 | Пункт контракта | Статус |
| --- | --- | --- | --- |
| 1 | Путешествие: начинает/завершает пользователь | §5.2 | OK |
| 2 | План версионируется; ИИ-черновик — после одобрения | §5.2, §5.7 | OK |
| 3 | Маршрут фиксирует версии данных/правил | §5.5 | OK |
| 4 | Правила участка не распространяются | §5.2 | OK |
| 5 | Пауза/сброс ведения ≠ конец путешествия/записи | §5.2, §5.3 | OK |
| 6 | Исходный трек неизменяем; правки — производные | §5.3 | OK |
| 7 | Точка/заметка: происхождение/точность/время; медиа не уничтожаются | §5.2 | FIX: неизменяемые блоки вложений |
| 8 | Рабочая карта — манифест, воспроизводима | §5.6, §6 | OK |
| 9 | Область ≠ пакет ≠ полигон измерения | §5.2 | OK |
| 10 | Офлайн-пакет: состав, лицензия, контрольная сумма, покрытие, атомарность | §5.6, §7.2 | FIX: лицензия и атрибуция |
| 11 | Полигон измерения — краткоживущее значение | §5.2 | OK |
| 12 | RouteConstraintSet нейтрален к транспорту, версионируется | §5.5 | OK |
| 13 | Синхронизация только внутри аккаунта (решение 20) | §9.3 | FIX: явная граница аккаунта |
| 14 | Обмен файлами и ссылками (O0/O2) | §9.3, `exchange` | FIX: сценарий «по ссылке» |
| 15 | Офлайн — штатное состояние | §10 | OK |
| 16 | Режимы O0–O3 | §12 | OK |
| 17 | KMP + Swift-оболочка (решения 16/18) | §3, §12 | OK (прототип 13.2.1) |
| 18 | Ограничения поставщиков | §12 | OK |
| 19 | Порт BRouter — выборочный, эталонные тесты | §8, §12 | OK (прототип 13.2.5; фикстур в репозитории нет) |
| 20 | Расширенные алгоритмы вне базового ядра | §8, §12 | OK |
| 21 | Часовые пояса: tzdb + полигоны | §12 | FIX: строка классификации добавлена |
| 22 | Оптимизация порядка целей | §12 | FIX: строка классификации добавлена |
| 23 | Собственный GuidanceEngine | §8, §12 | OK (прототип 13.2.6) |
| 24 | Погода/астрономия/WMM | §12, `environment` | OK (отклонена из графа) |
| 25 | Поиск FTS5 офлайн; Photon/Nominatim онлайн | §12 | OK (прототип 13.2.4) |
| 26 | Высота из DEM для карточки точки | §4 `geodata` | FIX: высотные выборки добавлены |
| 27 | Треки: RDP, R*Tree, раскраска | §12 | OK (прототип 13.2.7) |
| 28 | Заметки + речь + EXIF | §12, `notes` | OK (отклонена из графа) |
| 29 | SQLite, ревизии, конфликтная копия; без CRDT | §7, §12 | FIX (ревью): кандидат до прототипа 13.2.3, владение соединениями |
| 30 | Mapbox сейчас / сменный рендерер позже | §6, §12 | OK (прототип 13.2.2) |
| 31 | Детерминированные координаты + PROJ | §5.4, §12 | OK (базовый парсер принят; датумы — прототип 13.2.9) |
| 32 | ИИ-контуры и App Intents | §12, `ai-orchestration` | OK (отклонена из графа) |
| 33 | Ktor API + заменяемое облако | §9, §12 | OK (прототип 13.2.8) |
| 34 | Подпись пакета в конвейере (офлайн-поиск §3) | §7.2 | FIX (ревью): проверка подписи при активации |
| 35 | Сессия аутентификации | §9.1 | FIX (ревью): платформенный адаптер, безопасность отложена решением 19 |
| 36 | Канонические форматы и парсер координат (§5–§9 спецификации) | §5.4 + реализация `coordinates` | OK |

## 2. Верификация технологий по первоисточникам

| Утверждение | Итог | Первоисточник |
| --- | --- | --- |
| Kotlin 2.4.0 стабилен; Objective-C-граница — производственный путь; Swift Export — Alpha | Подтверждено | kotlinlang.org (releases, native-objc-interop, native-swift-export) |
| Compose Multiplatform 1.11.1; iOS стабилен; interop в обе стороны | Подтверждено | JetBrains docs/blog |
| Gradle для Kotlin 2.4.0 — до 9.5.0; AGP 8.5.2–9.1.0 | Подтверждено | multiplatform-compatibility-guide |
| Room KMP (2.8.4) и `room3` (3.0.0) — разные поколения/пакеты; KSP | Подтверждено; выбор поколения — прототип 13.2.3 | developer.android.com/jetpack/androidx/releases/room, /room3 |
| `BundledSQLiteDriver`: FTS5 и RTree включены | Подтверждено исходником: флаги `-DSQLITE_ENABLE_FTS5`, `-DSQLITE_ENABLE_RTREE` (и `SQLITE_THREADSAFE=2`) | android.googlesource.com …/sqlite/sqlite-bundled/build.gradle |
| Открытие только для чтения: `open(fileName, flags)`, `SQLITE_OPEN_READONLY` | Подтверждено | androidx.sqlite reference/release notes |
| Mapbox Maps SDK Android/iOS v11.26.0; лимит 750 — накопительные уникальные тайл-паки; офлайн без автообновления; передача запрещена ToS | Подтверждено | docs.mapbox.com offline guides |
| Ktor 3.5.1: клиентские движки OkHttp/Darwin; сервер JWT/JWKS (JwkProvider, issuer/audience/expiry) | Подтверждено | ktor.io/docs |
| Supabase Auth: JWKS `/auth/v1/.well-known/jwks.json`; ES256 рекомендован; EdDSA «скоро» | Подтверждено | supabase.com/docs signing-keys |
| Supabase Storage: подписанная ссылка скачивания — срок задаётся `expiresIn`; **подписанная ссылка загрузки — 2 часа**; TUS-сессия — до 24 часов | Подтверждено (поправка ревью 2026-07-13) | storage-js исходник (JSDoc createSignedUploadUrl), docs resumable-uploads |
| Прямое подключение внешнего сервера к Supabase Postgres (direct/Supavisor) | Подтверждено | docs connecting-to-postgres |
| Realtime не гарантирует доставку → только необязательное ускорение | Подтверждено | docs realtime |
| PROJ 9.8.1: NTv2/GeoTIFF-сетки + CDN; для СК-42 сеточные операции в реестре есть лишь регионально (EPSG:10964, `qazgrid_kz.gsb`), сетки нет в poставке `proj-data`/CDN; базовый путь — Гельмерт | Подтверждено (уточнение ревью) | proj.org; OSGeo/PROJ data/sql/grid_transformation.sql:1857 |
| BRouter: MIT; Java/Android; RD5 5×5° задан исходником; lookups.dat связан мажорной версией; no-go/повороты/высоты/голосовые подсказки; частичная загрузка | Подтверждено | github.com/abrensch/brouter (LICENSE, docs, PhysicalFile.java) |
| GPX 1.1 lat/lon-атрибуты; KML lon,lat[,alt]; GeoJSON RFC 7946 lon,lat WGS84; GeoPackage OGC 1.4 | Подтверждено | topografix, OGC, RFC 7946 |
| RFC 5870: широта `1*2DIGIT`, долгота `1*3DIGIT`, высота `1*DIGIT` (все с дробной частью `1*DIGIT`); порядок `crs → u → расширения`; `pname=labeltext`; `pvalue=1*paramchar` c `%HH` | Подтверждено (поправка ревью; парсер приведён к грамматике) | rfc-editor.org/rfc/rfc5870 §3.3 |
| Плагин Android KMP: `com.android.kotlin.multiplatform.library`, версия = AGP; DSL `android {}` (AGP ≥ 8.12) | Подтверждено | developer.android.com/kotlin/multiplatform/plugin |

## 3. Поправки повторного ревью (2026-07-13), применённые в этом пакете

1. Публичная граница `ParsedCoordinate` типизирована: `Altitude?`/`AccuracyRadius?` вместо `Double?`; единицы переведены с value-классов на обычные классы (экспорт в Objective-C/Swift; нормализация `-0.0`; согласованные equals/hashCode).
2. `GeoUriParser` приведён к полной грамматике RFC 5870 (лимиты цифр, порядок и грамматика параметров, `%HH`, конечность чисел) с отрицательными тестами.
3. Добавлены Android-цель (плагин Android KMP, AAR, host-тесты) и iOS-фреймворк `GpsboxCore` (static, `export(:foundation)`) со Swift-смоуком импорта.
4. Ворота §13.1 ужесточены: все скоупы объявления зависимостей (включая `compileOnly`), точный белый список артефактов, скан импортов по доменному `commonMain`; работоспособность доказана отрицательными прогонами (инъекция запрещённого импорта и `commonMainCompileOnly`-зависимости → обе задачи падают; после отката — зелёные).
5. Контракт: хранение переформулировано как кандидат до прототипа 13.2.3 (включая выбор поколения Room и владение соединениями); добавлена проверка подписи пакета; порт «защищённого хранилища секретов» удалён, сессия аутентификации отнесена к платформенному адаптеру с явной ссылкой на отложенное решение 19 по безопасности.
6. Явный `+` против `S`/`W` — конфликт (не разрешается молча); переводы строк — разделители; конечная пунктуация после `geo:` в тексте обрабатывается одной повторной попыткой.
