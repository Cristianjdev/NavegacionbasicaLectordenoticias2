package com.example.navegacionbasicalectordenoticias

import retrofit2.http.GET

interface NewsApi {
    @GET("v2/top-headlines?country=us&apiKey=TU_API_KEY")
    suspend fun getNews(): NewsResponse
}