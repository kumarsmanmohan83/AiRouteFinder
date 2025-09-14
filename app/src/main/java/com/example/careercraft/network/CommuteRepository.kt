package com.example.careercraft.network

import com.example.careercraft.data.LatLng
import com.example.careercraft.data.Location
import com.example.careercraft.data.RouteRequest
import com.example.careercraft.data.RouteResponse
import com.example.careercraft.data.Waypoint
import javax.inject.Inject

class CommuteRepository (
    private val api: GoogleRoutesApi,
    private val apiKey: String
) {
    suspend fun fetchRoute(
        origin: LatLng,
        destination: LatLng
    ): RouteResponse {
        val request = RouteRequest(
            origin = Waypoint(Location(origin)),
            destination = Waypoint(Location(destination)),
            travelMode = "DRIVE"
        )
        return api.getRoute(apiKey, request)
    }
}
