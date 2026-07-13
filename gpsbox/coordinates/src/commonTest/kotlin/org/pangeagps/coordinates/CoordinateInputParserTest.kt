package org.pangeagps.coordinates

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.pangeagps.foundation.Coordinate

/**
 * Тесты детерминированного парсера
 * (уровень 2, «Офлайн-поиск и ввод координат», §7-§8 и §12: случаи 9-13).
 */
class CoordinateInputParserTest {

    private fun parsed(input: String, declaredAxisOrder: AxisOrder = AxisOrder.LATITUDE_LONGITUDE): ParsedCoordinate {
        val result = CoordinateInputParser.parse(input, declaredAxisOrder)
        assertIs<CoordinateParseResult.Parsed>(result, "input: '$input' -> $result")
        return result.value
    }

    private fun failed(input: String): CoordinateParseError {
        val result = CoordinateInputParser.parse(input)
        assertIs<CoordinateParseResult.Failed>(result, "input: '$input' -> $result")
        return result.error
    }

    private fun needsChoice(input: String): CoordinateParseResult.NeedsUserChoice {
        val result = CoordinateInputParser.parse(input)
        assertIs<CoordinateParseResult.NeedsUserChoice>(result, "input: '$input' -> $result")
        return result
    }

    private fun assertCoordinate(expectedLat: Double, expectedLon: Double, actual: ParsedCoordinate, tolerance: Double = 1e-9) {
        assertEquals(expectedLat, actual.coordinate.latitude, tolerance)
        assertEquals(expectedLon, actual.coordinate.longitude, tolerance)
    }

    // ------------------------------------------------------------- DD

    @Test
    fun signedDecimalDegreesPair() {
        assertCoordinate(55.75, 37.61, parsed("55.75, 37.61"))
        assertCoordinate(55.75, -37.61, parsed("55.75, -37.61"))
        assertCoordinate(-55.75, 37.61, parsed("-55.75 37.61"))
        assertCoordinate(55.75, 37.61, parsed("55.75; 37.61"))
        assertCoordinate(50.5, -3.2, parsed("+50.5, -3.2"))
        assertEquals(CoordinateSourceFormat.DECIMAL_DEGREES, parsed("55.75, 37.61").sourceFormat)
        assertEquals(AxisOrder.LATITUDE_LONGITUDE, parsed("55.75, 37.61").axisOrder)
    }

    @Test
    fun hemisphereLettersPrefixAndSuffix() {
        assertCoordinate(55.75, 37.61, parsed("N55.75 E37.61"))
        assertCoordinate(55.75, 37.61, parsed("55.75N, 37.61E"))
        assertCoordinate(-55.75, -37.61, parsed("S55.75 W37.61"))
        assertCoordinate(-55.75, 37.61, parsed("55.75S 37.61E"))
        assertCoordinate(55.75, 37.61, parsed("n55.75 e37.61"))
        assertCoordinate(55.75, 37.61, parsed("N 55.75, E 37.61"))
    }

    @Test
    fun hemisphereLettersDefineAxesInAnyOrder() {
        val result = parsed("E37.61 N55.75")
        assertCoordinate(55.75, 37.61, result)
        assertEquals(AxisOrder.LONGITUDE_LATITUDE, result.axisOrder)
        assertTrue(!result.axesSwappedFromInput)

        val single = parsed("W37.61 55.75")
        assertCoordinate(55.75, -37.61, single)
        assertEquals(AxisOrder.LONGITUDE_LATITUDE, single.axisOrder)
    }

    @Test
    fun oneMarkedComponentFixesTheOther() {
        assertCoordinate(-55.75, 37.61, parsed("55.75S 37.61"))
        assertCoordinate(55.75, 37.61, parsed("55.75 37.61E"))
    }

    @Test
    fun compactFormsWithoutSeparators() {
        assertCoordinate(55.5, 37.6, parsed("N55.5E37.6"))
        assertCoordinate(55.5, 37.6, parsed("55.5N37.6E"))
    }

    @Test
    fun spacedLetterTightToNextNumberIsItsPrefix() {
        // «55 N37°30'»: буква вплотную к следующему числу — префикс этого числа,
        // оси распределяются буквой: широта 37.5, долгота 55.
        assertCoordinate(37.5, 55.0, parsed("55 N37°30′"))
        // «55.5 N 37.6 E»: буквы отделены пробелами с обеих сторон — суффиксы своих чисел.
        assertCoordinate(55.5, 37.6, parsed("55.5 N 37.6 E"))
    }

    @Test
    fun degreesOnlyWithHemispheres() {
        assertCoordinate(55.0, 37.0, parsed("N55 E37"))
        assertCoordinate(55.0, 37.0, parsed("55° 37°"))
        assertCoordinate(-12.0, -170.0, parsed("12S 170W"))
    }

    // ------------------------------------------------------------- DDM / DMS

    @Test
    fun degreesDecimalMinutes() {
        val result = parsed("N55°45.6′ E037°36.6′")
        assertCoordinate(55.76, 37.61, result, 1e-12)
        assertEquals(CoordinateSourceFormat.DEGREES_DECIMAL_MINUTES, result.sourceFormat)
        assertCoordinate(55.76, 37.61, parsed("55°45.6' N 37°36.6' E"), 1e-12)
    }

    @Test
    fun degreesMinutesSeconds() {
        val result = parsed("55°45′36.0″N 37°36′36.0″E")
        assertCoordinate(55.76, 37.61, result, 1e-12)
        assertEquals(CoordinateSourceFormat.DEGREES_MINUTES_SECONDS, result.sourceFormat)
        assertCoordinate(55.76, 37.61, parsed("55 °45 '36 \"N 37 °36 '36 \"E"), 1e-12)
        assertCoordinate(-33.865, 151.2094, parsed("S33°51′54.0″ E151°12′33.84″"), 1e-9)
    }

    @Test
    fun typographicEquivalentsAreNormalized() {
        assertCoordinate(55.76, 37.61, parsed("55º45.6’N 37º36.6’E"), 1e-12)
        assertCoordinate(55.76, 37.61, parsed("55°45'36''N 37°36'36''E"), 1e-12)
        assertCoordinate(55.76, 37.61, parsed("55˚45′36″N 37˚36′36″E"), 1e-12)
        assertCoordinate(-55.75, 37.61, parsed("−55.75, 37.61"), 1e-12)
        assertCoordinate(55.75, 37.61, parsed("55.75, 37.61"))
        assertCoordinate(55.75, 37.61, parsed(" 55.75  37.61\t"))
    }

    @Test
    fun unmarkedMinutesAfterDegreeSign() {
        assertCoordinate(55.76, 37.61, parsed("N55° 45.6 E37° 36.6"), 1e-12)
    }

    @Test
    fun mixedFormatsReportTheRicherFormat() {
        assertEquals(
            CoordinateSourceFormat.DEGREES_DECIMAL_MINUTES,
            parsed("N55.75 E037°36.6′").sourceFormat,
        )
    }

    // ------------------------------------------------------------- decimal comma

    @Test
    fun decimalCommaAcceptedWhenAxesSeparationIsUnambiguous() {
        assertCoordinate(55.75, 37.61, parsed("55,75 37,61"))
        assertCoordinate(55.75, 37.61, parsed("55,75, 37,61"))
        assertCoordinate(55.75, 37.61, parsed("55,75; 37,61"))
        assertCoordinate(55.76, 37.61, parsed("55°45,6′N 37°36,6′E"), 1e-12)
    }

    @Test
    fun tightCommaChainIsRefused() {
        // «55,75,37,61» не имеет однозначного разделения осей и не угадывается (§7).
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("55,75,37,61"))
    }

    @Test
    fun integerCommaPairUsesCanonicalAssumption() {
        // Для пары чисел без маркеров каноническое предположение — «широта, долгота» (§8).
        assertCoordinate(5.0, 25.0, parsed("5,25"))
    }

    // ------------------------------------------------------------- declared axis order

    @Test
    fun declaredLongitudeLatitudeOrderIsAppliedExplicitly() {
        val result = parsed("137.62, 55.75", AxisOrder.LONGITUDE_LATITUDE)
        assertCoordinate(55.75, 137.62, result)
        assertEquals(AxisOrder.LONGITUDE_LATITUDE, result.axisOrder)
        assertTrue(!result.axesSwappedFromInput)
    }

    // ------------------------------------------------------------- ambiguity: swapped axes

    @Test
    fun swappedAxesAreNeverAppliedSilently() {
        val choice = needsChoice("137.62, 55.75")
        assertEquals(CoordinateAmbiguityReason.AXES_SWAP_CANDIDATE, choice.reason)
        assertEquals(1, choice.candidates.size)
        val candidate = choice.candidates.single()
        assertCoordinate(55.75, 137.62, candidate)
        assertTrue(candidate.axesSwappedFromInput)
        assertEquals(AxisOrder.LONGITUDE_LATITUDE, candidate.axisOrder)
    }

    @Test
    fun swappedAxesCandidateUnderDeclaredLongitudeLatitude() {
        val result = CoordinateInputParser.parse("55.75, 137.62", AxisOrder.LONGITUDE_LATITUDE)
        assertIs<CoordinateParseResult.NeedsUserChoice>(result)
        assertEquals(CoordinateAmbiguityReason.AXES_SWAP_CANDIDATE, result.reason)
        assertCoordinate(55.75, 137.62, result.candidates.single())
    }

    // ------------------------------------------------------------- errors: ranges

    @Test
    fun latitudeOutOfRangeWithExplicitHemisphere() {
        assertEquals(CoordinateParseError.LatitudeOutOfRange(91.5), failed("N91.5 E37.2"))
        assertEquals(CoordinateParseError.LatitudeOutOfRange(-90.0001), failed("90.0001S 0E"))
    }

    @Test
    fun longitude181IsNotWrappedToMinus179() {
        assertEquals(CoordinateParseError.LongitudeOutOfRange(181.0), failed("55.75, 181"))
        assertEquals(CoordinateParseError.LongitudeOutOfRange(180.5), failed("N10 E180.5"))
    }

    @Test
    fun bothAxesOutOfRange() {
        assertEquals(CoordinateParseError.LatitudeOutOfRange(91.5), failed("91.5, 200"))
    }

    @Test
    fun boundaryValuesParse() {
        assertCoordinate(90.0, 180.0, parsed("90, 180"))
        assertCoordinate(-90.0, -180.0, parsed("-90, -180"))
        assertCoordinate(90.0, 180.0, parsed("N90°00′00.0″ E180°00′00.0″"))
    }

    @Test
    fun minutesAndSecondsOutOfRange() {
        assertEquals(CoordinateParseError.MinutesOutOfRange(60.0), failed("55°60′N 37°00′E"))
        assertEquals(CoordinateParseError.SecondsOutOfRange(61.5), failed("55°10′61.5″N 37°00′00″E"))
    }

    @Test
    fun ninetyDegreesWithNonZeroMinutesIsOutOfRange() {
        val error = failed("N90°00.001′ E000°00.000′")
        assertIs<CoordinateParseError.LatitudeOutOfRange>(error)
    }

    // ------------------------------------------------------------- errors: conflicts

    @Test
    fun signAndHemisphereConflict() {
        assertIs<CoordinateParseError.SignAndHemisphereConflict>(failed("N-55.75 37.61"))
        assertIs<CoordinateParseError.SignAndHemisphereConflict>(failed("S-55.75 E37.61"))
    }

    @Test
    fun explicitPlusConflictsWithSouthAndWest() {
        // «S+55» не превращается молча в -55: явный плюс противоречит южному полушарию.
        assertIs<CoordinateParseError.SignAndHemisphereConflict>(failed("S+55 E37"))
        assertIs<CoordinateParseError.SignAndHemisphereConflict>(failed("+55S 37"))
        assertIs<CoordinateParseError.SignAndHemisphereConflict>(failed("N55 W+37"))
        // Явный плюс согласован с северным и восточным полушариями.
        assertCoordinate(55.0, 37.0, parsed("N+55 E+37"))
    }

    @Test
    fun newlineSeparatedPairParses() {
        assertCoordinate(55.75, 37.61, parsed("55.75\n37.61"))
        assertCoordinate(55.75, 37.61, parsed("55,75\r\n37,61"))
        assertCoordinate(55.76, 37.61, parsed("N55°45.6′\nE037°36.6′"), 1e-12)
    }

    @Test
    fun hemisphereAxisConflict() {
        assertIs<CoordinateParseError.HemisphereAxisConflict>(failed("N55.75 N37.61"))
        assertIs<CoordinateParseError.HemisphereAxisConflict>(failed("N55.75 S37.61"))
        assertIs<CoordinateParseError.HemisphereAxisConflict>(failed("E55.75 W37.61"))
    }

    @Test
    fun fractionalDegreesWithMinutesAreMalformed() {
        assertIs<CoordinateParseError.MalformedInput>(failed("55.5°30′N 37°00′E"))
        assertIs<CoordinateParseError.MalformedInput>(failed("55°30.5′15″N 37°00′00″E"))
    }

    // ------------------------------------------------------------- errors: junk

    @Test
    fun emptyAndBlankInput() {
        assertIs<CoordinateParseError.EmptyInput>(failed(""))
        assertIs<CoordinateParseError.EmptyInput>(failed("   \t "))
    }

    @Test
    fun junkInputYieldsNoCoordinate() {
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("hello world"))
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("NaN NaN"))
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("Infinity, -Infinity"))
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("55.75"))
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("координаты не указаны"))
    }

    @Test
    fun numericRangeWithSpacedDashIsNotACoordinatePair() {
        // «55 - 60» — диапазон, а не пара «широта, минус шестьдесят»: знак связывается
        // только вплотную с цифрами.
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("55 - 60"))
        // Плотный знак после разделителя — действительно отрицательная долгота.
        assertCoordinate(55.0, -60.0, parsed("55, -60"))
        assertCoordinate(55.0, -60.0, parsed("55 -60"))
    }

    @Test
    fun exponentNotationIsNotACoordinate() {
        // Экспоненциальная запись не принимается как человекочитаемый ввод координат.
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("1e2 3"))
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("1E2, 3"))
    }

    // ------------------------------------------------------------- geo: URI (RFC 5870)

    @Test
    fun geoUriBasic() {
        val result = parsed("geo:55.75,37.61")
        assertCoordinate(55.75, 37.61, result)
        assertEquals(CoordinateSourceFormat.GEO_URI, result.sourceFormat)
        assertEquals(AxisOrder.LATITUDE_LONGITUDE, result.axisOrder)
        assertNull(result.altitude)
        assertNull(result.uncertainty)
    }

    @Test
    fun geoUriWithAltitudeAndUncertainty() {
        val result = parsed("geo:48.2010,16.3695,183")
        assertCoordinate(48.2010, 16.3695, result)
        assertEquals(183.0, result.altitude?.meters)

        val withU = parsed("geo:60.0,17.0;u=35")
        assertEquals(35.0, withU.uncertainty?.meters)
    }

    @Test
    fun geoUriSchemeAndParametersAreCaseInsensitive() {
        assertCoordinate(55.75, 37.61, parsed("GEO:55.75,37.61"))
        assertCoordinate(55.75, 37.61, parsed("geo:55.75,37.61;crs=WGS84"))
        assertCoordinate(55.75, 37.61, parsed("geo:55.75,37.61;CRS=wgs84;u=10"))
    }

    @Test
    fun geoUriNegativeZeroEqualsZero() {
        val result = parsed("geo:-0,-0")
        assertEquals(Coordinate(0.0, 0.0), result.coordinate)
    }

    @Test
    fun geoUriUnknownCrsIsNotInterpreted() {
        assertEquals(
            CoordinateParseError.UnsupportedCoordinateSystem("moon-2011"),
            failed("geo:55.75,37.61;crs=Moon-2011"),
        )
    }

    @Test
    fun geoUriRangeErrors() {
        assertEquals(CoordinateParseError.LatitudeOutOfRange(91.0), failed("geo:91,0"))
        assertEquals(CoordinateParseError.LongitudeOutOfRange(-180.1), failed("geo:0,-180.1"))
        assertCoordinate(0.0, 180.0, parsed("geo:0,180"))
        assertCoordinate(0.0, -180.0, parsed("geo:0,-180"))
    }

    @Test
    fun geoUriStrictNumberGrammar() {
        // Знак «+», пробелы, пустые части и экспонента запрещены грамматикой RFC 5870.
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:+55.75,37.61"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:55.75, 37.61"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:55.75"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:55.75,37.61,12,9"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:5.5e1,37.61"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:55.,37.61"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:55.75,37.61;u=-3"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:55.75,37.61;u=1;u=2"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:"))
    }

    @Test
    fun geoUriDigitCountsFollowRfc5870() {
        // Широта — не более 2 цифр целой части, долгота — не более 3 (RFC 5870, §3.3).
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:000,0"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:0,0000"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:055.7,37.6"))
        assertCoordinate(0.0, 0.0, parsed("geo:00,000"))
        assertCoordinate(55.75, 137.61, parsed("geo:55.75,137.61"))
    }

    @Test
    fun geoUriParameterOrderIsEnforced() {
        // Порядок RFC 5870: crs, затем u, затем параметры-расширения.
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:1,2;u=3;crs=wgs84"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:1,2;foo=bar;u=3"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:1,2;foo=bar;crs=wgs84"))
        assertCoordinate(1.0, 2.0, parsed("geo:1,2;crs=wgs84;u=3;foo=bar"))
        assertCoordinate(1.0, 2.0, parsed("geo:1,2;u=3;foo=bar"))
    }

    @Test
    fun geoUriParameterGrammarIsEnforced() {
        // pname — labeltext (буквы, цифры, дефис); pvalue — paramchar с корректным %HH.
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:1,2;па-рам=1"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:1,2;x=%zz"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:1,2;x=%2"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:1,2;x=a/b"))
        assertIs<CoordinateParseError.MalformedGeoUri>(failed("geo:1,2;x="))
        assertCoordinate(1.0, 2.0, parsed("geo:1,2;x=%2Fa-b.c"))
        assertCoordinate(1.0, 2.0, parsed("geo:1,2;flag"))
    }

    @Test
    fun geoUriNonFiniteNumbersAreRejected() {
        val hugeAltitude = "geo:1,2," + "9".repeat(400)
        assertIs<CoordinateParseError.MalformedGeoUri>(failed(hugeAltitude))
        val hugeUncertainty = "geo:1,2;u=" + "9".repeat(400)
        assertIs<CoordinateParseError.MalformedGeoUri>(failed(hugeUncertainty))
    }

    @Test
    fun geoUriTrailingSentencePunctuationIsTolerated() {
        assertCoordinate(55.75, 37.61, parsed("geo:55.75,37.61."))
        assertCoordinate(55.75, 37.61, parsed("см. geo:55.75,37.61, а дальше по тексту"))
    }

    // ------------------------------------------------------------- coordinates inside text

    @Test
    fun coordinateInsideExplanatoryText() {
        assertCoordinate(55.75, 37.61, parsed("Точка сбора: 55.75, 37.61 — у моста"))
        assertCoordinate(55.76, 37.61, parsed("Найдено место N55°45.6′ E037°36.6′ у дороги"), 1e-12)
        assertCoordinate(55.75, 37.61, parsed("см. geo:55.75,37.61 в сообщении"))
    }

    @Test
    fun multipleCoordinatesInTextRequireChoice() {
        val choice = needsChoice("A: 55.75, 37.61; B: 48.85, 2.35")
        assertEquals(CoordinateAmbiguityReason.MULTIPLE_COORDINATES_IN_TEXT, choice.reason)
        assertEquals(2, choice.candidates.size)
    }

    @Test
    fun duplicateMentionsOfSameCoordinateCollapse() {
        assertCoordinate(55.75, 37.61, parsed("55.75, 37.61 (продублировано: 55.75, 37.61)"))
    }

    @Test
    fun geoUriWithTrailingTextIsFoundViaTextScan() {
        assertCoordinate(55.75, 37.61, parsed("geo:55.75,37.61 — маркер"))
    }

    @Test
    fun swapCandidateInsideTextIsOfferedNotApplied() {
        val choice = needsChoice("отметка 137.62, 55.75 на карте")
        assertEquals(CoordinateAmbiguityReason.AXES_SWAP_CANDIDATE, choice.reason)
        assertCoordinate(55.75, 137.62, choice.candidates.single())
    }

    @Test
    fun invalidPairInsideTextIsNotReportedAsRangeError() {
        // В свободном тексте всплывают только успешные интерпретации; числа «2026, 55»
        // из прозы не превращаются в ошибку диапазона.
        assertIs<CoordinateParseError.NoCoordinateFound>(failed("итоги 2026, 55 пунктов"))
    }

    // ------------------------------------------------------------- metadata

    @Test
    fun negativeZeroInputNormalizes() {
        val result = parsed("-0.0, -0.0")
        assertEquals(Coordinate(0.0, 0.0), result.coordinate)
        assertEquals(0.0.toBits(), result.coordinate.latitude.toBits())
    }

    @Test
    fun southZeroIsZero() {
        assertEquals(Coordinate(0.0, 0.0), parsed("S0.0 W0.0").coordinate)
    }

    @Test
    fun highPrecisionInputSurvives() {
        val result = parsed("55.755831299, 37.617672511")
        assertEquals(55.755831299, result.coordinate.latitude, 1e-12)
        assertEquals(37.617672511, result.coordinate.longitude, 1e-12)
    }
}
