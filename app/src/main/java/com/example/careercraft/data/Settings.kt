package com.example.careercraft.data

data class Settings(
    val homeLabel: String = "",
    val workLabel: String = "",
    val modes: Set<TransportMode> = setOf(TransportMode.Car)
) {
    val isConfigured: Boolean get() = homeLabel.isNotBlank() && workLabel.isNotBlank()
}

enum class TransportMode { Car, Bike, Metro, Bus }
