package uk.co.sundroid.util.astro

import org.junit.Assert.assertEquals
import org.junit.Test
import uk.co.sundroid.util.astro.BodyDayEvent.Event.RISESET
import uk.co.sundroid.util.astro.math.SunCalculator
import uk.co.sundroid.util.location.LatitudeLongitude
import java.util.Calendar
import java.util.TimeZone

class SunCalculatorTest {

    @Test
    fun calculatesExpectedEdinburghSunriseAndSunset() {
        val day = SunCalculator.calcDay(
                LatitudeLongitude("5557N 00312W"),
                calendar("Europe/London", 2020, Calendar.JANUARY, 10),
                RISESET
        )
        assertTime("08:39", day.risingEvent()?.time)
        assertTime("16:01", day.descendingEvent()?.time)
    }

    @Test
    fun calculatesExpectedBrisbaneSunriseAndSunset() {
        val day = SunCalculator.calcDay(
                LatitudeLongitude("2728S 15302E"),
                calendar("Australia/Brisbane", 2020, Calendar.JANUARY, 10),
                RISESET
        )
        assertTime("05:02", day.risingEvent()?.time)
        assertTime("18:47", day.descendingEvent()?.time)
    }

    @Test
    fun detectsPolarNightAndMidnightSunForTromso() {
        val location = LatitudeLongitude("6939N 01857E")

        val polarNight = SunCalculator.calcDay(location, calendar("Europe/Oslo", 2020, Calendar.JANUARY, 10), RISESET)
        assertEquals(RiseSetType.SET, polarNight.riseSetType)

        val midnightSun = SunCalculator.calcDay(location, calendar("Europe/Oslo", 2020, Calendar.JUNE, 10), RISESET)
        assertEquals(RiseSetType.RISEN, midnightSun.riseSetType)
    }

    private fun calendar(zoneId: String, year: Int, month: Int, day: Int): Calendar {
        return Calendar.getInstance(TimeZone.getTimeZone(zoneId)).apply {
            set(year, month, day, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }

    private fun assertTime(expected: String, actual: Calendar?) {
        requireNotNull(actual)
        val actualTime = "%02d:%02d".format(actual.get(Calendar.HOUR_OF_DAY), actual.get(Calendar.MINUTE))
        assertEquals(expected, actualTime)
    }

}
