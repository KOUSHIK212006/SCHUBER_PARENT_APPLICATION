package com.schuber.parent.common

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import java.util.Locale

class LocationHelper(private val context: Context) {

    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    fun getCurrentLocation(onSuccess: (Location) -> Unit, onFailure: () -> Unit) {
        if (!hasLocationPermission()) { onFailure(); return }
        try {
            fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                .addOnSuccessListener { location ->
                    if (location != null) onSuccess(location) else onFailure()
                }
                .addOnFailureListener { onFailure() }
        } catch (e: SecurityException) {
            onFailure()
        }
    }

    fun getAddressFromLatLng(lat: Double, lng: Double): String {
        return try {
            val geocoder = Geocoder(context, Locale.getDefault())
            @Suppress("DEPRECATION")
            val addresses = geocoder.getFromLocation(lat, lng, 1)
            if (!addresses.isNullOrEmpty()) {
                val addr = addresses[0]
                buildString {
                    if (!addr.thoroughfare.isNullOrBlank()) append(addr.thoroughfare)
                    if (!addr.subLocality.isNullOrBlank()) append(", ${addr.subLocality}")
                    if (!addr.locality.isNullOrBlank()) append(", ${addr.locality}")
                }
            } else "Location selected"
        } catch (e: Exception) {
            "Location selected"
        }
    }

    companion object {
        fun distanceBetween(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Float {
            val result = FloatArray(1)
            Location.distanceBetween(lat1, lon1, lat2, lon2, result)
            return result[0]
        }
    }
}
