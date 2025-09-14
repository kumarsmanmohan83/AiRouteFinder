package com.example.careercraft.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// Request
data class RouteRequest(
    val origin: Waypoint,
    val destination: Waypoint,
    val travelMode: String = "DRIVE"
)

data class Waypoint(
    val location: Location
)

data class Location(
    val latLng: LatLng
)

@Parcelize
data class LatLng(
    val latitude: Double,
    val longitude: Double
): Parcelable
