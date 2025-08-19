package com.ayman.issa.thmanyah.data.remote

import com.ayman.issa.thmanyah.data.model.ApiResponse
import retrofit2.http.GET

interface HomeApiService {
    @GET("home_sections")
    suspend fun getHomeSections(): ApiResponse
}

