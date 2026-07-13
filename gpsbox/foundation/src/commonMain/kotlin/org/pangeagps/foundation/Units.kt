// Типы с единицами измерения для публичных границ ядра (архитектурный контракт, §5.1):
// расстояние, высота, скорость, курс и точность. Неразмеченные числа на публичных границах
// запрещены. Канонические единицы — метры, метры в секунду и градусы.
//
// Решение реализации: обычные классы, а не value-классы. Причины: value-классы не
// экспортируются в Objective-C/Swift (граница iOS, контракт §3.3), а автогенерируемые
// equals/hashCode для Double несогласованы на -0.0. Конструкторы валидируют конечность
// и диапазон и нормализуют -0.0 в 0.0, поэтому equals/hashCode всюду согласованы.

package org.pangeagps.foundation

/** Нормализация нуля: -0.0 хранится как 0.0, чтобы equals и hashCode были согласованы. */
private fun normalizeZero(value: Double): Double = if (value == 0.0) 0.0 else value

/**
 * Неотрицательное расстояние. Каноническая единица — метры.
 */
public class Distance(meters: Double) : Comparable<Distance> {

    /** Метры; конечное неотрицательное число, `-0.0` нормализован. */
    public val meters: Double

    init {
        require(meters.isFinite()) { "Distance must be finite: $meters" }
        require(meters >= 0.0) { "Distance must be non-negative: $meters" }
        this.meters = normalizeZero(meters)
    }

    /** Расстояние в километрах. */
    public val kilometers: Double get() = meters / METERS_PER_KILOMETER

    public operator fun plus(other: Distance): Distance = Distance(meters + other.meters)

    override fun compareTo(other: Distance): Int = meters.compareTo(other.meters)

    override fun equals(other: Any?): Boolean = other is Distance && other.meters == meters

    override fun hashCode(): Int = meters.toBits().hashCode()

    override fun toString(): String = "$meters m"

    public companion object {
        private const val METERS_PER_KILOMETER: Double = 1000.0

        public val ZERO: Distance = Distance(0.0)

        public fun ofKilometers(kilometers: Double): Distance =
            Distance(kilometers * METERS_PER_KILOMETER)
    }
}

/**
 * Высота относительно уровня моря в метрах; отрицательные значения допустимы.
 * Геодезическая основа высоты (эллипсоид или геоид) фиксируется источником данных,
 * а не этим типом.
 */
public class Altitude(meters: Double) : Comparable<Altitude> {

    /** Метры; конечное число любого знака, `-0.0` нормализован. */
    public val meters: Double

    init {
        require(meters.isFinite()) { "Altitude must be finite: $meters" }
        this.meters = normalizeZero(meters)
    }

    override fun compareTo(other: Altitude): Int = meters.compareTo(other.meters)

    override fun equals(other: Any?): Boolean = other is Altitude && other.meters == meters

    override fun hashCode(): Int = meters.toBits().hashCode()

    override fun toString(): String = "$meters m"
}

/**
 * Неотрицательная скорость. Каноническая единица — метры в секунду.
 */
public class Speed(metersPerSecond: Double) : Comparable<Speed> {

    /** Метры в секунду; конечное неотрицательное число, `-0.0` нормализован. */
    public val metersPerSecond: Double

    init {
        require(metersPerSecond.isFinite()) { "Speed must be finite: $metersPerSecond" }
        require(metersPerSecond >= 0.0) { "Speed must be non-negative: $metersPerSecond" }
        this.metersPerSecond = normalizeZero(metersPerSecond)
    }

    /** Скорость в километрах в час. */
    public val kilometersPerHour: Double get() = metersPerSecond * SECONDS_PER_HOUR_OVER_METERS_PER_KILOMETER

    override fun compareTo(other: Speed): Int = metersPerSecond.compareTo(other.metersPerSecond)

    override fun equals(other: Any?): Boolean = other is Speed && other.metersPerSecond == metersPerSecond

    override fun hashCode(): Int = metersPerSecond.toBits().hashCode()

    override fun toString(): String = "$metersPerSecond m/s"

    public companion object {
        private const val SECONDS_PER_HOUR_OVER_METERS_PER_KILOMETER: Double = 3.6

        public val ZERO: Speed = Speed(0.0)

        public fun ofKilometersPerHour(kilometersPerHour: Double): Speed =
            Speed(kilometersPerHour / SECONDS_PER_HOUR_OVER_METERS_PER_KILOMETER)
    }
}

/**
 * Курс (азимут) в градусах, полуинтервал `[0.0, 360.0)`, по часовой стрелке от географического
 * севера. Тип не упорядочен: сравнение направлений «больше/меньше» не имеет смысла на окружности.
 * Для произвольного конечного числа используйте нормализующую фабрику [of].
 */
public class Bearing(degrees: Double) {

    /** Градусы в `[0.0, 360.0)`; `-0.0` нормализован. */
    public val degrees: Double

    init {
        require(degrees.isFinite()) { "Bearing must be finite: $degrees" }
        require(degrees >= 0.0 && degrees < DEGREES_FULL_CIRCLE) {
            "Bearing must be in [0.0, 360.0): $degrees"
        }
        this.degrees = normalizeZero(degrees)
    }

    override fun equals(other: Any?): Boolean = other is Bearing && other.degrees == degrees

    override fun hashCode(): Int = degrees.toBits().hashCode()

    override fun toString(): String = "$degrees deg"

    public companion object {
        private const val DEGREES_FULL_CIRCLE: Double = 360.0

        public val NORTH: Bearing = Bearing(0.0)

        /** Нормализует любое конечное число градусов в `[0.0, 360.0)`. */
        public fun of(rawDegrees: Double): Bearing {
            require(rawDegrees.isFinite()) { "Bearing must be finite: $rawDegrees" }
            val remainder = rawDegrees % DEGREES_FULL_CIRCLE
            val normalized = if (remainder < 0.0) remainder + DEGREES_FULL_CIRCLE else remainder
            // Сложение с 360.0 может округлиться ровно до 360.0 для крошечных отрицательных значений.
            return Bearing(if (normalized >= DEGREES_FULL_CIRCLE) 0.0 else normalized)
        }
    }
}

/**
 * Заявленная погрешность позиции как неотрицательный радиус в метрах.
 * Семантика доверительного уровня (например, 68%) задаётся источником измерения.
 */
public class AccuracyRadius(meters: Double) : Comparable<AccuracyRadius> {

    /** Метры; конечное неотрицательное число, `-0.0` нормализован. */
    public val meters: Double

    init {
        require(meters.isFinite()) { "AccuracyRadius must be finite: $meters" }
        require(meters >= 0.0) { "AccuracyRadius must be non-negative: $meters" }
        this.meters = normalizeZero(meters)
    }

    override fun compareTo(other: AccuracyRadius): Int = meters.compareTo(other.meters)

    override fun equals(other: Any?): Boolean = other is AccuracyRadius && other.meters == meters

    override fun hashCode(): Int = meters.toBits().hashCode()

    override fun toString(): String = "±$meters m"
}
