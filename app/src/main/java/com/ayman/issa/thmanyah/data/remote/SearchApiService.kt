package com.ayman.issa.thmanyah.data.remote

import com.ayman.issa.thmanyah.data.model.ApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SearchApiService {
    @GET("search")
    suspend fun searchContent(@Query("q") query: String): ApiResponse
}
