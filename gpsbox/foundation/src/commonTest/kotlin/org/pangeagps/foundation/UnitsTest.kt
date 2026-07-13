package org.pangeagps.foundation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class UnitsTest {

    @Test
    fun distanceValidatesAndConverts() {
        assertEquals(1500.0, Distance.ofKilometers(1.5).meters)
        assertEquals(2.0, Distance(2000.0).kilometers)
        assertEquals(Distance(300.0), Distance(120.0) + Distance(180.0))
        assertTrue(Distance(10.0) < Distance(11.0))
        assertEquals(0.0, Distance.ZERO.meters)
        assertFailsWith<IllegalArgumentException> { Distance(-0.001) }
        assertFailsWith<IllegalArgumentException> { Distance(Double.NaN) }
        assertFailsWith<IllegalArgumentException> { Distance(Double.POSITIVE_INFINITY) }
    }

    @Test
    fun altitudeAllowsNegativeButRequiresFinite() {
        assertEquals(-427.0, Altitude(-427.0).meters) // Мёртвое море — допустимая отрицательная высота.
        assertTrue(Altitude(-427.0) < Altitude(8848.0))
        assertFailsWith<IllegalArgumentException> { Altitude(Double.NaN) }
        assertFailsWith<IllegalArgumentException> { Altitude(Double.NEGATIVE_INFINITY) }
    }

    @Test
    fun speedValidatesAndConverts() {
        assertEquals(36.0, Speed(10.0).kilometersPerHour, 1e-12)
        assertEquals(10.0, Speed.ofKilometersPerHour(36.0).metersPerSecond, 1e-12)
        assertTrue(Speed(5.0) < Speed(6.0))
        assertEquals(0.0, Speed.ZERO.metersPerSecond)
        assertFailsWith<IllegalArgumentException> { Speed(-0.1) }
        assertFailsWith<IllegalArgumentException> { Speed(Double.NaN) }
    }

    @Test
    fun bearingRequiresNormalizedRange() {
        assertEquals(0.0, Bearing.NORTH.degrees)
        assertEquals(359.999, Bearing(359.999).degrees)
        assertFailsWith<IllegalArgumentException> { Bearing(360.0) }
        assertFailsWith<IllegalArgumentException> { Bearing(-0.001) }
        assertFailsWith<IllegalArgumentException> { Bearing(Double.NaN) }
    }

    @Test
    fun bearingFactoryNormalizesAnyFiniteAngle() {
        assertEquals(0.0, Bearing.of(360.0).degrees)
        assertEquals(0.0, Bearing.of(720.0).degrees)
        assertEquals(270.0, Bearing.of(-90.0).degrees)
        assertEquals(0.5, Bearing.of(720.5).degrees, 1e-12)
        assertEquals(359.0, Bearing.of(-361.0).degrees, 1e-12)
        // Крошечное отрицательное значение не должно давать ровно 360.0 после сложения.
        assertEquals(0.0, Bearing.of(-Double.MIN_VALUE).degrees)
        assertFailsWith<IllegalArgumentException> { Bearing.of(Double.POSITIVE_INFINITY) }
    }

    @Test
    fun accuracyRadiusValidates() {
        assertEquals(3.5, AccuracyRadius(3.5).meters)
        assertTrue(AccuracyRadius(3.0) < AccuracyRadius(10.0))
        assertFailsWith<IllegalArgumentException> { AccuracyRadius(-1.0) }
        assertFailsWith<IllegalArgumentException> { AccuracyRadius(Double.NaN) }
    }

    @Test
    fun negativeZeroIsNormalizedEverywhere() {
        // -0.0 нормализуется в 0.0, поэтому equals и hashCode согласованы (контракт equals/hashCode).
        assertEquals(0.0.toBits(), Distance(-0.0).meters.toBits())
        assertEquals(0.0.toBits(), Speed(-0.0).metersPerSecond.toBits())
        assertEquals(0.0.toBits(), AccuracyRadius(-0.0).meters.toBits())
        assertEquals(0.0.toBits(), Altitude(-0.0).meters.toBits())
        assertEquals(0.0.toBits(), Bearing(-0.0).degrees.toBits())

        assertEquals(Altitude(0.0), Altitude(-0.0))
        assertEquals(Altitude(0.0).hashCode(), Altitude(-0.0).hashCode())
        assertEquals(Distance(0.0), Distance(-0.0))
        assertEquals(Distance(0.0).hashCode(), Distance(-0.0).hashCode())
        assertEquals(Bearing.NORTH, Bearing(-0.0))
    }

    @Test
    fun equalsAndHashCodeAreValueBased() {
        assertEquals(Distance(1500.0), Distance.ofKilometers(1.5))
        assertEquals(Distance(1500.0).hashCode(), Distance.ofKilometers(1.5).hashCode())
        assertEquals(Speed(10.0), Speed(10.0))
        assertEquals(AccuracyRadius(5.0), AccuracyRadius(5.0))
        assertTrue(Altitude(1.0) != Altitude(2.0))
        assertTrue(!Distance(1.0).equals(Speed(1.0)))
    }
}
