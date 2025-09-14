package com.example.careercraft.data

data class Route(
    val legs: List<Leg>?,
    val distanceMeters: Int?,
    val duration: String?,
    val polyline: Polyline?
)
