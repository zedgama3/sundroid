package uk.co.sundroid.activity.data.fragments

import android.app.Activity
import android.graphics.Point
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.view.Surface
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import androidx.lifecycle.lifecycleScope
import uk.co.sundroid.R
import uk.co.sundroid.activity.MainActivity
import uk.co.sundroid.activity.data.fragments.dialogs.settings.TrackerSettingsFragment
import uk.co.sundroid.util.astro.Body
import uk.co.sundroid.util.astro.BodyDayEvent.Direction.DESCENDING
import uk.co.sundroid.util.astro.BodyDayEvent.Direction.RISING
import uk.co.sundroid.util.astro.BodyDayEvent.Event.RISESET
import uk.co.sundroid.util.astro.Position
import uk.co.sundroid.util.astro.image.TrackerImage
import uk.co.sundroid.util.astro.math.BodyPositionCalculator
import uk.co.sundroid.util.geometry.*
import uk.co.sundroid.util.prefs.Prefs
import uk.co.sundroid.util.time.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

import java.math.BigDecimal
import java.math.RoundingMode
import java.util.*
import uk.co.sundroid.databinding.FragDataTrackerBinding

class TrackerFragment : AbstractTimeFragment(), SensorEventListener, TrackerMapFragment.MapCenterListener {

    private var trackerImage: TrackerImage? = null

    private var imageJob: Job? = null

    private var magneticDeclination = 0.0
    private var rotation: Int = 0
    private val rotationMatrix = FloatArray(9)
    private val orientationValues = FloatArray(3)

    override val layout: Int
        get() = R.layout.frag_data_tracker

    private fun trackerBinding(): FragDataTrackerBinding? {
        val root = view ?: return null
        return FragDataTrackerBinding.bind(root)
    }

    override fun onResume() {
        super.onResume()
        val activity = activity ?: return
        rotation = when (displayRotation(activity)) {
            Surface.ROTATION_90 -> 90
            Surface.ROTATION_180 -> 180
            Surface.ROTATION_270 -> 270
            else -> 0
        }
        setSubtitle()
        (activity as MainActivity).apply {
            setViewConfigurationCallback({ openSettingsDialog() })
        }
        initialise()
        registerCompass()
    }

    override fun onPause() {
        unregisterCompass()
        val mapFragment = childFragmentManager.findFragmentByTag(MAP_TAG)
        if (mapFragment != null) {
            childFragmentManager
                    .beginTransaction()
                    .remove(mapFragment)
                    .commit()
        }
        super.onPause()
    }

    override fun onDestroyView() {
        imageJob?.cancel()
        imageJob = null
        super.onDestroyView()
    }

    override fun initialise() {
        val b = trackerBinding() ?: return
        if (prefs.showElement("tipTracker", true)) {
            modify(b.tip, visibility = VISIBLE)
            b.tipHide.setOnClickListener {
                prefs.setShowElement("tipTracker", false)
                modify(b.tip, visibility = GONE)
                initialise()
            }
        }

        val body = Prefs.sunTrackerBody(requireContext())
        val mode = Prefs.sunTrackerMode(requireContext())
        val mapType = Prefs.sunTrackerMapType(requireContext())

        if (mode == "radar" && Prefs.sunTrackerCompass(requireContext())) {
            magneticDeclination = getMagneticDeclination(getLocation().location, getDateCalendar())
        }

        unregisterCompass()

        if (Prefs.sunTrackerText(requireContext()) && body != null) {
            modify(b.trackerText, visibility = VISIBLE)
        } else {
            modify(b.trackerText, visibility = GONE)
        }

        trackerImage = TrackerImage(TrackerImage.TrackerStyle.forMode(mode, mapType), requireContext(), getLocation().location)
        trackerImage!!.setDate(getDateCalendar(), getTimeCalendar())
        b.trackerImageView.setTrackerImage(trackerImage!!)

        if (mode != "radar") {
            modify(b.trackerMapContainer, visibility = VISIBLE)
            modify(b.trackerRadarContainer, visibility = VISIBLE)

            val mapFragment = TrackerMapFragment.newInstance(getLocation())
            childFragmentManager
                    .beginTransaction()
                    .replace(R.id.trackerMapContainer, mapFragment, MAP_TAG)
                    .commit()
            b.trackerImageView.setDirection(0f)
        } else {
            modify(b.trackerMapContainer, visibility = GONE)
            modify(b.trackerRadarContainer, visibility = VISIBLE)
            b.trackerImageView.setCenter(Point(Int.MIN_VALUE, Int.MIN_VALUE))

            val mapFragment = childFragmentManager.findFragmentByTag(MAP_TAG)
            if (mapFragment != null) {
                childFragmentManager
                        .beginTransaction()
                        .remove(mapFragment)
                        .commit()
            }

            if (Prefs.sunTrackerCompass(requireContext())) {
                registerCompass()
            } else {
                b.trackerImageView.setDirection(0f)
            }
        }

        startImageUpdate(false)
    }

    override fun updateData(view: View, timeOnly: Boolean) {
        startImageUpdate(timeOnly)
        setSubtitle()
    }

    private fun setSubtitle() {
        val body = Prefs.sunTrackerBody(requireContext())
        val bodyName = if (body == null) "All" else body.name.substring(0, 1) + body.name.substring(1).lowercase(Locale.getDefault())
        (activity as MainActivity).apply {
            setToolbarSubtitle("Tracker: $bodyName")
        }
    }

    private fun openSettingsDialog() {
        val settingsDialog = TrackerSettingsFragment.newInstance()
        settingsDialog.show(parentFragmentManager, "trackerSettings")
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (!isSafe || Prefs.sunTrackerMode(requireContext()) != "radar") {
            return
        }
        if (Prefs.sunTrackerCompass(requireContext())) {
            SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
            SensorManager.getOrientation(rotationMatrix, orientationValues)
            val azimuth = Math.toDegrees(orientationValues[0].toDouble()).toFloat()
            trackerBinding()?.trackerImageView?.setDirection(azimuth + rotation.toFloat() + magneticDeclination.toFloat())
        }
    }

    override fun setLocationPoint(point: Point) {
        if (isSafe) {
            trackerBinding()?.trackerImageView?.setCenter(point)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {

    }

    private fun displayRotation(activity: Activity): Int {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            activity.display?.rotation ?: Surface.ROTATION_0
        } else {
            @Suppress("DEPRECATION")
            activity.windowManager.defaultDisplay.rotation
        }
    }

    @Synchronized
    private fun startImageUpdate(timeOnly: Boolean) {
        val dateCalendar = clone(getDateCalendar())
        val timeCalendar = clone(getTimeCalendar())
        val body = Prefs.sunTrackerBody(requireContext())
        val location = getLocation().location
        val showText = Prefs.sunTrackerText(requireContext())
        val image = trackerImage

        image?.apply {
            if (timeOnly) {
                setTime(timeCalendar)
            } else {
                setDate(dateCalendar, timeCalendar)
            }
        }

        imageJob?.cancel()
        imageJob = viewLifecycleOwner.lifecycleScope.launch {
            val update = withContext(Dispatchers.Default) {
                var eventsSet: MutableSet<Event>? = null
                val position = if (body != null && showText) BodyPositionCalculator.calcPosition(body, location, timeCalendar) else null

                // Get the first two rise/set events that happen on this calendar day,
                // midnight to midnight.

                if (!timeOnly && body != null && showText) {
                    eventsSet = TreeSet()
                    val loopCalendar = clone(dateCalendar)
                    loopCalendar.add(Calendar.DAY_OF_MONTH, -1)
                    for (i in 0..2) {
                        val bodyDay = BodyPositionCalculator.calcDay(body, location, loopCalendar, false)
                        for (event in bodyDay.events.filter { it.event == RISESET && isSameDay(it.time, dateCalendar) }) {
                            if (eventsSet.size >= 2) {
                                break
                            }
                            val name = when (event.direction) {
                                RISING -> "RISE"
                                DESCENDING -> "SET"
                                else -> null
                            }
                            name?.let { eventsSet.add(Event(it, event.time, event.azimuth)) }
                        }
                        loopCalendar.add(Calendar.DAY_OF_MONTH, 1)
                    }
                }

                image?.generate()
                TrackerUpdate(position, eventsSet)
            }

            if (isSafe) {
                val b = trackerBinding() ?: return@launch
                val position = update.position
                val eventsSet = update.eventsSet
                if (position != null && showText) {

                    if (eventsSet != null) {
                        if (eventsSet.size > 0) {
                            val event1 = eventsSet.toTypedArray()[0]
                            val time = formatTimeStr(requireContext(), event1.time, allowSeconds = false, html = true)
                            modify(b.trackerEvt1Name, text = event1.name)
                            modify(b.trackerEvt1Time, html = time)
                        } else {
                            modify(b.trackerEvt1Name, text = "")
                            modify(b.trackerEvt1Time, text = "")
                        }

                        if (eventsSet.size > 1) {
                            val event2 = eventsSet.toTypedArray()[1]
                            val time = formatTimeStr(requireContext(), event2.time, allowSeconds = false, html = true)
                            modify(b.trackerEvt2Name, text = event2.name)
                            modify(b.trackerEvt2Time, html = time)
                        } else {
                            modify(b.trackerEvt2Name, text = "")
                            modify(b.trackerEvt2Time, text = "")
                        }
                    }

                    var elBd = BigDecimal(position.appElevation)
                    elBd = elBd.setScale(1, RoundingMode.HALF_DOWN)
                    val el = elBd.toString() + "\u00b0"
                    val az = formatBearing(requireContext(), position.azimuth, location, timeCalendar)

                    modify(b.trackerAz, text = az)
                    modify(b.trackerEl, text = el)
                    modify(b.trackerBody, text = body!!.name)
                    modify(b.trackerLight, text = getLight(body, position.appElevation).uppercase(Locale.getDefault()))
                }
                b.trackerImageView.invalidate()
            }
        }
    }

    private class TrackerUpdate(val position: Position?, val eventsSet: MutableSet<Event>?)

    class Event(val name: String, val time: Calendar, val azimuth: Double?) : Comparable<Event> {
        override fun compareTo(other: Event): Int {
            val result = time.compareTo(other.time)
            return if (result == 0) {
                1
            } else result
        }
    }

    private fun getLight(body: Body?, elevation: Double): String {
        return if (body === Body.SUN) {
            when {
                elevation >= 6 -> "Day"
                elevation >= -0.833 -> "Golden hour"
                elevation >= -6 -> "Civil twilight"
                elevation >= -12 -> "Nautical twilight"
                elevation >= -18 -> "Astronomical twilight"
                else -> "Night"
            }
        } else if (body === Body.MOON) {
            if (elevation >= -0.833) {
                "Risen"
            } else {
                "Set"
            }
        } else {
            if (elevation >= 0.0) {
                "Risen"
            } else {
                "Set"
            }
        }
    }

    private fun registerCompass() {
        if (Prefs.sunTrackerMode(requireContext()) == "radar" && Prefs.sunTrackerCompass(requireContext())) {
            val sensorManager = requireContext().getSystemService(Activity.SENSOR_SERVICE) as SensorManager
            val sensor = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
                    ?: sensorManager.getDefaultSensor(Sensor.TYPE_GEOMAGNETIC_ROTATION_VECTOR)
            sensor?.let {
                sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
            }
        }
    }

    private fun unregisterCompass() {
        val sensorManager = requireContext().getSystemService(Activity.SENSOR_SERVICE) as SensorManager
        sensorManager.unregisterListener(this)
    }

    companion object {
        private const val MAP_TAG = "map"
    }

}
