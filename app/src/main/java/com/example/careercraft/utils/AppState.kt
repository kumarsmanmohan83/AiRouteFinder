package com.example.careercraft.utils

import com.example.careercraft.data.DayForecast
import com.example.careercraft.data.RouteOption
import com.example.careercraft.data.Settings
import com.example.careercraft.data.TransportMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlin.math.roundToInt

class AppState {
    private val _settings = MutableStateFlow(Settings())
    val settingsFlow: StateFlow<Settings> = _settings


    // In real app, gather from Directions API + historical trips stored in Room
    private val _todayEta = MutableStateFlow(35)
    val todayEta: StateFlow<Int> = _todayEta


    private val _bestLeaveTime = MutableStateFlow("08:15")
    val bestLeaveTime: StateFlow<String> = _bestLeaveTime


    private val _stressScore = MutableStateFlow("Medium")
    val stressScore: StateFlow<String> = _stressScore


    private val _routes = MutableStateFlow(
        listOf(
            RouteOption("Fastest", 32, 12.4, TransportMode.Car),
            RouteOption("Fewer Signals", 34, 13.1, TransportMode.Car),
            RouteOption("Scenic", 38, 15.0, TransportMode.Car)
        )
    )
    val routes: StateFlow<List<RouteOption>> = _routes


    private val _weekly = MutableStateFlow(
        listOf(
            DayForecast("Mon", 36), DayForecast("Tue", 34), DayForecast("Wed", 42),
            DayForecast("Thu", 37), DayForecast("Fri", 48), DayForecast("Sat", 28), DayForecast("Sun", 26)
        )
    )
    val weekly: StateFlow<List<DayForecast>> = _weekly


    fun updateSettings(new: Settings) { _settings.value = new }
    fun markConfigured() { _settings.value = _settings.value.copy() }


    // Simulate ML update hooks (replace with real inference)
    fun recalcPredictions() {
        val base = (30..50).random()
        _todayEta.value = base
        _bestLeaveTime.value = listOf("07:55","08:05","08:15","08:25").random()
        _stressScore.value = when {
            base < 32 -> "Low"
            base < 40 -> "Medium"
            else -> "High"
        }
        _routes.value = listOf(
            RouteOption("Fastest", base - 3, 12.0, TransportMode.Car),
            RouteOption("Toll-Free", base + 2, 12.8, TransportMode.Car),
            RouteOption("Metro", (base * 0.8).roundToInt(), 0.0, TransportMode.Metro),
        )
        _weekly.value = listOf("Mon","Tue","Wed","Thu","Fri","Sat","Sun").mapIndexed { idx, d ->
            DayForecast(d, base + (idx - 2) * 3)
        }
    }
}