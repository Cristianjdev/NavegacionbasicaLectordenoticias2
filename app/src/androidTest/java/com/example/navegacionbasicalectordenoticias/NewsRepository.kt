package com.example.navegacionbasicalectordenoticias

import com.example.navegacionbasicalectordenoticias.NewsApi

class NewsRepository(private val api: NewsApi) {
    suspend fun fetchNews() = api.getNews()
}