package uk.co.sundroid.util.location

import android.os.Build
import java.io.IOException
import java.util.ArrayList
import java.util.Locale
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

import uk.co.sundroid.domain.LocationDetails
import uk.co.sundroid.util.prefs.Prefs
import uk.co.sundroid.util.log.*
import uk.co.sundroid.util.*
import uk.co.sundroid.util.time.TimeZoneResolver

import android.content.Context
import android.location.Address
import androidx.annotation.RequiresApi


object Geocoder {

    private val TAG = Geocoder::class.java.name

    fun search(search: String, context: Context): List<LocationDetails> {

        val results = ArrayList<LocationDetails>()
        try {
            val myLocation = android.location.Geocoder(context, Locale.getDefault())
            val myList = myLocation.getFromLocationNameCompat(search, 10)
            for (address in myList) {
                if (((address.locality != null && address.locality.isNotEmpty()) || (address.featureName != null && address.featureName.isNotEmpty())) && address.countryName.isNotEmpty() && address.hasLatitude() && address.hasLongitude()) {
                    val locationDetails = LocationDetails(LatitudeLongitude(address.latitude, address.longitude))
                    var name = if (address.locality != null) address.locality else address.featureName
                    if (isNotEmpty(address.featureName) && address.featureName != name) {
                        name = address.featureName + ", " + name
                    }
                    locationDetails.country = address.countryCode
                    locationDetails.countryName = address.countryName
                    locationDetails.state = address.adminArea
                    locationDetails.name = name

                    setTimeZone(locationDetails, context)

                    results.add(locationDetails)
                }

            }
        } catch (e: Exception) {
            e(TAG, "Search failed: $e", e)
            throw RuntimeException("Search failed")
        }

        return results
    }

    fun getLocationDetails(location: LatitudeLongitude, context: Context): LocationDetails {

        val locationDetails = LocationDetails(location)

        if (Prefs.reverseGeocode(context)) {
            try {
                val myLocation = android.location.Geocoder(context, Locale.getDefault())
                val myList = myLocation.getFromLocationCompat(location.latitude.doubleValue, location.longitude.doubleValue, 1)
                for (address in myList) {
                    if (isNotEmpty(address.countryCode)) {
                        locationDetails.country = address.countryCode
                        locationDetails.name = address.locality
                        locationDetails.state = address.adminArea
                        if (isEmpty(address.locality)) {
                            if (isNotEmpty(address.subAdminArea)) {
                                locationDetails.name = address.subAdminArea
                            }
                        }
                        break
                    }
                }
            } catch (e: Exception) {
                e(TAG, "Geocode failed: $e", e)
            }

        }

        setTimeZone(locationDetails, context)

        return locationDetails

    }

    private fun android.location.Geocoder.getFromLocationNameCompat(search: String, maxResults: Int): List<Address> {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return getFromLocationNameAsync(search, maxResults)
        }
        @Suppress("DEPRECATION")
        return getFromLocationName(search, maxResults) ?: emptyList()
    }

    private fun android.location.Geocoder.getFromLocationCompat(latitude: Double, longitude: Double, maxResults: Int): List<Address> {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return getFromLocationAsync(latitude, longitude, maxResults)
        }
        @Suppress("DEPRECATION")
        return getFromLocation(latitude, longitude, maxResults) ?: emptyList()
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun android.location.Geocoder.getFromLocationNameAsync(search: String, maxResults: Int): List<Address> {
        return awaitGeocoder { listener -> getFromLocationName(search, maxResults, listener) }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun android.location.Geocoder.getFromLocationAsync(latitude: Double, longitude: Double, maxResults: Int): List<Address> {
        return awaitGeocoder { listener -> getFromLocation(latitude, longitude, maxResults, listener) }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun awaitGeocoder(call: (android.location.Geocoder.GeocodeListener) -> Unit): List<Address> {
        val latch = CountDownLatch(1)
        var results: List<Address> = emptyList()
        var failure: IOException? = null
        call(object : android.location.Geocoder.GeocodeListener {
            override fun onGeocode(addresses: MutableList<Address>) {
                results = addresses
                latch.countDown()
            }

            override fun onError(errorMessage: String?) {
                failure = IOException(errorMessage ?: "Geocoder failed")
                latch.countDown()
            }
        })
        latch.await(15, TimeUnit.SECONDS)
        failure?.let { throw it }
        return results
    }

    private fun setTimeZone(locationDetails: LocationDetails, context: Context) {

        val possibleTimeZones = TimeZoneResolver.getPossibleTimeZones(locationDetails.location, locationDetails.country, locationDetails.state)
        locationDetails.possibleTimeZones = possibleTimeZones
        if (possibleTimeZones.size == 1) {
            locationDetails.timeZone = possibleTimeZones[0]
        }

        val defaultZone = Prefs.defaultZone(context)
        val defaultZoneOverride = Prefs.defaultZoneOverride(context)

        if (locationDetails.timeZone == null || defaultZone != null && defaultZoneOverride) {
            locationDetails.timeZone = defaultZone
        }

    }

}
