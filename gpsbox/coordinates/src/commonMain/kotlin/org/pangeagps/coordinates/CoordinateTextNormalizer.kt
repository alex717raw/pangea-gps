package org.pangeagps.coordinates

/**
 * Безопасная нормализация ввода перед разбором (уровень 2, §7):
 * приводит эквивалентные типографские символы и пробелы к канонической форме.
 *
 * Нормализация не изменяет цифры, порядок осей, полушария и систему координат;
 * каждое преобразование — замена символа один-к-одному или сворачивание пробела.
 */
internal object CoordinateTextNormalizer {

    private val spaceEquivalents = setOf(
        '\t',
        '\n',
        '\r',
        ' ', // NBSP
        ' ', // figure space
        ' ', // thin space
        ' ', // narrow NBSP
        '　', // ideographic space
    )

    private val degreeEquivalents = setOf(
        'º', // º masculine ordinal indicator
        '˚', // ˚ ring above
        'ᵒ', // ᵒ modifier letter o
    )

    private val minuteEquivalents = setOf(
        '′', // ′ prime
        '’', // ’ right single quotation
        '‘', // ‘ left single quotation
        'ʹ', // ʹ modifier letter prime
        '´', // ´ acute accent
        '`',
    )

    private val secondEquivalents = setOf(
        '″', // ″ double prime
        '”', // ” right double quotation
        '“', // “ left double quotation
        'ʺ', // ʺ modifier letter double prime
    )

    private val minusEquivalents = setOf(
        '−', // − minus sign
        '–', // – en dash
        '—', // — em dash
    )

    /**
     * Возвращает строку с канонизированными символами:
     * пробельные эквиваленты -> ' ', градусные -> '°', минутные -> '\'',
     * секундные -> '"', знаки минуса -> '-'; пары апострофов -> '"'.
     */
    fun normalize(input: String): String {
        val builder = StringBuilder(input.length)
        for (ch in input) {
            builder.append(
                when (ch) {
                    in spaceEquivalents -> ' '
                    in degreeEquivalents -> '°'
                    in minuteEquivalents -> '\''
                    in secondEquivalents -> '"'
                    in minusEquivalents -> '-'
                    else -> ch
                },
            )
        }
        return builder.toString().replace("''", "\"")
    }
}
