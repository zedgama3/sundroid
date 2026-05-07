package uk.co.sundroid.activity

import android.annotation.SuppressLint
import android.content.Context
import android.content.Context.LOCATION_SERVICE
import android.location.Location
import android.location.LocationManager
import android.os.Handler
import android.os.Looper
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import uk.co.sundroid.activity.LocaterStatus.DENIED
import uk.co.sundroid.activity.LocaterStatus.DISABLED
import uk.co.sundroid.activity.LocaterStatus.STARTED
import uk.co.sundroid.activity.LocaterStatus.TIMEOUT
import uk.co.sundroid.activity.LocaterStatus.UNAVAILABLE
import uk.co.sundroid.util.location.Geocoder
import uk.co.sundroid.util.location.LatitudeLongitude
import uk.co.sundroid.util.log.d
import uk.co.sundroid.util.permission.foregroundLocationGranted
import uk.co.sundroid.util.prefs.Prefs

class Locater(private val listener: LocaterListener, private val context: Context) {

    private val handler = Handler(listener.getMainLooper() ?: Looper.getMainLooper())
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private var finished = false
    private var cancellationTokenSource: CancellationTokenSource? = null
    private var timeoutRunnable: Runnable? = null

    fun start(accuracy: LocationAccuracy = LocationAccuracy.FINE): LocaterStatus {
        if (!foregroundLocationGranted(context)) {
            return DENIED
        }
        if (!locationEnabled()) {
            return DISABLED
        }

        finished = false
        val priority = if (accuracy == LocationAccuracy.FINE) {
            Priority.PRIORITY_HIGH_ACCURACY
        } else {
            Priority.PRIORITY_BALANCED_POWER_ACCURACY
        }

        val timeoutMs = 1000L * Prefs.locationTimeout(context)
        val tokenSource = CancellationTokenSource()
        cancellationTokenSource = tokenSource
        timeoutRunnable = Runnable {
            tokenSource.cancel()
            completeWithError(TIMEOUT)
        }.also { handler.postDelayed(it, timeoutMs) }

        return try {
            val client = LocationServices.getFusedLocationProviderClient(context)
            @SuppressLint("MissingPermission")
            client.getCurrentLocation(priority, tokenSource.token)
                    .addOnSuccessListener { location ->
                        if (location != null) {
                            completeWithLocation(location)
                        } else {
                            startLastKnown()
                        }
                    }
                    .addOnFailureListener {
                        d(TAG, "Current location failed: $it")
                        startLastKnown()
                    }
            STARTED
        } catch (e: SecurityException) {
            DENIED
        } catch (e: Exception) {
            UNAVAILABLE
        }
    }

    fun startLastKnown(): LocaterStatus {
        if (!foregroundLocationGranted(context)) {
            return DENIED
        }

        return try {
            val client = LocationServices.getFusedLocationProviderClient(context)
            @SuppressLint("MissingPermission")
            client.lastLocation
                    .addOnSuccessListener { location ->
                        if (location != null) {
                            completeWithLocation(location)
                        } else {
                            completeWithError(UNAVAILABLE)
                        }
                    }
                    .addOnFailureListener {
                        d(TAG, "Last known location failed: $it")
                        completeWithError(UNAVAILABLE)
                    }
            STARTED
        } catch (e: SecurityException) {
            DENIED
        } catch (e: Exception) {
            UNAVAILABLE
        }
    }

    fun cancel() {
        if (!finished) {
            finished = true
            cleanup()
            scope.cancel()
            d(TAG, "Cancelled")
        }
    }

    private fun completeWithLocation(coords: Location) {
        if (finished) {
            return
        }
        finished = true
        cleanup()
        d(TAG, "Location received: ${coords.provider}, ${coords.latitude} ${coords.longitude}")
        scope.launch {
            val location = LatitudeLongitude(coords.latitude, coords.longitude)
            val locationDetails = withContext(Dispatchers.IO) {
                Geocoder.getLocationDetails(location, context.applicationContext)
            }
            listener.locationReceived(locationDetails)
        }
    }

    private fun completeWithError(status: LocaterStatus) {
        if (finished) {
            return
        }
        finished = true
        cleanup()
        listener.locationError(status)
    }

    private fun cleanup() {
        timeoutRunnable?.let { handler.removeCallbacks(it) }
        timeoutRunnable = null
        cancellationTokenSource?.cancel()
        cancellationTokenSource = null
    }

    private fun locationEnabled(): Boolean {
        val locationManager = listener.getSystemService(LOCATION_SERVICE) as LocationManager? ?: return false
        return try {
            locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                    locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
        } catch (e: Exception) {
            false
        }
    }

    companion object {
        private val TAG = Locater::class.java.name
    }

    enum class LocationAccuracy {
        FINE,
        BALANCED
    }
}
