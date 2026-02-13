package com.example.moviehub.ui.articles

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviehub.data.ArticleDatabase
import com.example.moviehub.models.Article
import com.example.moviehub.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class ArticleDetailViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = ArticleDatabase.getDatabase(application).articleDao()
    private val repository = FavoritesRepository(dao)

    fun isFavorite(url: String): Flow<Boolean> {
        if (url.isBlank()) return flow { emit(false) }

        return flow {
            emit(repository.isFavorite(url))
        }
    }

    fun addFavorite(url: String) {
        viewModelScope.launch {
            val article = Article(url = url)
            repository.addFavorite(article)
        }
    }

    fun removeFavorite(url: String) {
        viewModelScope.launch {
            val article = Article(url = url)
            repository.removeFavorite(article)
        }
    }
}
