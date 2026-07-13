---
type: Execution Package
title: Аудит архитектурного контракта и первый безопасный срез ядра
description: Пакет исполнения одобренной задачи 2026-07-13 - доказательный аудит и правка архитектурного контракта, верификация технологий по первоисточникам, каркас Kotlin Multiplatform gpsbox и модули foundation/coordinates с тестами; включает ремонтный раунд по итогам независимого ревью.
status: active
authority: active_context
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: 6-agent-execution/execution-2026-07-13-architecture-audit-and-core-foundation
source_path: 6-agent-execution/execution-2026-07-13-architecture-audit-and-core-foundation.md
owner: project_owner
maintainer: project_team
audience: coding_agent
created: "2026-07-13"
timestamp: "2026-07-13T00:00:00Z"
last_reviewed: "2026-07-13"
lifecycle: active_package
risk_scope: high
framework_levels: [5, 6]
source_ids: [owner-goal-2026-07-13, review-round-2026-07-13, architecture-contract, technical-hypotheses, offline-search-coordinate-contract, official-doc-verification-2026-07-13]
evidence_tier: primary
related_concepts:
  - /5-app-skeleton-and-architecture/architecture-contract.md
  - /2-product-scope-and-execution/technical-hypotheses.md
  - /2-product-scope-and-execution/offline-search-and-coordinate-input-v2.md
  - /reference-library/stack-documentation/gpsbox-core-modules.md
  - /6-agent-execution/audit-evidence-2026-07-13.md
tags: [execution-package, architecture-audit, kmp-scaffold, coordinates-module, level-6]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Пакет исполнения: аудит контракта и первый срез ядра (2026-07-13)

## Цель и полномочия

Одобренная владельцем задача: доказательный аудит [архитектурного контракта](../5-app-skeleton-and-architecture/architecture-contract.md), его правка, верификация каждой удержанной технологии по официальной документации и реализация максимального безопасного объёма кода без опоры на отсутствующий дизайн, нерешённое продуктовое поведение и неутверждённые технологии. Запрещены: изменение продуктовой области, ветки/коммиты/пуши, секреты, внешние сервисы, деструктивные действия. После первого отчёта пакет прошёл независимое ревью (`NEEDS REPAIR`) и ремонтный раунд; поправки ревью учтены ниже.

## Итоги аудита

- Матрица трассируемости (36 позиций) и результаты верификации технологий сохранены в [доказательствах аудита](audit-evidence-2026-07-13.md); пробелы контракта закрыты правками 2026-07-13.
- Ключевые проверенные факты: Kotlin 2.4.0 (Objective-C-граница — производственный путь; Swift Export — Alpha); Compose Multiplatform 1.11.1; Room KMP 2.8.4 и `room3` 3.0.0 — разные поколения, выбор зафиксирован за прототипом 13.2.3; `BundledSQLiteDriver` — FTS5 **и RTree подтверждены флагами компиляции в исходнике AndroidX** (`-DSQLITE_ENABLE_FTS5`, `-DSQLITE_ENABLE_RTREE`); Mapbox v11.26.0 (750 — накопительные уникальные тайл-паки); Ktor 3.5.1 (JWT/JWKS); Supabase — JWKS/ES256, подписанная ссылка скачивания со сроком `expiresIn`, **подписанная ссылка загрузки — 2 часа**, TUS-сессия — до 24 часов; PROJ 9.8.1 — для СК-42 региональные сеточные операции в реестре (EPSG:10964, `qazgrid_kz.gsb`) без поставки сеток через `proj-data`/CDN, базовый путь — Гельмерт; BRouter — MIT, RD5 задан исходником, эталонные фикстуры в репозитории отсутствуют; RFC 5870 — лимиты цифр и порядок параметров реализованы в парсере.
- Граф Graphify (`graphify-out/`) засорён узлами постороннего проекта (AngelCam) и как доказательство не использовался; нужна чистая пересборка отдельной задачей.

## Классификация готовности к реализации

| Категория | Состав |
| --- | --- |
| Реализовано сейчас | Каркас KMP `gpsbox/` с целями jvm/android/iosArm64/iosSimulatorArm64; `foundation` (координата WGS 84, типизированные единицы — обычные классы с нормализацией `-0.0`); `coordinates` (канонические DD/DDM/DMS, детерминированный парсер, строгий `geo:` URI по RFC 5870); AAR обоих модулей и host-тесты Android; статический iOS-фреймворк `GpsboxCore` с экспортом `foundation`; механические ворота §13.1.1–13.1.2 во всех скоупах зависимостей |
| Прототипы (§13.2) | Kotlin/Swift/Mapbox срез; офлайн-регионы Mapbox; хранение (Room 2.x/`room3` + `BundledSQLiteDriver`, сосуществование баз, владение соединениями); офлайн-поиск; порт маршрутизации (фикстур нет в репозитории); `GuidanceEngine`; треки; протокол синхронизации; пакеты преобразований датумов |
| Заблокировано продуктом/UX | Экраны и сценарии; контракт области выпуска уровня 2; числовые бюджеты владельца; продуктовый `minSdk` приложения |
| Отложено уровнем 2 | MapLibre-этап; веб-планирование; сменный спутниковый провайдер; часовые пояса; оптимизация порядка целей; данные сообщества; UTM/MGRS-конвертеры |
| Отклонено | Rust/UniFFI; Firebase; прямой доступ клиентов к Supabase; Navigation SDK; запрещённый движок (AGENTS.md); расширенные алгоритмы в базовом `RouteEngine` |

## Изменённые файлы

- Правки документов: `5-app-skeleton-and-architecture/architecture-contract.md` (аудит + ремонт: кандидатное хранение до 13.2.3, подпись пакета, владение соединениями, откат порта секретов, сессия у платформенного адаптера); `2-product-scope-and-execution/technical-hypotheses.md` (СК-42); `AGENTS.md` (Verification); `index.md`; `0-agent-operating-layer/index.md`; `6-agent-execution/index.md`; `log.md`; `reference-library/stack-documentation/index.md`; `.gitignore` (+`local.properties`).
- Код `gpsbox/`: Gradle 9.5.0 wrapper (SHA-256 закреплена), Kotlin 2.4.0, AGP 9.1.0 (`com.android.kotlin.multiplatform.library`); модули `foundation` и `coordinates` (7 production-файлов, 4 тестовых); iOS-фреймворк `GpsboxCore` (static, export); ворота границ в корневом `build.gradle.kts`; `local.properties` (машинный путь SDK, не коммитится).
- Созданные документы: `reference-library/stack-documentation/gpsbox-core-modules.md`; `6-agent-execution/audit-evidence-2026-07-13.md`; этот пакет.
- Незакоммиченные изменения владельца (удаления архивов и вычищенного внешнего кода) не тронуты; коммиты не создавались (запрещены задачей).

## Верификация (команды и фактические результаты, финальный прогон после ремонта)

Окружение: JDK 21 (`/usr/libexec/java_home -v 21`), Xcode 26.6, Android SDK (compileSdk 36), запуск из `gpsbox/`.

| Команда | Результат |
| --- | --- |
| `python3 …/okf_lint.py --bundle . --strict` | pass, no findings (после каждой волны правок и финально) |
| `./gradlew check testAndroidHostTest assemble` (финальный сводный) | BUILD SUCCESSFUL |
| `./gradlew jvmTest` | 87 тестов, 0 падений (foundation 18, coordinates 69) |
| `./gradlew iosSimulatorArm64Test` | 87 тестов, 0 падений |
| `./gradlew testAndroidHostTest` | 87 тестов, 0 падений |
| `./gradlew assemble` | AAR: `foundation.aar`, `coordinates.aar`; фреймворки `GpsboxCore` (debug/release, iosArm64 + iosSimulatorArm64) |
| Swift-смоук: `xcrun -sdk iphonesimulator swiftc -F …/debugFramework smoke.swift` + `simctl spawn` | Компиляция без ошибок; выполнение на симуляторе: `SWIFT_SMOKE_OK` (форматтер, парсер, строгий `geo:`, типизированные высота/погрешность, единицы) |
| Отрицательная проверка ворот: инъекция `import io.ktor.client.HttpClient` в `commonMain` | `checkForbiddenImports` FAILED с точной строкой; после отката — зелёный |
| Отрицательная проверка ворот: `commonMainCompileOnly("io.ktor:ktor-client-core:3.5.1")` | `checkDependencyBoundaries` FAILED (скоуп `compileOnly` покрыт); после отката — зелёный |

До ремонта промежуточные прогоны: 78 тестов × JVM и iOS-симулятор, 0 падений. Для симуляторных прогонов созданы устройства (`xcrun simctl create "iPhone 16"/"iPhone 17" … iOS-26-2`): свежий Xcode не имел ни одного устройства; служба CoreSimulator на машине периодически зависает и требует повторной загрузки устройства.

## Independent verification (независимая верификация)

Маршрут для независимого проверяющего: повторить команды таблицы выше из `gpsbox/`; прогнать строгий OKF-линт по корню; сверить правки контракта с [доказательствами аудита](audit-evidence-2026-07-13.md) и записями `log.md`; выборочно сверить тесты `coordinates` со случаями §12 спецификации офлайн-поиска и грамматикой RFC 5870 §3.3. Проверяющий не читает `debug_log/` и архивы.

## Не сделано и почему

- Порт маршрутизации, офлайн-поиск, синхронизация, Android/SwiftUI-оболочки — прототипы §13.2; их фикстур и решений в репозитории ещё нет.
- Контракт области выпуска уровня 2 и числовые бюджеты — решения владельца.
- Полное согласование темы «безопасность» (JWT/JWKS в контракте против отложенного решения 19) — требует явного решения владельца; ремонтом зафиксирована только граница (порт секретов удалён, сессия — у платформенного адаптера).
- TestKit-тесты Gradle-ворот — заменены живой отрицательной проверкой (таблица выше); постоянная автоматизация — кандидат на отдельную задачу.
- `iosX64` не подключён (машина arm64; Intel-симулятор добавляется при необходимости CI).
- Статические анализаторы (ktlint/detekt) не выбирались — отдельное решение.
- Чистая пересборка графа Graphify — отдельная задача обслуживания.

## Следующий разрешённый шаг

Прототип 13.2.1 (вертикальный срез Kotlin/Swift/Mapbox) или закрытие контракта области выпуска уровня 2 владельцем; из кода — модуль `tracks` (инварианты §5.3) после владельческого подтверждения порядка работ.
