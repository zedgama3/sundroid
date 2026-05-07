package uk.co.sundroid.util.permission

import android.Manifest.permission.ACCESS_COARSE_LOCATION
import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.content.Context
import android.content.pm.PackageManager.PERMISSION_GRANTED
import androidx.core.content.ContextCompat

fun foregroundLocationPermissions(): Array<String> {
    return arrayOf(ACCESS_FINE_LOCATION, ACCESS_COARSE_LOCATION)
}

fun foregroundLocationGranted(context: Context): Boolean {
    return ContextCompat.checkSelfPermission(context, ACCESS_FINE_LOCATION) == PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(context, ACCESS_COARSE_LOCATION) == PERMISSION_GRANTED
}

fun fineLocationGranted(context: Context): Boolean {
    return ContextCompat.checkSelfPermission(context, ACCESS_FINE_LOCATION) == PERMISSION_GRANTED
}

fun permissionDeniedMessage(): String {
    return "Sundroid cannot get your location. You can still search for a place, use the map, or choose a saved location."
}
