package com.example.moviehub.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(article: FavoriteArticleEntity)

    @Delete
    suspend fun deleteFavorite(article: FavoriteArticleEntity)

    @Query("SELECT * FROM favorite_articles ORDER BY id DESC")
    fun getAllFavorites(): Flow<List<FavoriteArticleEntity>>

    @Query("SELECT * FROM favorite_articles WHERE url = :url LIMIT 1")
    suspend fun getFavoriteByUrl(url: String): FavoriteArticleEntity?
}
