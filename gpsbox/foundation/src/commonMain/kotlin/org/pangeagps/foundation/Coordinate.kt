package org.pangeagps.foundation

/**
 * Каноническая географическая координата в WGS 84 / EPSG:4326 (архитектурный контракт, §5.1).
 *
 * Инварианты (уровень 2, «Офлайн-поиск и ввод координат», §5):
 * - широта в диапазоне `-90.0..90.0` включительно;
 * - долгота в диапазоне `-180.0..180.0` включительно;
 * - `NaN` и бесконечность недопустимы;
 * - отрицательный ноль нормализуется в положительный при создании;
 * - порядок осей — всегда широта, затем долгота.
 *
 * Формат ввода, исходная система координат, точность, время и происхождение не являются полями
 * координаты и хранятся отдельными значениями (§5.1). Долгота 180 и -180 — разные допустимые
 * значения одного меридиана; значение сохраняется как введено и не переворачивается.
 *
 * Конструктор бросает [IllegalArgumentException] на программной ошибке; для данных извне
 * используйте [createOrNull].
 */
public class Coordinate(latitude: Double, longitude: Double) {

    /** Широта в градусах WGS 84, диапазон `-90.0..90.0`. */
    public val latitude: Double

    /** Долгота в градусах WGS 84, диапазон `-180.0..180.0`. */
    public val longitude: Double

    init {
        require(!latitude.isNaN() && !longitude.isNaN()) {
            "Coordinate components must not be NaN"
        }
        require(latitude.isFinite() && longitude.isFinite()) {
            "Coordinate components must be finite: latitude=$latitude, longitude=$longitude"
        }
        require(latitude in MIN_LATITUDE..MAX_LATITUDE) {
            "Latitude $latitude is outside $MIN_LATITUDE..$MAX_LATITUDE"
        }
        require(longitude in MIN_LONGITUDE..MAX_LONGITUDE) {
            "Longitude $longitude is outside $MIN_LONGITUDE..$MAX_LONGITUDE"
        }
        // Нормализация -0.0 -> 0.0: нулевая широта относится к северу, нулевая долгота — к востоку.
        this.latitude = if (latitude == 0.0) 0.0 else latitude
        this.longitude = if (longitude == 0.0) 0.0 else longitude
    }

    override fun equals(other: Any?): Boolean =
        other is Coordinate && other.latitude == latitude && other.longitude == longitude

    override fun hashCode(): Int =
        31 * latitude.toBits().hashCode() + longitude.toBits().hashCode()

    override fun toString(): String = "Coordinate(latitude=$latitude, longitude=$longitude)"

    public companion object {
        public const val MIN_LATITUDE: Double = -90.0
        public const val MAX_LATITUDE: Double = 90.0
        public const val MIN_LONGITUDE: Double = -180.0
        public const val MAX_LONGITUDE: Double = 180.0

        /** Допустима ли широта: конечное число в `-90.0..90.0`. */
        public fun isValidLatitude(value: Double): Boolean =
            value.isFinite() && value in MIN_LATITUDE..MAX_LATITUDE

        /** Допустима ли долгота: конечное число в `-180.0..180.0`. */
        public fun isValidLongitude(value: Double): Boolean =
            value.isFinite() && value in MIN_LONGITUDE..MAX_LONGITUDE

        /** Возвращает координату или `null`, если значения вне модели; исключений не бросает. */
        public fun createOrNull(latitude: Double, longitude: Double): Coordinate? =
            if (isValidLatitude(latitude) && isValidLongitude(longitude)) {
                Coordinate(latitude, longitude)
            } else {
                null
            }
    }
}
