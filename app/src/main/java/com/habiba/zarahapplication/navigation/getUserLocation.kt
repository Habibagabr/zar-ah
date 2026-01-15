package com.habiba.zarahapplication.navigation

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.LocationServices

@SuppressLint("MissingPermission")
fun getUserLocation(
    context: Context,
    onResult: (Double?, Double?) -> Unit
) {
    val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
    fusedLocationClient.lastLocation
        .addOnSuccessListener { location ->
            onResult(location?.latitude, location?.longitude)
        }
        .addOnFailureListener {
            onResult(null, null)
        }
}
