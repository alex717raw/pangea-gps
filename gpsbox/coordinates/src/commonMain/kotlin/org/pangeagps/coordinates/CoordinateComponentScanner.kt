package org.pangeagps.coordinates

/**
 * Конвейер разбора чистой пары координат: лексический разбор ([CoordinateLexer]) →
 * семантическая сборка ([CoordinateAssembler]).
 *
 * Единственная точка, задающая порядок фаз. Разделение отвечает границе «лексер против парсера»:
 * [CoordinateLexer] распознаёт структуру токенов и не зависит от доменных типов;
 * [CoordinateAssembler] придаёт компонентам смысл (широта/долгота, диапазоны, конфликты).
 * Форматы вне широты/долготы (UTM, MGRS, Plus Codes) в этот конвейер не входят по решению
 * уровня 2 (§13 спецификации офлайн-поиска) и подключаются отдельными явными конвертерами.
 */
internal object CoordinateComponentScanner {

    fun parseCleanPair(
        normalizedInput: String,
        mode: DecimalSeparatorMode,
        declaredAxisOrder: AxisOrder,
    ): CleanParseOutcome {
        val components = CoordinateLexer.scan(normalizedInput, mode)
            ?: return CleanParseOutcome.Structural
        return CoordinateAssembler.assemble(components[0], components[1], mode, declaredAxisOrder)
    }
}
