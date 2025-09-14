package com.example.careercraft.data

data class CommuteOption(
    val mode: String,        // "Car", "Metro", "Bus", "Walking", etc.
    val durationMinutes: Int,
    val distanceKm: Float,
    val estimatedCost: Float?, // Optional
    val recommended: Boolean = false // AI recommendation
)

