package com.example.careercraft.network

import com.example.careercraft.data.DirectionsResponse
import com.example.careercraft.data.RouteRequest
import com.example.careercraft.data.RouteResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface DirectionsApiService {
    @GET("directions/json")
    suspend fun getDirections(
        @Query("origin") origin: String,
        @Query("destination") destination: String,
        @Query("mode") mode: String,
        @Query("key") apiKey: String
    ): DirectionsResponse

    @POST("directions/v2:computeRoutes")
    suspend fun getRoute(
        @Query("key") apiKey: String,
        @Body request: RouteRequest,
        @Header("X-Goog-FieldMask") fieldMask: String =
            "routes.distanceMeters,routes.duration,routes.polyline.encodedPolyline"
    ): RouteResponse

}
