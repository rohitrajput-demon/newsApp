package com.phoenix.tech.mydummyapplication.data

import com.phoenix.tech.mydummyapplication.data.models.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query


interface NewsApiService {
    // hits the provided endpoint with apiKey included as query param
    @GET("v2/top-headlines")
    suspend fun topHeadlines(
        @Query("sources") sources: String = "techcrunch",
        @Query("apiKey") apiKey: String = "4d246d73f7c74953bdc6c015fcecad41"
    ): NewsResponse
}