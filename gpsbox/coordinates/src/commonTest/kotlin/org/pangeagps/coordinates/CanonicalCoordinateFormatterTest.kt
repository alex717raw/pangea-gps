package org.pangeagps.coordinates

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import org.pangeagps.foundation.Coordinate

/**
 * Тесты канонических форматов DD/DDM/DMS
 * (уровень 2, «Офлайн-поиск и ввод координат», §6 и §12: случаи 6-8).
 */
class CanonicalCoordinateFormatterTest {

    private fun dd(c: Coordinate) = CanonicalCoordinateFormatter.format(c, CanonicalCoordinateFormat.DD)
    private fun ddm(c: Coordinate) = CanonicalCoordinateFormatter.format(c, CanonicalCoordinateFormat.DDM)
    private fun dms(c: Coordinate) = CanonicalCoordinateFormatter.format(c, CanonicalCoordinateFormat.DMS)

    @Test
    fun specificationExamples() {
        val coordinate = Coordinate(0.15, 5.12345)
        assertEquals("N00.15000° E005.12345°", dd(coordinate))
        assertEquals("N00°09.000′ E005°07.407′", ddm(coordinate))
        assertEquals("N00°09′00.0″ E005°07′24.4″", dms(coordinate))
    }

    @Test
    fun zeroIsNorthAndEast() {
        val zero = Coordinate(0.0, 0.0)
        assertEquals("N00.00000° E000.00000°", dd(zero))
        assertEquals("N00°00.000′ E000°00.000′", ddm(zero))
        assertEquals("N00°00′00.0″ E000°00′00.0″", dms(zero))
    }

    @Test
    fun negativeZeroInputIsNotDisplayedAsSouthOrWest() {
        val zero = Coordinate(-0.0, -0.0)
        assertEquals("N00.00000° E000.00000°", dd(zero))
    }

    @Test
    fun magnitudeRoundingToZeroUsesPositiveHemisphere() {
        // Значение меньше половины последнего разряда каждого формата округляется к нулю;
        // округлённый ноль обязан отображаться как N/E, а не S/W.
        val tiny = Coordinate(-0.000001, -0.000001)
        assertEquals("N00.00000° E000.00000°", dd(tiny))
        assertEquals("N00°00.000′ E000°00.000′", ddm(tiny))
        assertEquals("N00°00′00.0″ E000°00′00.0″", dms(tiny))
    }

    @Test
    fun hemisphereLettersFollowSign() {
        val coordinate = Coordinate(-33.865, -151.2094)
        assertEquals("S33.86500° W151.20940°", dd(coordinate))
        assertEquals("S33°51.900′ W151°12.564′", ddm(coordinate))
        assertEquals("S33°51′54.0″ W151°12′33.8″", dms(coordinate))
    }

    @Test
    fun boundaries90And180() {
        val max = Coordinate(90.0, 180.0)
        assertEquals("N90.00000° E180.00000°", dd(max))
        assertEquals("N90°00.000′ E180°00.000′", ddm(max))
        assertEquals("N90°00′00.0″ E180°00′00.0″", dms(max))
        val min = Coordinate(-90.0, -180.0)
        assertEquals("S90.00000° W180.00000°", dd(min))
        assertEquals("S90°00.000′ W180°00.000′", ddm(min))
        assertEquals("S90°00′00.0″ W180°00′00.0″", dms(min))
    }

    @Test
    fun minutesCarryIntoDegrees() {
        // 59.9999... минут округляется до 60.000 и переносится в следующий градус (§6).
        val coordinate = Coordinate(0.9999999, 45.9999999)
        assertEquals("N01°00.000′ E046°00.000′", ddm(coordinate))
    }

    @Test
    fun secondsCarryIntoMinutesAndDegrees() {
        // 59.99... секунд округляется до 60.0 и переносится в минуту, затем в градус.
        val coordinate = Coordinate(0.9999999, 45.9999999)
        assertEquals("N01°00′00.0″ E046°00′00.0″", dms(coordinate))
        // Перенос только в минуту без смены градуса: 10°29′59.97″ -> 10°30′00.0″.
        val midMinute = Coordinate(10.499991667, 0.0)
        assertEquals("N10°30′00.0″", CanonicalCoordinateFormatter.formatLatitude(midMinute.latitude, CanonicalCoordinateFormat.DMS))
    }

    @Test
    fun carryAtUpperBoundStaysInRange() {
        // После переноса значение не выходит за допустимый диапазон (§6):
        // 89.99999999 -> ровно N90 во всех форматах; 179.99999999 -> ровно E180.
        val nearMax = Coordinate(89.99999999, 179.99999999)
        assertEquals("N90.00000° E180.00000°", dd(nearMax))
        assertEquals("N90°00.000′ E180°00.000′", ddm(nearMax))
        assertEquals("N90°00′00.0″ E180°00′00.0″", dms(nearMax))
    }

    @Test
    fun eachFormatRoundsIndependentlyFromRawValue() {
        // Запрещено строить DDM из округлённого DD и DMS из округлённого DDM (§6).
        // 8.3334e-6° = 0.00050…′ = 0.030…″: DDM округляет минуты вверх до 00.001′,
        // но DMS обязан считать секунды из исходного значения (00.0″);
        // цепное округление через DDM дало бы 0.001′ = 0.06″ -> 00.1″.
        val value = 0.0000083334
        assertEquals("N00.00001°", CanonicalCoordinateFormatter.formatLatitude(value, CanonicalCoordinateFormat.DD))
        assertEquals("N00°00.001′", CanonicalCoordinateFormatter.formatLatitude(value, CanonicalCoordinateFormat.DDM))
        assertEquals("N00°00′00.0″", CanonicalCoordinateFormatter.formatLatitude(value, CanonicalCoordinateFormat.DMS))
    }

    @Test
    fun digitCountsAreFixed() {
        // Широта — ровно 7 цифр, долгота — ровно 8, ведущие и конечные нули обязательны (§6).
        for (format in CanonicalCoordinateFormat.entries) {
            for (coordinate in listOf(
                Coordinate(0.0, 0.0),
                Coordinate(5.0, 5.0),
                Coordinate(-89.999999, -179.999999),
                Coordinate(12.3456789, -123.456789),
            )) {
                val text = CanonicalCoordinateFormatter.format(coordinate, format)
                val parts = text.split(" ")
                assertEquals(2, parts.size, text)
                assertEquals(7, parts[0].count { it.isDigit() }, "latitude digits in '$text'")
                assertEquals(8, parts[1].count { it.isDigit() }, "longitude digits in '$text'")
            }
        }
    }

    @Test
    fun canonicalAlphabetOnly() {
        // Только цифры, буквы N/S/E/W, символы °, ′, ″, точка и пробел (§6).
        val allowed = ("0123456789NSEW°′″. ").toSet()
        for (format in CanonicalCoordinateFormat.entries) {
            val text = CanonicalCoordinateFormatter.format(Coordinate(-12.345678, 98.7654321), format)
            for (ch in text) {
                check(ch in allowed) { "unexpected char '$ch' in '$text'" }
            }
        }
    }

    @Test
    fun latitudeAlwaysBeforeLongitude() {
        val text = dd(Coordinate(10.0, 20.0))
        check(text.startsWith("N")) { text }
        check(text.indexOf('E') > text.indexOf('N')) { text }
    }

    @Test
    fun outOfModelValuesAreRejected() {
        assertFailsWith<IllegalArgumentException> {
            CanonicalCoordinateFormatter.formatLatitude(90.0000001, CanonicalCoordinateFormat.DD)
        }
        assertFailsWith<IllegalArgumentException> {
            CanonicalCoordinateFormatter.formatLongitude(Double.NaN, CanonicalCoordinateFormat.DD)
        }
        assertFailsWith<IllegalArgumentException> {
            CanonicalCoordinateFormatter.formatLongitude(-180.0000001, CanonicalCoordinateFormat.DMS)
        }
    }

    @Test
    fun formatterRoundTripsWithParser() {
        val samples = listOf(
            Coordinate(0.0, 0.0),
            Coordinate(0.15, 5.12345),
            Coordinate(-33.865, 151.2094),
            Coordinate(89.99999, -179.99999),
            Coordinate(-89.99999, 179.99999),
            Coordinate(90.0, 180.0),
            Coordinate(-90.0, -180.0),
        )
        for (coordinate in samples) {
            for (format in CanonicalCoordinateFormat.entries) {
                val text = CanonicalCoordinateFormatter.format(coordinate, format)
                val parsed = CoordinateInputParser.parse(text)
                check(parsed is CoordinateParseResult.Parsed) { "'$text' -> $parsed" }
                val tolerance = when (format) {
                    CanonicalCoordinateFormat.DD -> 0.5e-5
                    CanonicalCoordinateFormat.DDM -> 0.5e-3 / 60.0
                    CanonicalCoordinateFormat.DMS -> 0.05 / 3600.0
                }
                assertEquals(coordinate.latitude, parsed.value.coordinate.latitude, tolerance, text)
                assertEquals(coordinate.longitude, parsed.value.coordinate.longitude, tolerance, text)
            }
        }
    }
}
