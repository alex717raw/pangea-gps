package org.pangeagps.coordinates

import org.pangeagps.foundation.AccuracyRadius
import org.pangeagps.foundation.Altitude
import org.pangeagps.foundation.Coordinate

/**
 * Строгий разбор `geo:` URI по грамматике RFC 5870 (§3.3).
 *
 * Реализованные правила ABNF для `crs` по умолчанию (`wgs84`):
 * - путь: `широта,долгота[,высота]`; широта — `["-"] 1*2DIGIT ["." 1*DIGIT]`,
 *   долгота — `["-"] 1*3DIGIT ["." 1*DIGIT]`, высота — `["-"] 1*DIGIT ["." 1*DIGIT]`;
 *   знак `+`, экспонента и пробелы недопустимы; `-0` эквивалентен `0`;
 * - порядок параметров: `crs` (если есть) идёт первым, затем `u`, затем параметры-расширения;
 *   `crs` и `u` не могут повторяться;
 * - имя параметра — `labeltext` (латинские буквы, цифры, дефис); значение — `1*paramchar`
 *   (unreserved / p-unreserved / процентное кодирование `%HH`);
 * - имена параметров и значение `crs` нечувствительны к регистру;
 * - неизвестная система координат не интерпретируется
 *   ([CoordinateParseError.UnsupportedCoordinateSystem]);
 * - `u` — неотрицательная неопределённость в метрах (`pnum`);
 * - широта в `-90..90`, долгота в `-180..180`; долгота `180` и `-180` равнозначны при
 *   сравнении и сохраняются как введены; высота и `u` обязаны быть конечными числами.
 */
internal object GeoUriParser {

    private const val SCHEME_PREFIX = "geo:"
    private const val DEFAULT_CRS = "wgs84"

    /** Знаки конца предложения, допустимые сразу после URI в обычном тексте. */
    private const val TRAILING_PUNCTUATION = ".,;:!?)»”'\""

    /** Начинается ли ввод со схемы `geo:` (без учёта регистра). */
    fun startsWithScheme(trimmedInput: String): Boolean =
        trimmedInput.length >= SCHEME_PREFIX.length &&
            trimmedInput.substring(0, SCHEME_PREFIX.length).lowercase() == SCHEME_PREFIX

    /**
     * Строгий разбор токена; при синтаксической ошибке один раз повторяет разбор без конечной
     * пунктуации предложения («`geo:55.75,37.61.`» в тексте). Возвращается первый успех,
     * иначе — ошибка исходного строгого разбора.
     */
    fun parseToken(token: String): CoordinateParseResult {
        val strict = parse(token)
        if (strict !is CoordinateParseResult.Failed) return strict
        val stripped = token.trimEnd { it in TRAILING_PUNCTUATION }
        if (stripped.length != token.length && stripped.length > SCHEME_PREFIX.length) {
            val retried = parse(stripped)
            if (retried is CoordinateParseResult.Parsed) return retried
        }
        return strict
    }

    fun parse(trimmedInput: String): CoordinateParseResult {
        val rest = trimmedInput.substring(SCHEME_PREFIX.length)
        if (rest.isEmpty()) {
            return fail("empty geo URI body")
        }
        val segments = rest.split(';')
        val path = segments.first()

        val coordinateParts = path.split(',')
        if (coordinateParts.size !in 2..3) {
            return fail("geo URI path must contain 2 or 3 comma-separated coordinates, got ${coordinateParts.size}")
        }
        val latitude = parseStrictNumber(coordinateParts[0], allowNegative = true, maxIntegerDigits = 2)
            ?: return fail("invalid latitude '${coordinateParts[0]}' (1*2DIGIT[.1*DIGIT])")
        val longitude = parseStrictNumber(coordinateParts[1], allowNegative = true, maxIntegerDigits = 3)
            ?: return fail("invalid longitude '${coordinateParts[1]}' (1*3DIGIT[.1*DIGIT])")
        val altitudePart = coordinateParts.getOrNull(2)
        val altitudeValue = if (altitudePart != null) {
            val parsed = parseStrictNumber(altitudePart, allowNegative = true, maxIntegerDigits = Int.MAX_VALUE)
                ?: return fail("invalid altitude '$altitudePart'")
            if (!parsed.isFinite()) return fail("altitude overflows to a non-finite number")
            parsed
        } else {
            null
        }

        var crs: String? = null
        var uncertaintyValue: Double? = null
        var extensionSeen = false
        for (rawParameter in segments.drop(1)) {
            if (rawParameter.isEmpty()) {
                return fail("empty parameter segment")
            }
            val name = rawParameter.substringBefore('=')
            val hasValue = '=' in rawParameter
            val value = if (hasValue) rawParameter.substringAfter('=') else ""
            when (name.lowercase()) {
                "crs" -> {
                    if (crs != null) return fail("duplicate crs parameter")
                    if (uncertaintyValue != null || extensionSeen) {
                        return fail("crs must be the first parameter (RFC 5870 §3.3)")
                    }
                    if (!hasValue || value.isEmpty()) return fail("crs parameter has no value")
                    if (!isLabelText(value)) return fail("invalid crs label '$value'")
                    crs = value.lowercase()
                }
                "u" -> {
                    if (uncertaintyValue != null) return fail("duplicate u parameter")
                    if (extensionSeen) return fail("u must precede extension parameters (RFC 5870 §3.3)")
                    if (!hasValue || value.isEmpty()) return fail("u parameter has no value")
                    val parsed = parseStrictNumber(value, allowNegative = false, maxIntegerDigits = Int.MAX_VALUE)
                        ?: return fail("invalid u parameter '$value'")
                    if (!parsed.isFinite()) return fail("u overflows to a non-finite number")
                    uncertaintyValue = parsed
                }
                else -> {
                    if (!isLabelText(name)) return fail("invalid parameter name '$name'")
                    if (hasValue && !isValidParameterValue(value)) {
                        return fail("invalid parameter value '$value'")
                    }
                    extensionSeen = true
                }
            }
        }

        val effectiveCrs = crs ?: DEFAULT_CRS
        if (effectiveCrs != DEFAULT_CRS) {
            return CoordinateParseResult.Failed(
                CoordinateParseError.UnsupportedCoordinateSystem(effectiveCrs),
            )
        }

        if (latitude !in Coordinate.MIN_LATITUDE..Coordinate.MAX_LATITUDE) {
            return CoordinateParseResult.Failed(CoordinateParseError.LatitudeOutOfRange(latitude))
        }
        if (longitude !in Coordinate.MIN_LONGITUDE..Coordinate.MAX_LONGITUDE) {
            return CoordinateParseResult.Failed(CoordinateParseError.LongitudeOutOfRange(longitude))
        }

        return CoordinateParseResult.Parsed(
            ParsedCoordinate(
                coordinate = Coordinate(latitude, longitude),
                sourceFormat = CoordinateSourceFormat.GEO_URI,
                axisOrder = AxisOrder.LATITUDE_LONGITUDE,
                altitude = altitudeValue?.let { Altitude(it) },
                uncertainty = uncertaintyValue?.let { AccuracyRadius(it) },
            ),
        )
    }

    private fun fail(description: String): CoordinateParseResult =
        CoordinateParseResult.Failed(CoordinateParseError.MalformedGeoUri(description))

    /**
     * Число по грамматике RFC 5870: `["-"] 1*DIGIT ["." 1*DIGIT]` с ограничением числа цифр
     * целой части; иначе `null`.
     */
    private fun parseStrictNumber(text: String, allowNegative: Boolean, maxIntegerDigits: Int): Double? {
        if (text.isEmpty()) return null
        var index = 0
        if (text[0] == '-') {
            if (!allowNegative) return null
            index = 1
        }
        var integerDigits = 0
        while (index < text.length && text[index] in '0'..'9') {
            index++
            integerDigits++
        }
        if (integerDigits == 0 || integerDigits > maxIntegerDigits) return null
        if (index < text.length && text[index] == '.') {
            index++
            var fractionDigits = 0
            while (index < text.length && text[index] in '0'..'9') {
                index++
                fractionDigits++
            }
            if (fractionDigits == 0) return null
        }
        if (index != text.length) return null
        return text.toDouble()
    }

    /** `labeltext = 1*( alphanum / "-" )` — латинские буквы, цифры и дефис. */
    private fun isLabelText(text: String): Boolean =
        text.isNotEmpty() && text.all { it in 'A'..'Z' || it in 'a'..'z' || it in '0'..'9' || it == '-' }

    /**
     * `pvalue = 1*paramchar`, где `paramchar = p-unreserved / unreserved / pct-encoded`:
     * p-unreserved — `[ ] : & + $`; unreserved — буквы/цифры и `- _ . ! ~ * ' ( )`;
     * pct-encoded — `%HH`.
     */
    private fun isValidParameterValue(text: String): Boolean {
        if (text.isEmpty()) return false
        var index = 0
        while (index < text.length) {
            val ch = text[index]
            when {
                ch == '%' -> {
                    if (index + 2 > text.lastIndex) return false
                    if (!isHexDigit(text[index + 1]) || !isHexDigit(text[index + 2])) return false
                    index += 3
                }
                ch in 'A'..'Z' || ch in 'a'..'z' || ch in '0'..'9' -> index++
                ch in "-_.!~*'()" -> index++
                ch in "[]:&+$" -> index++
                else -> return false
            }
        }
        return true
    }

    private fun isHexDigit(ch: Char): Boolean =
        ch in '0'..'9' || ch in 'A'..'F' || ch in 'a'..'f'
}
