package uk.co.sundroid.activity.data.fragments

import android.content.Context
import android.graphics.Point
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.BundleCompat
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import uk.co.sundroid.domain.LocationDetails
import uk.co.sundroid.util.prefs.Prefs

class TrackerMapFragment : SupportMapFragment() {

    private var location: LocationDetails? = null
    private var mapCenterListener: MapCenterListener? = null

    @FunctionalInterface
    interface MapCenterListener {
        fun setLocationPoint(point: Point)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        mapCenterListener = parentFragment as? MapCenterListener
    }

    override fun onCreate(bundle: Bundle?) {
        super.onCreate(bundle)
        location = arguments?.let { BundleCompat.getSerializable(it, ARG_LOCATION, LocationDetails::class.java) }
    }

    override fun onDetach() {
        mapCenterListener = null
        super.onDetach()
    }

    override fun onCreateView(layoutInflater: LayoutInflater, viewGroup: ViewGroup?, bundle: Bundle?): View {
        val view = super.onCreateView(layoutInflater, viewGroup, bundle)!!

        getMapAsync { map ->
            map.setOnCameraMoveListener {
                location?.let { location ->
                    val point = map.projection.toScreenLocation(convertToGoogle(location))
                    mapCenterListener?.setLocationPoint(point)
                }
            }
            val uiSettings = map.uiSettings
            uiSettings.isZoomControlsEnabled = true
            uiSettings.isCompassEnabled = false
            uiSettings.isMyLocationButtonEnabled = false
            uiSettings.isRotateGesturesEnabled = false
            uiSettings.isTiltGesturesEnabled = false

            val mapType = Prefs.sunTrackerMapType(requireContext())
            map.mapType = mapType.googleId

            location?.let {
                val cameraUpdate = CameraUpdateFactory.newLatLngZoom(convertToGoogle(it), 6f)
                map.moveCamera(cameraUpdate)
            }
        }

        return view
    }

    private fun convertToGoogle(locationDetails: LocationDetails): LatLng {
        return LatLng(locationDetails.location.latitude.doubleValue, locationDetails.location.longitude.doubleValue)
    }

    companion object {
        private const val ARG_LOCATION = "location"

        fun newInstance(location: LocationDetails): TrackerMapFragment {
            return TrackerMapFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(ARG_LOCATION, location)
                }
            }
        }
    }
}
