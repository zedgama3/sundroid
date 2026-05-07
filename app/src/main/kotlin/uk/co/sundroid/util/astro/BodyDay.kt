package uk.co.sundroid.util.astro

import java.util.*
import uk.co.sundroid.util.astro.BodyDayEvent.Direction.DESCENDING
import uk.co.sundroid.util.astro.BodyDayEvent.Direction.RISING
import uk.co.sundroid.util.astro.BodyDayEvent.Direction.TRANSIT as TRANSIT_DIRECTION
import uk.co.sundroid.util.astro.BodyDayEvent.Event.RISESET
import uk.co.sundroid.util.astro.BodyDayEvent.Event.TRANSIT as TRANSIT_EVENT


open class BodyDay {

    var events: MutableSet<BodyDayEvent> = TreeSet()

    var riseSetType: RiseSetType? = null

    var uptimeHours: Double = 0.0

    fun addEvent(event: BodyDayEvent) {
        when (event.direction) {
            RISING -> {
                events.add(event)
                if (eventUp[event.event] == null) eventUp[event.event] = event
            }
            DESCENDING -> {
                events.add(event)
                if (eventDown[event.event] == null) eventDown[event.event] = event
            }
            TRANSIT_DIRECTION -> {
                eventTransit[event.event] = event
            }
        }
    }

    fun addTransit(time: Calendar, elevation: Double, azimuth: Double? = null) {
        addEvent(BodyDayEvent(TRANSIT_EVENT, TRANSIT_DIRECTION, time, azimuth, elevation))
    }

    fun risingEvent(event: BodyDayEvent.Event = RISESET): BodyDayEvent? = eventUp[event]

    fun descendingEvent(event: BodyDayEvent.Event = RISESET): BodyDayEvent? = eventDown[event]

    fun transitEvent(event: BodyDayEvent.Event = TRANSIT_EVENT): BodyDayEvent? = eventTransit[event]

    fun length(): Double {
        val rise = eventUp[RISESET]
        val set = eventDown[RISESET]
        if (rise != null && set != null) {
            return (set.time.timeInMillis - rise.time.timeInMillis) / (1000.0 * 60.0 * 60.0)
        } else if (rise == null && set == null && (transitEvent()?.elevation ?: 0.0) < 0) {
            return 0.0
        }
        return 24.0
    }

    fun type(event: BodyDayEvent.Event): RiseSetType? {
        if (eventUp[event] == null && eventDown[event] == null) {
            return if ((transitEvent()?.elevation ?: 0.0) > 0) {
                RiseSetType.RISEN
            } else {
                RiseSetType.SET
            }
        }
        return null
    }

    val eventUp: MutableMap<BodyDayEvent.Event, BodyDayEvent> = EnumMap(BodyDayEvent.Event::class.java)
    val eventDown: MutableMap<BodyDayEvent.Event, BodyDayEvent> = EnumMap(BodyDayEvent.Event::class.java)
    val eventTransit: MutableMap<BodyDayEvent.Event, BodyDayEvent> = EnumMap(BodyDayEvent.Event::class.java)
    val eventType: MutableMap<BodyDayEvent.Event, RiseSetType> = EnumMap(BodyDayEvent.Event::class.java)

}
