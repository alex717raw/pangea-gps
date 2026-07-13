package org.pangeagps.coordinates

import org.pangeagps.foundation.Coordinate

/** Итог чистого разбора всей строки одной гипотезой. */
internal sealed interface CleanParseOutcome {
    /** Однозначная пара. */
    class Success(val value: ParsedCoordinate) : CleanParseOutcome

    /** Пара валидна только с перестановкой осей — требуется явный выбор пользователя. */
    class SwapCandidate(val value: ParsedCoordinate) : CleanParseOutcome

    /** Структура распознана, но значения нарушают модель. */
    class Semantic(val error: CoordinateParseError) : CleanParseOutcome

    /** Строка не является чистой парой координат в этой гипотезе. */
    data object Structural : CleanParseOutcome
}

/**
 * Семантическая сборка координаты из двух сырых компонент лексера.
 *
 * Здесь сосредоточены все смысловые решения, которых нет у лексера: вычисление числового
 * значения из градусов/минут/секунд, распределение осей по буквам полушарий или объявленному
 * порядку, конфликты знака и полушария, проверка диапазонов и правило «перестановка осей — только
 * явный кандидат» (уровень 2, §8).
 */
internal object CoordinateAssembler {

    fun assemble(
        first: RawAxisComponent,
        second: RawAxisComponent,
        mode: DecimalSeparatorMode,
        declaredAxisOrder: AxisOrder,
    ): CleanParseOutcome {
        val firstValue = when (val outcome = toAxisValue(first, mode)) {
            is AxisOutcome.Value -> outcome.value
            is AxisOutcome.Error -> return CleanParseOutcome.Semantic(outcome.error)
        }
        val secondValue = when (val outcome = toAxisValue(second, mode)) {
            is AxisOutcome.Value -> outcome.value
            is AxisOutcome.Error -> return CleanParseOutcome.Semantic(outcome.error)
        }

        val format = maxOf(firstValue.format, secondValue.format, compareBy { it.detailRank() })

        val firstAxis = axisOf(firstValue.hemisphere)
        val secondAxis = axisOf(secondValue.hemisphere)
        return when {
            firstAxis != null && secondAxis != null && firstAxis == secondAxis ->
                CleanParseOutcome.Semantic(
                    CoordinateParseError.HemisphereAxisConflict(
                        "both components are marked as ${if (firstAxis == Axis.LATITUDE) "latitude" else "longitude"}: " +
                            "'${first.rawToken}' and '${second.rawToken}'",
                    ),
                )
            // Буквы полушарий однозначно распределяют оси; порядок компонент во вводе любой,
            // фактический позиционный порядок сохраняется в метаданных результата.
            firstAxis == Axis.LATITUDE || secondAxis == Axis.LONGITUDE ->
                buildExplicit(firstValue, secondValue, format, latitudeWasFirst = true)
            firstAxis == Axis.LONGITUDE || secondAxis == Axis.LATITUDE ->
                buildExplicit(secondValue, firstValue, format, latitudeWasFirst = false)
            else -> buildByDeclaredOrder(firstValue, secondValue, format, declaredAxisOrder)
        }
    }

    private class AxisValue(
        val magnitudeDegrees: Double,
        val hemisphere: Char?,
        val signNegative: Boolean,
        val format: CoordinateSourceFormat,
    ) {
        val signedByInput: Double
            get() = when (hemisphere) {
                'S', 'W' -> -magnitudeDegrees
                'N', 'E' -> magnitudeDegrees
                else -> if (signNegative) -magnitudeDegrees else magnitudeDegrees
            }
    }

    /** Пара с явными буквами: оси заданы буквами, перестановка не рассматривается. */
    private fun buildExplicit(
        latitudeValue: AxisValue,
        longitudeValue: AxisValue,
        format: CoordinateSourceFormat,
        latitudeWasFirst: Boolean,
    ): CleanParseOutcome {
        val latitude = latitudeValue.signedByInput
        val longitude = longitudeValue.signedByInput
        if (!Coordinate.isValidLatitude(latitude)) {
            return CleanParseOutcome.Semantic(CoordinateParseError.LatitudeOutOfRange(latitude))
        }
        if (!Coordinate.isValidLongitude(longitude)) {
            return CleanParseOutcome.Semantic(CoordinateParseError.LongitudeOutOfRange(longitude))
        }
        return CleanParseOutcome.Success(
            ParsedCoordinate(
                coordinate = Coordinate(latitude, longitude),
                sourceFormat = format,
                axisOrder = if (latitudeWasFirst) AxisOrder.LATITUDE_LONGITUDE else AxisOrder.LONGITUDE_LATITUDE,
            ),
        )
    }

    /** Пара без букв: объявленный порядок, перестановка — только явный кандидат. */
    private fun buildByDeclaredOrder(
        firstValue: AxisValue,
        secondValue: AxisValue,
        format: CoordinateSourceFormat,
        declaredAxisOrder: AxisOrder,
    ): CleanParseOutcome {
        val first = firstValue.signedByInput
        val second = secondValue.signedByInput
        val (straightLatitude, straightLongitude) = when (declaredAxisOrder) {
            AxisOrder.LATITUDE_LONGITUDE -> first to second
            AxisOrder.LONGITUDE_LATITUDE -> second to first
        }
        if (Coordinate.isValidLatitude(straightLatitude) && Coordinate.isValidLongitude(straightLongitude)) {
            return CleanParseOutcome.Success(
                ParsedCoordinate(
                    coordinate = Coordinate(straightLatitude, straightLongitude),
                    sourceFormat = format,
                    axisOrder = declaredAxisOrder,
                ),
            )
        }
        val swappedLatitude = straightLongitude
        val swappedLongitude = straightLatitude
        if (Coordinate.isValidLatitude(swappedLatitude) && Coordinate.isValidLongitude(swappedLongitude)) {
            val swappedOrder = when (declaredAxisOrder) {
                AxisOrder.LATITUDE_LONGITUDE -> AxisOrder.LONGITUDE_LATITUDE
                AxisOrder.LONGITUDE_LATITUDE -> AxisOrder.LATITUDE_LONGITUDE
            }
            return CleanParseOutcome.SwapCandidate(
                ParsedCoordinate(
                    coordinate = Coordinate(swappedLatitude, swappedLongitude),
                    sourceFormat = format,
                    axisOrder = swappedOrder,
                    axesSwappedFromInput = true,
                ),
            )
        }
        return CleanParseOutcome.Semantic(
            if (!Coordinate.isValidLatitude(straightLatitude)) {
                CoordinateParseError.LatitudeOutOfRange(straightLatitude)
            } else {
                CoordinateParseError.LongitudeOutOfRange(straightLongitude)
            },
        )
    }

    private enum class Axis { LATITUDE, LONGITUDE }

    private fun axisOf(hemisphere: Char?): Axis? = when (hemisphere) {
        'N', 'S' -> Axis.LATITUDE
        'E', 'W' -> Axis.LONGITUDE
        else -> null
    }

    private fun CoordinateSourceFormat.detailRank(): Int = when (this) {
        CoordinateSourceFormat.DECIMAL_DEGREES -> 0
        CoordinateSourceFormat.DEGREES_DECIMAL_MINUTES -> 1
        CoordinateSourceFormat.DEGREES_MINUTES_SECONDS -> 2
        CoordinateSourceFormat.GEO_URI -> 3
    }

    private sealed interface AxisOutcome {
        class Value(val value: AxisValue) : AxisOutcome
        class Error(val error: CoordinateParseError) : AxisOutcome
    }

    private fun toAxisValue(component: RawAxisComponent, mode: DecimalSeparatorMode): AxisOutcome {
        // Минус несовместим с любой буквой полушария; явный плюс несовместим с южным и
        // западным полушариями — такой конфликт не разрешается молча (уровень 2, §8).
        val explicitPlusConflictsHemisphere = component.signPositiveExplicit &&
            (component.hemisphere == 'S' || component.hemisphere == 'W')
        if ((component.signNegative && component.hemisphere != null) || explicitPlusConflictsHemisphere) {
            return AxisOutcome.Error(
                CoordinateParseError.SignAndHemisphereConflict(component.rawToken),
            )
        }
        val degrees = numberToDouble(component.degreesText, mode)
        var magnitude = degrees
        var format = CoordinateSourceFormat.DECIMAL_DEGREES

        val minutesText = component.minutesText
        if (minutesText != null) {
            if (component.degreesHasFraction) {
                return AxisOutcome.Error(
                    CoordinateParseError.MalformedInput(
                        "fractional degrees cannot be combined with minutes: '${component.rawToken}'",
                    ),
                )
            }
            val minutes = numberToDouble(minutesText, mode)
            if (minutes >= 60.0) {
                return AxisOutcome.Error(CoordinateParseError.MinutesOutOfRange(minutes))
            }
            magnitude += minutes / 60.0
            format = CoordinateSourceFormat.DEGREES_DECIMAL_MINUTES

            val secondsText = component.secondsText
            if (secondsText != null) {
                if (component.minutesHasFraction) {
                    return AxisOutcome.Error(
                        CoordinateParseError.MalformedInput(
                            "fractional minutes cannot be combined with seconds: '${component.rawToken}'",
                        ),
                    )
                }
                val seconds = numberToDouble(secondsText, mode)
                if (seconds >= 60.0) {
                    return AxisOutcome.Error(CoordinateParseError.SecondsOutOfRange(seconds))
                }
                magnitude += seconds / 3600.0
                format = CoordinateSourceFormat.DEGREES_MINUTES_SECONDS
            }
        }

        return AxisOutcome.Value(
            AxisValue(
                magnitudeDegrees = magnitude,
                hemisphere = component.hemisphere,
                signNegative = component.signNegative,
                format = format,
            ),
        )
    }

    private fun numberToDouble(text: String, mode: DecimalSeparatorMode): Double =
        when (mode) {
            DecimalSeparatorMode.DOT -> text
            DecimalSeparatorMode.COMMA -> text.replace(',', '.')
        }.toDouble()
}
