// Модель результата детерминированного разбора координат
// (уровень 2, «Офлайн-поиск и ввод координат», §7-§9; архитектурный контракт, §5.4):
// неоднозначный ввод возвращает варианты или типизированную ошибку и никогда не угадывается молча;
// источник и порядок осей сохраняются в метаданных результата.

package org.pangeagps.coordinates

import org.pangeagps.foundation.AccuracyRadius
import org.pangeagps.foundation.Altitude
import org.pangeagps.foundation.Coordinate

/** Распознанный формат исходного ввода. */
public enum class CoordinateSourceFormat {
    /** Десятичные градусы, со знаком или буквами полушарий. */
    DECIMAL_DEGREES,

    /** Градусы и десятичные минуты. */
    DEGREES_DECIMAL_MINUTES,

    /** Градусы, минуты и секунды. */
    DEGREES_MINUTES_SECONDS,

    /** Унифицированная географическая ссылка `geo:` (RFC 5870). */
    GEO_URI,
}

/** Порядок осей, применённый при чтении пары чисел. */
public enum class AxisOrder {
    /** Канонический порядок: широта, затем долгота. */
    LATITUDE_LONGITUDE,

    /**
     * Долгота, затем широта. Применяется только когда порядок явно задан внешним контрактом
     * формата данных (уровень 2, §8); парсер сам этот порядок не выбирает.
     */
    LONGITUDE_LATITUDE,
}

/**
 * Один вариант интерпретации ввода.
 *
 * @property coordinate численная координата WGS 84;
 * @property sourceFormat распознанный формат ввода;
 * @property axisOrder порядок осей, применённый к паре чисел;
 * @property axesSwappedFromInput `true`, если вариант получен перестановкой осей относительно
 * буквального порядка чисел во вводе; такой вариант никогда не принимается молча;
 * @property altitude высота из ввода (третья компонента `geo:` URI), если была;
 * @property uncertainty заявленная неопределённость из параметра `u` `geo:` URI, если была.
 */
public class ParsedCoordinate(
    public val coordinate: Coordinate,
    public val sourceFormat: CoordinateSourceFormat,
    public val axisOrder: AxisOrder,
    public val axesSwappedFromInput: Boolean = false,
    public val altitude: Altitude? = null,
    public val uncertainty: AccuracyRadius? = null,
) {
    override fun equals(other: Any?): Boolean =
        other is ParsedCoordinate &&
            other.coordinate == coordinate &&
            other.sourceFormat == sourceFormat &&
            other.axisOrder == axisOrder &&
            other.axesSwappedFromInput == axesSwappedFromInput &&
            other.altitude == altitude &&
            other.uncertainty == uncertainty

    override fun hashCode(): Int {
        var result = coordinate.hashCode()
        result = 31 * result + sourceFormat.hashCode()
        result = 31 * result + axisOrder.hashCode()
        result = 31 * result + axesSwappedFromInput.hashCode()
        result = 31 * result + (altitude?.hashCode() ?: 0)
        result = 31 * result + (uncertainty?.hashCode() ?: 0)
        return result
    }

    override fun toString(): String =
        "ParsedCoordinate($coordinate, $sourceFormat, $axisOrder" +
            (if (axesSwappedFromInput) ", axesSwapped" else "") + ")"
}

/** Причина, по которой парсер требует явного выбора пользователя. */
public enum class CoordinateAmbiguityReason {
    /** Несколько различных интерпретаций одного ввода. */
    MULTIPLE_INTERPRETATIONS,

    /** Единственная правдоподобная интерпретация требует перестановки осей — молча запрещено. */
    AXES_SWAP_CANDIDATE,

    /** В тексте найдено несколько разных координат. */
    MULTIPLE_COORDINATES_IN_TEXT,
}

/** Типизированная ошибка разбора координат. */
public sealed interface CoordinateParseError {
    /** Пустой или пробельный ввод. */
    public data object EmptyInput : CoordinateParseError

    /** В тексте не найдено ни одной координаты. */
    public data object NoCoordinateFound : CoordinateParseError

    /** Широта вне диапазона `-90..90`. */
    public data class LatitudeOutOfRange(public val degrees: Double) : CoordinateParseError

    /** Долгота вне диапазона `-180..180`; долгота 181 не превращается в -179. */
    public data class LongitudeOutOfRange(public val degrees: Double) : CoordinateParseError

    /** Минуты вне диапазона `0 <= m < 60`. */
    public data class MinutesOutOfRange(public val minutes: Double) : CoordinateParseError

    /** Секунды вне диапазона `0 <= s < 60`. */
    public data class SecondsOutOfRange(public val seconds: Double) : CoordinateParseError

    /** Противоречие знака числа и буквы полушария (например, `N-55.7`). */
    public data class SignAndHemisphereConflict(public val token: String) : CoordinateParseError

    /** Буквы полушарий не образуют пару широта+долгота (например, `N.. N..`). */
    public data class HemisphereAxisConflict(public val description: String) : CoordinateParseError

    /** Число или структура выражения повреждены; повреждённые числа не исправляются. */
    public data class MalformedInput(public val description: String) : CoordinateParseError

    /** `geo:` URI синтаксически некорректен по RFC 5870. */
    public data class MalformedGeoUri(public val description: String) : CoordinateParseError

    /**
     * Система координат не поддерживается этим парсером (например, `crs` отличен от `wgs84`);
     * обязательные параметры других систем не угадываются.
     */
    public data class UnsupportedCoordinateSystem(public val systemId: String) : CoordinateParseError
}

/**
 * Результат детерминированного разбора. Ровно три исхода:
 * однозначная координата, явный выбор пользователя или типизированная ошибка.
 */
public sealed interface CoordinateParseResult {
    /** Единственная однозначная интерпретация. */
    public data class Parsed(public val value: ParsedCoordinate) : CoordinateParseResult

    /**
     * Требуется явный выбор пользователя. Кандидаты не упорядочены по предпочтению;
     * ранжирование по региону или карте выполняют вызывающие модули, но выбор остаётся за
     * пользователем (уровень 2, §8).
     */
    public data class NeedsUserChoice(
        public val candidates: List<ParsedCoordinate>,
        public val reason: CoordinateAmbiguityReason,
    ) : CoordinateParseResult {
        init {
            require(candidates.isNotEmpty()) { "NeedsUserChoice requires at least one candidate" }
        }
    }

    /** Разбор невозможен; причина типизирована. */
    public data class Failed(public val error: CoordinateParseError) : CoordinateParseResult
}
