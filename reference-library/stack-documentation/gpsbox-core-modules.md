---
type: Stack Documentation
title: Ядро GPSBOX - модули foundation и coordinates
description: Первая часть фактически построенного стека - Kotlin Multiplatform каркас gpsbox с модулями foundation (координата WGS 84 и типизированные единицы) и coordinates (канонические форматы и детерминированный парсер).
status: stable
authority: stable_contract
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: reference-library/stack-documentation/gpsbox-core-modules
source_path: reference-library/stack-documentation/gpsbox-core-modules.md
owner: project_team
maintainer: project_team
audience: coding_agent
created: "2026-07-13"
timestamp: "2026-07-13T00:00:00Z"
last_reviewed: "2026-07-13"
lifecycle: durable_policy
risk_scope: medium
framework_levels: [5, 6]
source_ids: [architecture-contract, offline-search-coordinate-contract, kotlin-2-4-0-official, gradle-9-5-0-official, rfc-5870]
evidence_tier: primary
related_concepts:
  - /5-app-skeleton-and-architecture/architecture-contract.md
  - /2-product-scope-and-execution/offline-search-and-coordinate-input-v2.md
tags: [stack-documentation, gpsbox-core, kotlin-multiplatform, coordinates, foundation-module]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Ядро GPSBOX: модули `foundation` и `coordinates`

Документ описывает фактически существующий код в каталоге `gpsbox/` репозитория.
Границы модулей заданы [архитектурным контрактом](../../5-app-skeleton-and-architecture/architecture-contract.md) (§4);
поведение координат — [спецификацией офлайн-поиска и ввода координат](../../2-product-scope-and-execution/offline-search-and-coordinate-input-v2.md) (§5–§9).

## Каркас

- Kotlin Multiplatform, Kotlin 2.4.0, Gradle 9.5.0 (wrapper с зафиксированной SHA-256 дистрибутива), JVM toolchain 21.
- Цели: `jvm`, `android` (плагин `com.android.kotlin.multiplatform.library`, AGP 9.1.0, compileSdk 36,
  minSdk 24 — технический минимум библиотеки; продуктовый `minSdk` приложения утверждает владелец),
  `iosArm64`, `iosSimulatorArm64`. Обе библиотеки собираются в AAR; host-тесты Android гоняют общий
  набор тестов на JVM Android-варианта. Путь к SDK — `gpsbox/local.properties` (не коммитится).
- iOS-поставка: статический фреймворк `GpsboxCore` (модуль `coordinates`, `export(:foundation)`) —
  Objective-C-совместимая граница контракта §3.3; импорт из Swift проверен смоук-тестом
  (компиляция и выполнение на симуляторе).
- Внешних зависимостей нет: только стандартная библиотека Kotlin и `kotlin-test` в тестах.
- `explicitApi()` включён в обоих модулях.
- Механические проверки границ (контракт §13.1.1–13.1.2) встроены в сборку и входят в `check`:
  - `checkDependencyBoundaries` — объявленные зависимости каждого модуля во **всех** скоупах
    (implementation/api/compileOnly/runtimeOnly и KMP-вариантах) сверяются с таблицей разрешённых
    и точным белым списком артефактов (`kotlin-stdlib*`, `kotlin-test*`);
  - `checkForbiddenImports` — в доменном `commonMain` запрещены импорты Mapbox, Ktor, AndroidX,
    Android, Compose, Firebase, supabase-kt, `platform.*`, `kotlinx.cinterop`, `java.*`, `javax.*`;
  - работоспособность обеих задач доказана отрицательными прогонами (см. пакет исполнения 2026-07-13).

## Модуль `foundation` (`org.pangeagps.foundation`)

- `Coordinate` — каноническая координата WGS 84 (контракт §5.1): широта `-90..90`, долгота `-180..180`
  включительно, `NaN`/бесконечность недопустимы, `-0.0` нормализуется в `0.0`. Долгота `180` и `-180` —
  различные хранимые значения одного меридиана. Конструктор бросает `IllegalArgumentException`,
  `createOrNull` — безопасная фабрика для данных извне.
- Типизированные единицы (контракт §5.1): `Distance` (метры, неотрицательное),
  `Altitude` (метры, допускает отрицательные), `Speed` (м/с, неотрицательная, конверсия км/ч),
  `Bearing` (градусы `[0, 360)` по часовой от севера, нормализующая фабрика `Bearing.of`, не упорядочен),
  `AccuracyRadius` (метры, неотрицательный). Реализованы обычными классами, а не value-классами:
  value-классы не экспортируются в Objective-C/Swift, а их автогенерируемые equals/hashCode
  несогласованы на `-0.0`. Конструкторы проверяют конечность/диапазон и нормализуют `-0.0` в `0.0`;
  equals/hashCode согласованы по значению.

## Модуль `coordinates` (`org.pangeagps.coordinates`)

Зависит только от `foundation`.

- `CanonicalCoordinateFormatter` + `CanonicalCoordinateFormat` (DD/DDM/DMS) — канонический вывод по §6:
  7 цифр широты и 8 долготы, ведущие/конечные нули, разделитель `.`, символы `°`/`′`/`″`, широта раньше
  долготы, каждый формат округляется независимо от исходного значения целочисленным масштабированием
  (переносы `60.000′` и `60.0″` выполняются автоматически). Режим округления — «половина от нуля»
  по модулю; полушарие вычисляется после округления, поэтому округлённый ноль всегда `N`/`E`.
- `CoordinateInputParser` — детерминированный разбор по §7–§8: DD (знак или полушария), DDM, DMS,
  `geo:` URI и координаты внутри текста (включая перевод строки как разделитель и конечную
  пунктуацию после `geo:`-токена). `geo:` реализован по полной грамматике RFC 5870 §3.3:
  широта `1*2DIGIT`, долгота `1*3DIGIT`, порядок параметров `crs → u → расширения`,
  `pname`/`pvalue` c проверкой `%HH`, конечность чисел; `crs` ≠ `wgs84` отклоняется.
  Две гипотезы десятичного разделителя; результат принимается только при численно единственной
  интерпретации. Перестановка осей, множественные интерпретации и несколько координат в тексте
  возвращаются как `NeedsUserChoice`; ошибки типизированы (`CoordinateParseError`); явный `+`
  конфликтует с полушариями `S`/`W` и не разрешается молча.
  Метаданные результата (`ParsedCoordinate`): исходный формат, применённый порядок осей, признак
  перестановки, высота (`Altitude?`) и неопределённость (`AccuracyRadius?`) из `geo:` URI —
  неразмеченных чисел на публичной границе нет (§5.1).
  Порядок «долгота, широта» применяется только по явному параметру `declaredAxisOrder`
  (внешние контракты форматов), сам парсер порядок не выбирает.
  Внутренняя структура разбора пары разделена по границе «лексер против парсера»:
  `CoordinateLexer` (без зависимостей от домена) распознаёт структуру токенов →
  `CoordinateAssembler` придаёт смысл (широта/долгота, диапазоны, конфликты); порядок фаз задаёт
  тонкий конвейер `CoordinateComponentScanner`. Форматы вне широты/долготы (UTM, MGRS, Plus Codes)
  в этот конвейер не входят (решение уровня 2, §13) и подключаются отдельными конвертерами.
- UTM/MGRS/Plus Codes не входят в парсер (решение уровня 2, §13 спецификации) и подключаются
  отдельными явными конвертерами, когда будут утверждены.

## Проверка

Из каталога `gpsbox/` (JDK 21; путь к Android SDK — в `local.properties`):

```bash
./gradlew jvmTest checkDependencyBoundaries checkForbiddenImports   # обязательный быстрый гейт
./gradlew testAndroidHostTest                                       # общий набор тестов на Android-JVM
./gradlew check                                                     # + симуляторные тесты iOS (нужен рантайм симулятора)
./gradlew assemble                                                  # AAR обоих модулей + фреймворки GpsboxCore
```

Тесты кодируют приёмочные случаи §12 (6–13) спецификации координат и грамматику RFC 5870:
границы `0/90/180`, переносы округления, фиксированное число цифр, `-0`/`NaN`/бесконечность/вне
диапазона, конфликты знака и полушария (включая явный `+` против `S`/`W`), переставленные оси,
типографика, десятичная запятая и переводы строк, строгий `geo:` URI (цифры, порядок и грамматика
параметров, `%HH`).
