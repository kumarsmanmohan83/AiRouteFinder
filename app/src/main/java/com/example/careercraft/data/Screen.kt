package com.example.careercraft.data

sealed class Screen(val route: String, val title: String) {
    data object Onboarding : Screen("onboarding", "Set Up")
    data object Dashboard : Screen("dashboard", "CommuteSense")
    data object Map : Screen("map", "Routes")
    data object Forecast : Screen("forecast", "Forecast")
}
