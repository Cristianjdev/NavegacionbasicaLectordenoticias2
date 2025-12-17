package com.example.navegacionbasicalectordenoticias

import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.example.navegacionbasicalectordenoticias.NewsRepository

class NewsViewModel(private val repo: NewsRepository) : ViewModel() {
    val news = liveData {
        emit(repo.fetchNews())
    }
}