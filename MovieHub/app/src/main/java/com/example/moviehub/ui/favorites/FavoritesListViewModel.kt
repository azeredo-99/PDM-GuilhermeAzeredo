package com.example.moviehub.ui.favorites

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviehub.data.ArticleDatabase
import com.example.moviehub.models.Article
import com.example.moviehub.repository.FavoritesRepository
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class FavoritesListViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = ArticleDatabase.getDatabase(application).articleDao()
    private val repository = FavoritesRepository(dao)

    var favorites = mutableStateOf<List<Article>>(emptyList())
        private set

    init {
        viewModelScope.launch {
            repository.getAllFavorites().collect { list ->
                favorites.value = list
            }
        }
    }
}
