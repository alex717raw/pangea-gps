package org.pangeagps.coordinates

/**
 * Детерминированный парсер координатного ввода
 * (уровень 2, «Офлайн-поиск и ввод координат», §7-§8; архитектурный контракт, §5.4).
 *
 * Принимает: DD со знаком или буквами полушарий, DDM, DMS, `geo:` URI (RFC 5870)
 * и координаты внутри обычного текста. UTM, MGRS и другие системы не входят в этот парсер
 * (уровень 2, §13) и подключаются отдельными явными конвертерами.
 *
 * Гарантии:
 * - никаких молчаливых решений: перестановка осей, выбор полушария и разрешение противоречий
 *   возвращаются как [CoordinateParseResult.NeedsUserChoice] или типизированная ошибка;
 * - нормализация не меняет цифры, порядок осей, полушария и систему координат;
 * - десятичная запятая принимается только когда разделение осей остаётся однозначным:
 *   ввод читается двумя гипотезами разделителя, и результат принимается, только если
 *   численно он один;
 * - долгота `181` не превращается в `-179`; повреждённые числа не исправляются;
 * - парсер не использует регион, карту или сеть; ранжирование кандидатов выполняют вызывающие
 *   модули, а выбор всегда остаётся за пользователем.
 *
 * Детерминированные решения реализации (зафиксированы тестами):
 * - знак связывается только вплотную с цифрами и только в начале компоненты после разделителя,
 *   поэтому диапазон вида `55 - 60` парой не считается, а `55, -60` — считается;
 * - разделители осей — запятая, точка с запятой и пробелы; иные символы парой не признаются;
 * - при сканировании свободного текста берутся неперекрывающиеся окна слева направо;
 * - буквы полушарий распознаются только латинские `N/S/E/W` в любом регистре.
 */
public object CoordinateInputParser {

    private const val NUMBER_PATTERN = """\d{1,3}(?:[.,]\d+)?"""
    private const val ANGLE_PATTERN =
        NUMBER_PATTERN + """(?:\s*°\s*\d{1,2}(?:[.,]\d+)?\s*'?(?:\s*\d{1,2}(?:[.,]\d+)?\s*"?)?)?"""
    private const val COMPONENT_PATTERN =
        """(?:[NSEW]\s*)?[+-]?""" + ANGLE_PATTERN + """(?:\s*[NSEW])?"""

    private val pairWindowRegex = Regex(
        """(?<![A-Za-z0-9.,])""" + COMPONENT_PATTERN + """(?:\s*[,;]\s*|\s+)""" +
            COMPONENT_PATTERN + """(?![A-Za-z0-9.])""",
        RegexOption.IGNORE_CASE,
    )

    private val geoTokenRegex = Regex("""\bgeo:\S+""", RegexOption.IGNORE_CASE)

    private val separatorModes = listOf(DecimalSeparatorMode.DOT, DecimalSeparatorMode.COMMA)

    /**
     * Разбирает ввод в координату WGS 84.
     *
     * @param input произвольная строка пользователя или буфера обмена;
     * @param declaredAxisOrder порядок пары чисел без буквенных маркеров. Значение
     * [AxisOrder.LONGITUDE_LATITUDE] передаётся только когда порядок явно задан внешним
     * контрактом формата данных; парсер сам порядок не выбирает (уровень 2, §8).
     */
    public fun parse(
        input: String,
        declaredAxisOrder: AxisOrder = AxisOrder.LATITUDE_LONGITUDE,
    ): CoordinateParseResult {
        if (input.isBlank()) {
            return CoordinateParseResult.Failed(CoordinateParseError.EmptyInput)
        }
        val trimmed = CoordinateTextNormalizer.normalize(input).trim()

        if (GeoUriParser.startsWithScheme(trimmed)) {
            // Ввод, начинающийся со схемы `geo:`, объявлен как URI: первый токен разбирается
            // строго по RFC 5870 (включая ошибки), хвост считается пояснительным текстом;
            // конечная пунктуация предложения отбрасывается одной повторной попыткой.
            return GeoUriParser.parseToken(trimmed.takeWhile { it != ' ' })
        }

        val outcomes = separatorModes.map { mode ->
            CoordinateComponentScanner.parseCleanPair(trimmed, mode, declaredAxisOrder)
        }

        val successes = outcomes
            .filterIsInstance<CleanParseOutcome.Success>()
            .map { it.value }
            .distinctBy { it.coordinate }
        if (successes.size == 1) {
            return CoordinateParseResult.Parsed(successes.single())
        }
        if (successes.size > 1) {
            return CoordinateParseResult.NeedsUserChoice(
                successes,
                CoordinateAmbiguityReason.MULTIPLE_INTERPRETATIONS,
            )
        }

        val swapCandidates = outcomes
            .filterIsInstance<CleanParseOutcome.SwapCandidate>()
            .map { it.value }
            .distinctBy { it.coordinate }
        if (swapCandidates.isNotEmpty()) {
            return CoordinateParseResult.NeedsUserChoice(
                swapCandidates,
                CoordinateAmbiguityReason.AXES_SWAP_CANDIDATE,
            )
        }

        val semanticError = outcomes.filterIsInstance<CleanParseOutcome.Semantic>().firstOrNull()
        if (semanticError != null) {
            return CoordinateParseResult.Failed(semanticError.error)
        }

        return scanFreeText(trimmed, declaredAxisOrder)
    }

    /**
     * Поиск координат внутри свободного текста: сначала явные `geo:` токены, затем
     * неперекрывающиеся окна пар слева направо. Возвращаются только успешные интерпретации;
     * кандидаты с перестановкой осей допускаются лишь при полном отсутствии успешных.
     */
    private fun scanFreeText(
        normalizedText: String,
        declaredAxisOrder: AxisOrder,
    ): CoordinateParseResult {
        val found = ArrayList<ParsedCoordinate>()
        val swapCandidates = ArrayList<ParsedCoordinate>()

        val masked = StringBuilder(normalizedText)
        for (match in geoTokenRegex.findAll(normalizedText)) {
            val result = GeoUriParser.parseToken(match.value)
            if (result is CoordinateParseResult.Parsed) {
                found.add(result.value)
            }
            for (i in match.range) masked[i] = ' '
        }

        for (window in pairWindowRegex.findAll(masked.toString())) {
            var windowSwap: ParsedCoordinate? = null
            for (mode in separatorModes) {
                when (val outcome =
                    CoordinateComponentScanner.parseCleanPair(window.value.trim(), mode, declaredAxisOrder)) {
                    is CleanParseOutcome.Success -> {
                        found.add(outcome.value)
                        windowSwap = null
                        break
                    }
                    is CleanParseOutcome.SwapCandidate -> {
                        if (windowSwap == null) windowSwap = outcome.value
                    }
                    else -> {}
                }
            }
            windowSwap?.let { swapCandidates.add(it) }
        }

        val distinctFound = found.distinctBy { it.coordinate }
        return when {
            distinctFound.size == 1 -> CoordinateParseResult.Parsed(distinctFound.single())
            distinctFound.size > 1 -> CoordinateParseResult.NeedsUserChoice(
                distinctFound,
                CoordinateAmbiguityReason.MULTIPLE_COORDINATES_IN_TEXT,
            )
            swapCandidates.isNotEmpty() -> CoordinateParseResult.NeedsUserChoice(
                swapCandidates.distinctBy { it.coordinate },
                CoordinateAmbiguityReason.AXES_SWAP_CANDIDATE,
            )
            else -> CoordinateParseResult.Failed(CoordinateParseError.NoCoordinateFound)
        }
    }
}
