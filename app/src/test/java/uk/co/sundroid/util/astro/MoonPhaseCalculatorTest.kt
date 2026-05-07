package uk.co.sundroid.util.astro

import org.junit.Assert.assertEquals
import org.junit.Test
import uk.co.sundroid.util.astro.math.MoonPhaseCalculator
import java.util.Calendar
import java.util.TimeZone

class MoonPhaseCalculatorTest {

    @Test
    fun calculatesKnownFullMoonInJanuary2020() {
        val utc = TimeZone.getTimeZone("UTC")
        val event = MoonPhaseCalculator.getYearEvents(2020, utc)
                .first { it.phase == MoonPhase.FULL }

        assertEquals(MoonPhase.FULL, event.phase)
        assertEquals(Calendar.JANUARY, event.time.get(Calendar.MONTH))
        assertEquals(10, event.time.get(Calendar.DAY_OF_MONTH))
    }
}
