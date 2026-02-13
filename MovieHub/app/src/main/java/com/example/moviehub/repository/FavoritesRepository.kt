package com.example.moviehub.repository

import com.example.moviehub.data.ArticleDao
import com.example.moviehub.data.FavoriteArticleEntity
import com.example.moviehub.models.Article
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoritesRepository(
    private val dao: ArticleDao
) {


    private fun Article.toEntity(): FavoriteArticleEntity {
        return FavoriteArticleEntity(
            author = this.author,
            title = this.title,
            description = this.description,
            url = this.url,
            urlToImage = this.urlToImage,
            publishedAt = this.publishedAt
        )
    }


    private fun FavoriteArticleEntity.toArticle(): Article {
        return Article(
            author = this.author,
            title = this.title,
            description = this.description,
            url = this.url,
            urlToImage = this.urlToImage,
            publishedAt = this.publishedAt
        )
    }

    // Guardar favorito
    suspend fun addFavorite(article: Article) {
        dao.insertFavorite(article.toEntity())
    }

    // Remover favorito
    suspend fun removeFavorite(article: Article) {
        val entity = dao.getFavoriteByUrl(article.url ?: return)
        if (entity != null) {
            dao.deleteFavorite(entity)
        }
    }

    // Verificar se artigo já é favorito
    suspend fun isFavorite(url: String): Boolean {
        return dao.getFavoriteByUrl(url) != null
    }


    fun getAllFavorites(): Flow<List<Article>> {
        return dao.getAllFavorites().map { list ->
            list.map { it.toArticle() }
        }
    }
}
