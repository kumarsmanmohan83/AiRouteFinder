package com.example.careercraft.network

import com.example.careercraft.data.RouteRequest
import com.example.careercraft.data.RouteResponse
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query

interface GoogleRoutesApi {
    @POST("directions/v2:computeRoutes")
    suspend fun getRoute(
        @Query("key") apiKey: String,
        @Body request: RouteRequest
    ): RouteResponse
}
