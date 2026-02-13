package com.example.moviehub.ui.favorites

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.moviehub.models.Article
import com.example.moviehub.models.encodeUrl
import com.example.moviehub.ui.articles.ArticleViewCell
import com.example.moviehub.ui.theme.MovieHubTheme

@Composable
fun FavoritesListView(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: FavoritesListViewModel = viewModel()
) {
    val favoriteArticles by viewModel.favorites

    FavoritesListViewContent(
        modifier = modifier,
        favorites = favoriteArticles,
        navController = navController
    )
}

@Composable
fun FavoritesListViewContent(
    modifier: Modifier = Modifier,
    favorites: List<Article>,
    navController: NavController
) {

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        if (favorites.isEmpty()) {
            Text(
                text = "Ainda não adicionaste nenhum artigo aos favoritos.",
                modifier = Modifier.padding(16.dp),
                textAlign = TextAlign.Center
            )
        } else {
            LazyColumn(
                modifier = modifier.fillMaxSize()
            ) {
                itemsIndexed(favorites) { _, article ->
                    ArticleViewCell(article) {
                        val encodedUrl = article.url?.encodeUrl() ?: ""
                        navController.navigate("article/$encodedUrl")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavoritesListPreview() {
    MovieHubTheme {
        FavoritesListViewContent(
            favorites = listOf(
                Article(
                    title = "Trailer novo de Dune 3 impressiona fãs",
                    description = "O novo trailer apresenta cenas inéditas e visual épico."
                ),
                Article(
                    title = "Marvel anuncia filme surpresa para 2026",
                    description = "Detalhes ainda não foram revelados."
                )
            ),
            navController = rememberNavController()
        )
    }
}
