package org.pangeagps.coordinates

/** Режим десятичного разделителя гипотезы разбора (уровень 2, §7: десятичная запятая допустима
 * только при однозначном разделении осей). */
internal enum class DecimalSeparatorMode {
    /** Десятичная точка; запятая и точка с запятой — разделители осей при любых пробелах. */
    DOT,

    /** Десятичная запятая, только вплотную между цифрами; запятая-разделитель осей обязана
     * соседствовать с пробелом; точка с запятой и пробел — разделители всегда. */
    COMMA,
}

/** Сырая структурная компонента одной оси до вычисления значения. */
internal class RawAxisComponent(
    val hemisphere: Char?,
    val signNegative: Boolean,
    val signPositiveExplicit: Boolean,
    val degreesText: String,
    val degreesHasFraction: Boolean,
    val minutesText: String?,
    val minutesHasFraction: Boolean,
    val secondsText: String?,
    val rawToken: String,
)

/**
 * Лексический разбор координатного ввода: превращает нормализованную строку ровно в две сырые
 * структурные компоненты ([RawAxisComponent]) или `null`, если строка не является чистой парой.
 *
 * Лексер не знает семантики широты и долготы, не вычисляет числовых значений и не зависит от
 * доменных типов — он только распознаёт структуру токенов: буквы полушарий, знак, градусы,
 * минуты, секунды и разделители осей.
 *
 * Структурные решения (детерминированные — уровень 2, §7-§8):
 * - буквы полушарий `N/S/E/W` (любой регистр) допускаются префиксом или суффиксом каждой оси;
 * - знак числа связывается только вплотную с цифрами и только в начале компоненты после
 *   разделителя — диапазон `55-60` не читается как пара;
 * - секунды распознаются только после явного знака минут;
 * - в режиме десятичной запятой разделителем осей считается только запятая, соседствующая
 *   с пробелом; вплотную стоящие запятые трактуются как дробные.
 */
internal object CoordinateLexer {

    fun scan(normalizedInput: String, mode: DecimalSeparatorMode): List<RawAxisComponent>? {
        val cursor = Cursor(normalizedInput)
        skipSpaces(cursor)
        if (cursor.done) return null
        val components = ArrayList<RawAxisComponent>(2)
        var separatorBefore = true
        while (!cursor.done) {
            if (components.size == 2) return null
            val startsAtHemisphere = isHemisphereAt(cursor)
            // Граница без разделителя допустима только у буквы полушария: либо следующая
            // компонента начинается с буквы, либо предыдущая закончилась суффиксной буквой
            // (компактные формы «N55.5E37.6» и «55.5N37.6E»).
            val previousEndedWithHemisphere = components.isNotEmpty() &&
                cursor.index > 0 && isHemisphereLetter(cursor.text[cursor.index - 1])
            if (!separatorBefore && !startsAtHemisphere && !previousEndedWithHemisphere) return null
            val component = readComponent(cursor, mode) ?: return null
            components.add(component)
            separatorBefore = consumeSeparators(cursor, mode)
        }
        return components.takeIf { it.size == 2 }
    }

    private class Cursor(val text: String, var index: Int = 0) {
        val done: Boolean get() = index >= text.length
        fun peek(): Char = text[index]
        fun peekAt(offset: Int): Char? = text.getOrNull(index + offset)
    }

    private fun skipSpaces(cursor: Cursor) {
        while (!cursor.done && cursor.peek() == ' ') cursor.index++
    }

    /** Возвращает `true`, если между компонентами был хотя бы один разделитель. */
    private fun consumeSeparators(cursor: Cursor, mode: DecimalSeparatorMode): Boolean {
        var consumed = false
        while (!cursor.done) {
            val ch = cursor.peek()
            val isSeparator = when (ch) {
                ' ', ';' -> true
                ',' -> when (mode) {
                    DecimalSeparatorMode.DOT -> true
                    // В режиме запятой-десятичной разделителем считается только запятая,
                    // соседствующая с пробелом: вплотную стоящие запятые — только дробные.
                    DecimalSeparatorMode.COMMA ->
                        cursor.peekAt(1) == ' ' || cursor.peekAt(1) == null ||
                            (cursor.index > 0 && cursor.text[cursor.index - 1] == ' ')
                }
                else -> false
            }
            if (!isSeparator) break
            cursor.index++
            consumed = true
        }
        return consumed
    }

    private fun isHemisphereLetter(ch: Char): Boolean =
        ch == 'N' || ch == 'S' || ch == 'E' || ch == 'W' ||
            ch == 'n' || ch == 's' || ch == 'e' || ch == 'w'

    private fun isHemisphereAt(cursor: Cursor): Boolean {
        if (cursor.done || !isHemisphereLetter(cursor.peek())) return false
        val next = cursor.peekAt(1)
        return next == null || !next.isLetter()
    }

    private fun readComponent(cursor: Cursor, mode: DecimalSeparatorMode): RawAxisComponent? {
        val start = cursor.index
        var hemisphere: Char? = null
        if (isHemisphereAt(cursor)) {
            hemisphere = cursor.peek().uppercaseChar()
            cursor.index++
            skipSpaces(cursor)
        }

        var signNegative = false
        var signPositiveExplicit = false
        if (!cursor.done && (cursor.peek() == '-' || cursor.peek() == '+')) {
            val digitFollows = cursor.peekAt(1)?.let { it in '0'..'9' } == true
            if (!digitFollows) return null
            signNegative = cursor.peek() == '-'
            signPositiveExplicit = cursor.peek() == '+'
            cursor.index++
        }

        val degrees = readNumber(cursor, mode) ?: return null
        var minutes: ScannedNumber? = null
        var seconds: ScannedNumber? = null

        val afterDegrees = cursor.index
        skipSpaces(cursor)
        if (!cursor.done && cursor.peek() == '°') {
            cursor.index++
            val afterDegreeSign = cursor.index
            skipSpaces(cursor)
            if (!cursor.done && cursor.peek() in '0'..'9') {
                minutes = readNumber(cursor, mode) ?: return null
                val afterMinutes = cursor.index
                skipSpaces(cursor)
                if (!cursor.done && cursor.peek() == '\'') {
                    cursor.index++
                    skipSpaces(cursor)
                    if (!cursor.done && cursor.peek() in '0'..'9') {
                        seconds = readNumber(cursor, mode) ?: return null
                        val afterSeconds = cursor.index
                        skipSpaces(cursor)
                        if (!cursor.done && cursor.peek() == '"') {
                            cursor.index++
                        } else {
                            cursor.index = afterSeconds
                        }
                    }
                } else if (!cursor.done && cursor.peek() == '°') {
                    // Число имеет собственный знак градуса — это градусы следующей компоненты
                    // («55° 37°»), а не минуты без знака. Возврат к позиции после знака градуса
                    // оставляет пробел-разделитель нетронутым для основного цикла.
                    cursor.index = afterDegreeSign
                    minutes = null
                } else {
                    cursor.index = afterMinutes
                }
            }
        } else {
            cursor.index = afterDegrees
        }

        if (hemisphere == null) {
            val beforeSuffix = cursor.index
            skipSpaces(cursor)
            val spacesSkipped = cursor.index != beforeSuffix
            if (isHemisphereAt(cursor)) {
                // Буква через пробел, но вплотную к следующему числу («55 N37») — префикс
                // следующей компоненты, а не суффикс текущей.
                val charAfterLetter = cursor.peekAt(1)
                val tightPrefixOfNextNumber = spacesSkipped && charAfterLetter != null &&
                    (charAfterLetter in '0'..'9' || charAfterLetter == '-' || charAfterLetter == '+')
                if (tightPrefixOfNextNumber) {
                    cursor.index = beforeSuffix
                } else {
                    hemisphere = cursor.peek().uppercaseChar()
                    cursor.index++
                }
            } else {
                cursor.index = beforeSuffix
            }
        }

        return RawAxisComponent(
            hemisphere = hemisphere,
            signNegative = signNegative,
            signPositiveExplicit = signPositiveExplicit,
            degreesText = degrees.text,
            degreesHasFraction = degrees.hasFraction,
            minutesText = minutes?.text,
            minutesHasFraction = minutes?.hasFraction ?: false,
            secondsText = seconds?.text,
            rawToken = cursor.text.substring(start, cursor.index).trim(),
        )
    }

    private class ScannedNumber(val text: String, val hasFraction: Boolean)

    private fun readNumber(cursor: Cursor, mode: DecimalSeparatorMode): ScannedNumber? {
        val start = cursor.index
        var digits = 0
        while (!cursor.done && cursor.peek() in '0'..'9') {
            cursor.index++
            digits++
        }
        if (digits == 0) return null
        var hasFraction = false
        val separator = if (mode == DecimalSeparatorMode.DOT) '.' else ','
        if (!cursor.done && cursor.peek() == separator && cursor.peekAt(1)?.let { it in '0'..'9' } == true) {
            cursor.index++
            hasFraction = true
            while (!cursor.done && cursor.peek() in '0'..'9') cursor.index++
        }
        return ScannedNumber(
            text = cursor.text.substring(start, cursor.index),
            hasFraction = hasFraction,
        )
    }
}
