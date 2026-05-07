package uk.co.sundroid.util.astro

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import uk.co.sundroid.util.astro.YearData.Event
import uk.co.sundroid.util.astro.YearData.EventType
import java.util.Calendar
import java.util.TimeZone

class YearDataTest {

    @Test
    fun includesGeneratedEventsFor2026() {
        val events = YearData.getYearEvents(2026, TimeZone.getTimeZone("UTC"))

        assertEquals(10, events.size)
        assertEvent(events, EventType.MARCH_EQUINOX, Calendar.MARCH, 20, "14:46")
        assertEvent(events, EventType.TOTAL_SOLAR, Calendar.AUGUST, 12, "17:47")
        assertEvent(events, EventType.TOTAL_LUNAR, Calendar.MARCH, 3, "11:35")
    }

    @Test
    fun includesGeneratedEventsThrough2099() {
        val events = YearData.getYearEvents(2099, TimeZone.getTimeZone("UTC"))

        assertEquals(9, events.size)
        assertEvent(events, EventType.ANNULAR_SOLAR, Calendar.MARCH, 21, "22:55")
        assertEvent(events, EventType.TOTAL_SOLAR, Calendar.SEPTEMBER, 14, "16:58")
        assertEvent(events, EventType.PARTIAL_LUNAR, Calendar.APRIL, 5, "08:31")
    }

    private fun assertEvent(events: Set<Event>, type: EventType, month: Int, day: Int, time: String) {
        val event = events.firstOrNull {
            it.type == type &&
                    it.time.get(Calendar.MONTH) == month &&
                    it.time.get(Calendar.DAY_OF_MONTH) == day
        }
        assertNotNull(event)
        assertEquals(time, "%02d:%02d".format(event!!.time.get(Calendar.HOUR_OF_DAY), event.time.get(Calendar.MINUTE)))
    }
}
