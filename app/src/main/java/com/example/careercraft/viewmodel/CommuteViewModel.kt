package com.example.careercraft.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.careercraft.data.CommuteOption
import com.example.careercraft.data.LatLng
import com.example.careercraft.data.Location
import com.example.careercraft.data.RouteRequest
import com.example.careercraft.data.RouteResponse
import com.example.careercraft.data.Waypoint
import com.example.careercraft.network.CommuteRepository
import com.example.careercraft.network.GoogleRoutesApi
import com.example.careercraft.network.RetrofitClient
import com.example.careercraft.utils.Constant
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

class CommuteViewModel: ViewModel() {

    private val _routeState = MutableLiveData<RouteResponse?>()
    val routeState: LiveData<RouteResponse?> = _routeState

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    fun getRoute(origin: LatLng, destination: LatLng,mode: String = "DRIVE") {
        viewModelScope.launch {
            _loading.value = true
            try {
                val request = RouteRequest(
                    origin = Waypoint(Location(origin)),
                    destination = Waypoint(Location(destination)),
                    travelMode = mode
                )
                val response = RetrofitClient.routeApi.getRoute(Constant.GOOGLE_PLACES_API_KEY, request)
                _routeState.value = response
            } catch (e: Exception) {
                _error.value = e.localizedMessage
            } finally {
                _loading.value = false
            }
        }
    }
}

