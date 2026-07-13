package org.pangeagps.coordinates

import kotlin.math.floor
import org.pangeagps.foundation.Coordinate

/**
 * Канонический человекочитаемый формат координаты
 * (уровень 2, «Офлайн-поиск и ввод координат», §6).
 */
public enum class CanonicalCoordinateFormat {
    /** Десятичные градусы: `N00.15000° E005.12345°`. */
    DD,

    /** Градусы и десятичные минуты: `N00°09.000′ E005°07.407′`. */
    DDM,

    /** Градусы, минуты и секунды: `N00°09′00.0″ E005°07′24.4″`. */
    DMS,
}

/**
 * Детерминированный форматтер канонических строк DD/DDM/DMS.
 *
 * Инварианты канонического вывода (уровень 2, §6):
 * - широта содержит ровно 7 цифр, долгота — ровно 8; ведущие и конечные нули обязательны;
 * - дробный разделитель — только `.`; локаль устройства не влияет на строку;
 * - используются цифры `0-9`, буквы `N/S/E/W` и символы `°`, `′`, `″`;
 * - широта всегда перед долготой; знак не смешивается с буквой полушария;
 * - каждый формат округляется независимо от исходного числового значения
 *   (DD — 5 знаков градусов, DDM — 3 знака минут, DMS — 1 знак секунд);
 * - перенос `60.000` минут в градус и `60.0` секунд в минуту выполняется автоматически
 *   целочисленным масштабированием; после переноса значение не выходит за диапазон;
 * - отрицательный ноль не отображается: если округлённая величина равна нулю,
 *   полушарие — `N` для широты и `E` для долготы.
 *
 * Решение реализации: режим округления — «половина от нуля» (half-up по модулю),
 * применяется к двоичному значению `Double`; спецификация уровня 2 режим не фиксирует.
 */
public object CanonicalCoordinateFormatter {

    private const val DEGREE_SIGN: Char = '°'
    private const val PRIME: Char = '′'
    private const val DOUBLE_PRIME: Char = '″'

    private const val DD_SCALE: Long = 100_000L
    private const val DDM_SCALE: Long = 60_000L
    private const val DMS_SCALE: Long = 36_000L

    /** Форматирует координату: широта, пробел, долгота. */
    public fun format(coordinate: Coordinate, format: CanonicalCoordinateFormat): String =
        formatLatitude(coordinate.latitude, format) + " " + formatLongitude(coordinate.longitude, format)

    /** Форматирует только широту, ровно 7 цифр. */
    public fun formatLatitude(latitudeDegrees: Double, format: CanonicalCoordinateFormat): String {
        require(Coordinate.isValidLatitude(latitudeDegrees)) {
            "Latitude $latitudeDegrees is outside the WGS 84 model"
        }
        return formatAxis(
            degrees = latitudeDegrees,
            format = format,
            degreeDigits = 2,
            positiveHemisphere = 'N',
            negativeHemisphere = 'S',
        )
    }

    /** Форматирует только долготу, ровно 8 цифр. */
    public fun formatLongitude(longitudeDegrees: Double, format: CanonicalCoordinateFormat): String {
        require(Coordinate.isValidLongitude(longitudeDegrees)) {
            "Longitude $longitudeDegrees is outside the WGS 84 model"
        }
        return formatAxis(
            degrees = longitudeDegrees,
            format = format,
            degreeDigits = 3,
            positiveHemisphere = 'E',
            negativeHemisphere = 'W',
        )
    }

    private fun formatAxis(
        degrees: Double,
        format: CanonicalCoordinateFormat,
        degreeDigits: Int,
        positiveHemisphere: Char,
        negativeHemisphere: Char,
    ): String {
        val magnitude = if (degrees < 0.0) -degrees else degrees
        val scale = when (format) {
            CanonicalCoordinateFormat.DD -> DD_SCALE
            CanonicalCoordinateFormat.DDM -> DDM_SCALE
            CanonicalCoordinateFormat.DMS -> DMS_SCALE
        }
        val scaled = roundHalfUp(magnitude * scale)
        // Полушарие определяется после округления: округлённый ноль всегда N/E.
        val hemisphere = if (degrees < 0.0 && scaled != 0L) negativeHemisphere else positiveHemisphere
        val body = when (format) {
            CanonicalCoordinateFormat.DD -> {
                val wholeDegrees = scaled / DD_SCALE
                val fraction = scaled % DD_SCALE
                pad(wholeDegrees, degreeDigits) + "." + pad(fraction, 5) + DEGREE_SIGN
            }
            CanonicalCoordinateFormat.DDM -> {
                val wholeDegrees = scaled / DDM_SCALE
                val milliMinutes = scaled % DDM_SCALE
                pad(wholeDegrees, degreeDigits) + DEGREE_SIGN +
                    pad(milliMinutes / 1_000, 2) + "." + pad(milliMinutes % 1_000, 3) + PRIME
            }
            CanonicalCoordinateFormat.DMS -> {
                val wholeDegrees = scaled / DMS_SCALE
                val rest = scaled % DMS_SCALE
                val minutes = rest / 600
                val deciSeconds = rest % 600
                pad(wholeDegrees, degreeDigits) + DEGREE_SIGN +
                    pad(minutes, 2) + PRIME +
                    pad(deciSeconds / 10, 2) + "." + pad(deciSeconds % 10, 1) + DOUBLE_PRIME
            }
        }
        return hemisphere + body
    }

    private fun roundHalfUp(value: Double): Long = floor(value + 0.5).toLong()

    private fun pad(value: Long, width: Int): String = value.toString().padStart(width, '0')
}
