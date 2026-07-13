---
type: Research Evidence
title: "Сводная оценка overlanding-аудитории"
description: "Модель оценки размера коммерческого и достижимого оверленд-сегмента по ключевым глобальным регионам."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/market-and-strategy/market/overlanding-market-report"
source_path: "reference-library/external-reference/market-and-strategy/market/overlanding-market-report.md"
owner: "project_owner"
maintainer: "project_team"
audience: "mixed"
created: "2026-07-07"
timestamp: "2026-07-07T23:10:00Z"
last_reviewed: "2026-07-07"
lifecycle: external_reference
risk_scope: medium
framework_levels: [2]
source_ids: ["competitor-tech-analysis"]
evidence_tier: 2
related_concepts: ["/reference-library/external-reference/competitor-analysis/technical-stacks/competitor-tech-analysis.md"]
tags: ["market", "report", "overlanding", "demographics", "revenue", "projections", "usa", "europe", "australia", "russia", "research-evidence", "framework-level-2"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Сводная оценка overlanding-аудитории по обсуждавшимся рынкам

## Резюме

Субтотал по рынкам, которые мы обсуждали, кроме Китая: **P50 (медианная оценка) коммерческого overlanding-adjacent сегмента (смежного монетизируемого сегмента)** составляет примерно **19,4 млн взрослых**, **реалистичный коридор P10–P90** — **13,4–26,0 млн**, **digital-first reachable audience (цифровая достижимая аудитория)** — около **12,3 млн**, а **first paying users (первые платящие пользователи)** для хорошего продукта с офлайн-картами, маршрутами и web billing (веб-оплатой) — порядка **677 тыс.** Крупнейший рынок здесь — **США+Канада**, затем **континентальная Европа**, затем **Австралия**. **Россия** по спросу выглядит большой, но по ранней монетизации существенно хуже из-за ограничений Google Play и App Store. citeturn18search6turn29search0turn35search0turn35search13turn19search3turn3search8turn36search0turn8search10turn5search1turn25search1turn25search9turn37view1turn24search7turn37view3turn16search1

Практический вывод: если цель — быстро проверить платный спрос, **первый приоритет** — **США+Канада**, **второй** — **Европа**, **третий** — **Австралия**. **ОАЭ+Саудовская Аравия** — хороший селективный премиальный тест. **Южная Африка+Намибия+Ботсвана** — нишевый, но качественный партнёрский рынок. **Россия** — только при web billing (веб-оплате) и локальных платёжных решениях; для store-only (только через магазины приложений) сценарий заметно слабее. citeturn17search0turn17search1turn17search8turn17search9turn25search1turn25search9

## Методика

Во всех строках ниже я считаю **не всех туристов**, а взрослых пользователей, которые достаточно регулярно ездят в **vehicle-based adventure trips (автопоездки с ночёвкой на машине, кемпере, 4x4, pickup (пикапе), мото)**, чтобы быть реалистичной платящей аудиторией приложения. Модель одинакова для всех рынков: сначала строится **широкий TAM (весь адресуемый рынок)** по спросу, затем выделяется **vehicle-based audience (авто-аудитория)**, затем **commercial segment P50 (монетизируемый смежный сегмент)**, затем поправка на цифровую достижимость, оплату и канал дистрибуции. Все значения ниже — **моя аналитическая оценка**, а не официальная статистика; население **18+** — округлённая оценка на базе официальной демографии и возрастной структуры. citeturn18search14turn19search0turn19search14turn20search2turn21search1turn37view3

| Регион | Независимый метод A | Независимый метод B | Почему это работает и чем проверено |
|---|---|---|---|
| Европа + Норвегия + Балканы | **Demand-side (со стороны спроса):** camping nights (кемпинговые ночёвки) по Eurostat, плюс норвежская accommodation statistics (статистика размещения) с camping sites (кемпингами). citeturn0search0turn28search4turn18search6turn29search0 | **Supply-side (со стороны парка/инфраструктуры):** парк leisure vehicles (туристической техники) по ECF и новые регистрации. citeturn0search1turn0search2 | Рынок хорошо наблюдаем и по спросу, и по технике. Двойная проверка: **park4night 10M+ installs (установок)** и **CARAVAN SALON 2025 — 269 тыс. посетителей**. citeturn23search2turn1search3 |
| Россия | **Demand-side:** официальный рост автотуризма; Минэкономразвития ожидает долю автотуристов **43%** всех поездок по РФ. citeturn5search1turn5search6 | **Supply-side:** парк SUV/кроссоверов **14,11 млн**, плюс узкое ядро RV/караванинга: **32 205 владельцев домов на колёсах**, **464 кемпинга**, **83 события**. citeturn5search3turn7view0 | Здесь спрос намного шире классического RV-ядра. Двойная проверка: общий парк легковых авто **47,45 млн** и узкий RV-слой от RV Land. Монетизация отдельно ограничена store friction (трением магазинов приложений): Apple прекратила обработку платежей в App Store РФ, а Google Play продолжает блокировать платные загрузки/обновления. citeturn31search4turn25search1turn25search9 |
| Австралия | **Demand-side:** TRA фиксирует **17,3 млн caravan and camping trips (поездок караванинг/кемпинг)** в 2025 году. citeturn36search0 | **Supply-side:** ABS/BITRE и отраслевые caravan/campervan data (данные по караванам/кемперам), плюс ежегодные industry reports (отраслевые отчёты). citeturn3search11turn4search0turn4search2 | Австралия — один из самых “чистых” рынков: спрос почти целиком внутренний, техника и привычка к road-trip (дорожным поездкам) высоки. Проверка: в одном сентябрьском квартале 2025 года TRA зафиксировала **13,5 млн caravan/camping nights (ночёвок)**. citeturn36search1 |
| США + Канада | **Demand-side:** RV travel intent (намерение ездить на RV) и overlanding intent (намерение заниматься оверлендингом): **74 млн Americans plan to take an RV trip**, а отраслевой overland-report оценивает рынок США примерно в **12 млн overlanders**. citeturn35search13turn2search4 | **Supply-side:** **8,1 млн U.S. RV-owning households** и около **2,1 млн Canadian RV-owning households**. citeturn35search0turn35search6turn2search2 | Это самый “толстый” рынок по всем прокси сразу. Проверка: Overland Expo даёт живую event-based (событийную) валидацию — **16,5 тыс.** на PNW и **18 тыс.** на Mountain West. citeturn22search8turn22search15 |
| Южная Африка + Намибия + Ботсвана | **Demand-side:** ЮАР — **40 млн domestic overnight trips (внутренних ночных поездок)** и **9,2 млн** международных визитов; Намибия в 2024 резко восстановила въездной поток; Ботсвана публикует официальные visitor-arrivals briefs (сводки по въездам). citeturn37view1turn10search2turn10search3turn10search6 | **Supply-side:** южноафриканский LCV/bakkie market (рынок лёгких коммерческих авто/пикапов) и self-drive safari ecosystem (экосистема self-drive сафари). В 2025 году сегмент LCV в ЮАР составил **143 637** новых единиц. citeturn13search8turn13search1 | Спрос есть, но он концентрирован: основная масса платёжеспособной базы — в ЮАР; Намибия и Ботсвана дают дорогую, но узкую self-drive аудиторию. Проверка — одновременно через официальные турпотоки и через автомобильный рынок. citeturn37view1turn13search8 |
| ОАЭ + Оман + Саудовская Аравия | **Demand-side:** Саудовская Аравия в 2024 приняла **116 млн domestic+inbound tourists (внутренних+въездных туристов)**; Оман — **3,89 млн visitors (посетителей)** в 2024. citeturn33search0turn33search3turn16search1 | **Supply-side:** в ОАЭ в 2025 продано **335 772** новых авто; лидируют модели, связанные с off-road/utility usage (внедорожным/утилитарным использованием), включая Hilux и Patrol. App-store availability (доступность магазинов приложений) в трёх странах штатная. citeturn34search7turn17search0turn17search1turn17search8turn17search9 | Рынок не очень хорошо виден через camping nights, зато отлично — через 4x4-культуру, пустынные выезды и сильную мобильную платёжеспособность. Проверка — через туризм, автопродажи и доступность каналов дистрибуции. citeturn33search0turn34search7turn17search0 |

```mermaid
timeline
    title Шаги исследования
    Демография : Оценка населения 18+ по официальным источникам
    Спрос : Сбор camping nights, trips, visitor flows, domestic tourism
    Парк техники : RV stock, SUV/LCV, registrations, self-drive supply
    Цифровые сигналы : App metrics, event attendance, storefront/payment access
    Модель : TAM → vehicle-based → commercial P50 → reachable → first payers
    Проверка : Сверка с парком техники, ночёвками и событиями
```

## Сводная таблица

Ниже все численные оценки сведены в одну таблицу. Ещё раз: это **модель**, а не “официальное число оверлендеров”. Источники в последнем столбце — те, на которых держится каждая строка. citeturn18search6turn8search10turn3search8turn26search9turn19search3turn20search0turn21search1turn24search7turn37view3

| Регион | Население 18+ | TAM broad camping audience | Vehicle-based adventure audience | Commercial overlanding-adjacent segment P50 | Realistic corridor P10–P90 | Hardcore core | Digital-first reachable audience | First paying users | Почему столько первых платящих | Key data sources |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---|---|
| Европа + Норвегия + Балканы | **389 млн** | **34,0 млн** | **11,8 млн** | **3,7 млн** | **2,6–5,1 млн** | **950 тыс.** | **2,5 млн** | **180 000** | Высокая цифровая зрелость и нормальная store/payment access (доступность магазинов/платежей), но мешают языковая фрагментация и сильная региональная локальность. | Eurostat, ECF, SSB, park4night, CARAVAN SALON citeturn18search6turn29search0turn0search0turn0search1turn0search2turn23search2turn1search3 |
| Россия | **121 млн** | **12,0 млн** | **4,8 млн** | **1,3 млн** | **0,8–1,9 млн** | **280 тыс.** | **450 тыс.** | **15 000** | Спрос реальный, но store monetization (монетизация через магазины) сломана; оценка предполагает web billing. Для store-only сценария число заметно ниже. | Росстат, Минтранс/Минэк, АВТОСТАТ, RV Land, Apple, Google citeturn8search10turn5search1turn5search3turn31search4turn7view0turn25search1turn25search9 |
| Австралия | **21,8 млн** | **6,6 млн** | **3,9 млн** | **1,65 млн** | **1,1–2,3 млн** | **360 тыс.** | **1,08 млн** | **70 000** | Англоязычный единый рынок, очень понятный use case (сценарий использования), высокая привычка к road-travel и хорошая платежная дисциплина. | ABS, TRA, BITRE, Caravan Industry Association citeturn3search8turn36search0turn36search1turn3search11turn4search0turn4search2 |
| США + Канада | **296 млн** | **85,0 млн** | **27,0 млн** | **11,2 млн** | **8,0–14,5 млн** | **2,5 млн** | **7,4 млн** | **360 000** | Самый большой адресуемый рынок и лучшая платная инфраструктура; я заложил умеренный стартовый share (долю) из-за высокой конкуренции. | U.S. Census, StatCan, RVIA, RVDA, Overland Expo citeturn26search9turn19search3turn35search0turn35search13turn2search2turn2search4turn22search8turn22search15 |
| Южная Африка + Намибия + Ботсвана | **46 млн** | **4,8 млн** | **1,9 млн** | **680 тыс.** | **400 тыс.–1,0 млн** | **150 тыс.** | **240 тыс.** | **14 000** | Нишевая, но качественная аудитория; высокий интерес к self-drive, но база сравнительно маленькая и сильно сконцентрирована в ЮАР. | South Africa Dept. of Tourism, Stats SA, Namibia MEFT/NSA, Statistics Botswana, naamsa citeturn37view1turn37view2turn21search1turn12search0turn10search2turn20search3turn27search0turn13search8 |
| ОАЭ + Оман + Саудовская Аравия | **39 млн** | **3,4 млн** | **1,8 млн** | **820 тыс.** | **500 тыс.–1,2 млн** | **200 тыс.** | **580 тыс.** | **38 000** | Высокая платёжеспособность, нормальная store access (доступность магазинов), сильная 4x4-культура; ограничение — выраженная сезонность и частое discovery via social (нахождение контента через социальные сети). | FCSC, NCSI/Oman Observer, GASTAT, Saudi MoT, Google Play, Apple, UAE auto sales citeturn24search7turn14search1turn16search1turn37view3turn33search0turn17search0turn17search1turn17search8turn17search9turn34search7 |

```mermaid
xychart-beta
    title "P50 коммерческого сегмента по регионам"
    x-axis ["США+Кан","Европа","Австрал","Россия","ЮА+Нам+Ботс","ОАЭ+Ом+СА"]
    y-axis "млн взрослых" 0 --> 12
    bar [11.2, 3.7, 1.65, 1.3, 0.68, 0.82]
```

## Комментарии по регионам

| Регион | Главные неопределённости | Рекомендация по go-to-market (выходу на рынок) |
|---|---|---|
| Европа + Норвегия + Балканы | Хорошо видно camping/RV-ядро, но хуже видно переход от обычного caravanning (караванинга) к “жёсткому” overlanding. Балканы в суммарной строке влияют меньше, чем ЕС+Норвегия. | **Высокий приоритет.** Идти пакетами стран: DE/FR/NL/IT/ES сначала, затем Nordics (Скандинавия) и Балканы. |
| Россия | Главная неопределённость — не спрос, а платёжный контур: App Store РФ больше не обрабатывает платежи, Google Play по-прежнему ограничивает платные загрузки/обновления. citeturn25search1turn25search9 | **Только selective (избирательно).** Сначала web billing + community/content, потом платный продукт. |
| Австралия | Не весь caravan/camping = overlanding; часть рынка — более “комфортный” семейный caravan holiday (караванный отпуск). | **Высокий приоритет.** Один из лучших тестовых рынков после США/Канады и Европы. |
| США + Канада | Самая высокая конкуренция и самый дорогой acquisition (привлечение), поэтому реальная трудность не в спросе, а в каналах роста. | **Самый высокий приоритет.** Если нужен быстрый ответ “есть ли большой платный рынок?”, начинать отсюда. |
| Южная Африка + Намибия + Ботсвана | Официальной унифицированной camping-night series (серии кемпинговых ночёвок) почти нет; рынок приходится сильнее триангулировать. | **Средний приоритет.** Заходить через South Africa first (сначала ЮАР) и партнёрства с self-drive/safari игроками. |
| ОАЭ + Оман + Саудовская Аравия | Сильная сезонность, семейный/group travel (групповой формат), много discovery via WhatsApp/social (через мессенджеры и соцсети), меньше “классической” западной кемпинговой статистики. | **Средне-высокий приоритет как premium niche (премиальная ниша).** Старт: UAE + Saudi, Oman вторым шагом. |

## Проверка согласованности

Сверка ниже нужна не для “точности до человека”, а чтобы не допустить внутренне противоречивых оценок.

| Регион | Сверка с опорными данными | Вывод |
|---|---|---|
| Европа + Норвегия + Балканы | Мой широкий TAM **34,0 млн** при средней интенсивности около **12,4 ночи** даёт порядка **421 млн ночёвок**, что хорошо стыкуется с **413 млн** camping nights по ЕС и ещё примерно **7,9 млн** camping-site nights по Норвегии. P50 **3,7 млн** намного ниже потенциальной базы, задаваемой ECF vehicle stock (парк техники) **7,1+ млн**. citeturn0search0turn28search4turn0search1 | **Мismatch (расхождение) >30% не найдено.** |
| Австралия | При TAM **6,6 млн** и ~**8,8 ночи** на человека получается около **58 млн ночёвок**, что согласуется с TRA: только в сентябрьском квартале было **13,5 млн** caravan/camping nights; годовой порядок величины выходит близким. citeturn36search1turn36search0 | **Мismatch >30% не найдено.** |
| США + Канада | P50 **11,2 млн** почти совпадает по масштабу с отраслевой оценкой **~12 млн overlanders** в США и остаётся существенно ниже “верхних потолков” вроде **74 млн Americans planning an RV trip** и **8,1 млн + 2,1 млн RV-owning households** в США и Канаде. Event-scale тоже реалистичен: 16,5–18 тыс. на крупный expo (выставочный фестиваль) — это нормально для узкого core (ядра), а не для всего рынка. citeturn2search4turn35search13turn35search0turn2search2turn22search8turn22search15 | **Мismatch >30% не найдено.** |
| Россия | По спросу P50 **1,3 млн** согласуется с большим автотуристическим рынком: доля автотуристов — **43%** всех поездок, а парк SUV/кроссоверов — **14,11 млн**. Но если смотреть на reach-to-pay (переход от достижения к оплате), здесь есть системное расхождение: ранняя платёжная выборка получается сильно меньше спроса из-за App Store/Google Play ограничений. citeturn5search1turn5search3turn25search1turn25search9 | **Есть структурный mismatch >30% в монетизации, но не в спросе.** Причина — платёжная/магазинная инфраструктура, а не отсутствие аудитории. |
| Южная Африка + Намибия + Ботсвана | P50 **680 тыс.** выглядит умеренным на фоне **40 млн** внутренних ночных поездок в ЮАР, **9,2 млн** международных визитов, восстановления Намибии до **1,26 млн** прибытий и высокой доли LCV/pickup-культуры в ЮАР. Однако точность ниже, потому что camping-specific official series (официальная серия именно по кемпингу) слабее, чем в Европе/Австралии. citeturn37view1turn10search2turn13search8 | **Жёсткого mismatch >30% не видно, но confidence (уверенность) ниже.** |
| ОАЭ + Оман + Саудовская Аравия | P50 **820 тыс.** скромен относительно базы спроса: только Саудовская Аравия в 2024 имела **116 млн** внутренних+въездных туристов, а Оман — **3,89 млн** visitors. Платёжная инфраструктура, в отличие от России, здесь штатная: и Google Play paid apps, и App Store доступны. Ограничитель здесь не канал оплаты, а сезонность и формат потребления. citeturn33search0turn16search1turn17search0turn17search1turn17search8turn17search9 | **Мismatch >30% не найдено.** |

Итог проверки: **по самим P50-оценкам крупных содержательных противоречий нет**. Единственная действительно заметная аномалия — **Россия**, где **спрос >> ранняя store-based монетизация**; это надо трактовать как ограничение канала продаж, а не как маленький рынок. citeturn25search1turn25search9

## Ограничения

Во-первых, **Европа** в этой записке — это агрегат: ЕС + Норвегия + Балканы. По ЕС и Норвегии данные сильные; по Балканам статистика более фрагментирована, поэтому ошибка по агрегату там выше, хотя сама доля Балкан внутри строки невелика. citeturn18search6turn29search0turn18search0

Во-вторых, **Южная Африка+Намибия+Ботсвана** и **ОАЭ+Оман+Саудовская Аравия** хуже наблюдаются через классические camping nights, чем Европа, Австралия и Северная Америка. Поэтому там оценка сильнее опирается на triangulation (триангуляцию): турпотоки, парк техники, self-drive/cross-country use (использование для самостоятельных дальних поездок), магазины приложений и событийные прокси. citeturn37view1turn10search2turn33search0turn34search7

В-третьих, **first paying users** предполагает, что продукт не просто “карта кемпингов”, а полезный инструмент: офлайн-карты, planning (планирование), маршруты, точки сервиса, community signals (сигналы сообщества), и что оплата может идти не только через магазины приложений. Для **России** это критично: при store-only модели платящая база будет заметно меньше, чем в таблице. citeturn25search1turn25search9
