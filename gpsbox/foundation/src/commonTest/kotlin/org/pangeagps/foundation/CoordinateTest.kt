package org.pangeagps.foundation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CoordinateTest {

    @Test
    fun acceptsFullValidRange() {
        Coordinate(0.0, 0.0)
        Coordinate(90.0, 180.0)
        Coordinate(-90.0, -180.0)
        Coordinate(55.7558, 37.6173)
        Coordinate(-33.865, 151.2094)
    }

    @Test
    fun boundaryValuesAreInclusive() {
        assertEquals(90.0, Coordinate(90.0, 0.0).latitude)
        assertEquals(-90.0, Coordinate(-90.0, 0.0).latitude)
        assertEquals(180.0, Coordinate(0.0, 180.0).longitude)
        assertEquals(-180.0, Coordinate(0.0, -180.0).longitude)
    }

    @Test
    fun longitude180AndMinus180AreDistinctStoredValues() {
        assertEquals(180.0, Coordinate(0.0, 180.0).longitude)
        assertEquals(-180.0, Coordinate(0.0, -180.0).longitude)
        assertNotEquals(Coordinate(0.0, 180.0), Coordinate(0.0, -180.0))
    }

    @Test
    fun rejectsNaN() {
        assertFailsWith<IllegalArgumentException> { Coordinate(Double.NaN, 0.0) }
        assertFailsWith<IllegalArgumentException> { Coordinate(0.0, Double.NaN) }
    }

    @Test
    fun rejectsInfinity() {
        assertFailsWith<IllegalArgumentException> { Coordinate(Double.POSITIVE_INFINITY, 0.0) }
        assertFailsWith<IllegalArgumentException> { Coordinate(0.0, Double.NEGATIVE_INFINITY) }
    }

    @Test
    fun rejectsOutOfRange() {
        assertFailsWith<IllegalArgumentException> { Coordinate(90.0000001, 0.0) }
        assertFailsWith<IllegalArgumentException> { Coordinate(-90.0000001, 0.0) }
        assertFailsWith<IllegalArgumentException> { Coordinate(0.0, 180.0000001) }
        assertFailsWith<IllegalArgumentException> { Coordinate(0.0, -180.0000001) }
        assertFailsWith<IllegalArgumentException> { Coordinate(91.0, 0.0) }
        assertFailsWith<IllegalArgumentException> { Coordinate(0.0, 181.0) }
    }

    @Test
    fun normalizesNegativeZero() {
        val coordinate = Coordinate(-0.0, -0.0)
        assertEquals(0.0.toBits(), coordinate.latitude.toBits())
        assertEquals(0.0.toBits(), coordinate.longitude.toBits())
        assertEquals(Coordinate(0.0, 0.0), coordinate)
        assertEquals(Coordinate(0.0, 0.0).hashCode(), coordinate.hashCode())
    }

    @Test
    fun equalityAndHashCodeFollowValues() {
        assertEquals(Coordinate(55.75, 37.61), Coordinate(55.75, 37.61))
        assertEquals(Coordinate(55.75, 37.61).hashCode(), Coordinate(55.75, 37.61).hashCode())
        assertNotEquals(Coordinate(55.75, 37.61), Coordinate(37.61, 55.75))
    }

    @Test
    fun createOrNullMirrorsValidation() {
        assertNull(Coordinate.createOrNull(Double.NaN, 0.0))
        assertNull(Coordinate.createOrNull(90.5, 0.0))
        assertNull(Coordinate.createOrNull(0.0, -180.5))
        assertEquals(Coordinate(12.5, -140.25), Coordinate.createOrNull(12.5, -140.25))
    }

    @Test
    fun validationHelpersMatchModel() {
        assertTrue(Coordinate.isValidLatitude(90.0))
        assertTrue(Coordinate.isValidLongitude(-180.0))
        assertTrue(!Coordinate.isValidLatitude(Double.NaN))
        assertTrue(!Coordinate.isValidLatitude(90.000001))
        assertTrue(!Coordinate.isValidLongitude(Double.POSITIVE_INFINITY))
        assertTrue(!Coordinate.isValidLongitude(-180.000001))
    }
}
