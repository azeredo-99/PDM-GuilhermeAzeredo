package com.example.moviehub.ui.articles

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.moviehub.ui.theme.MovieHubTheme

@Composable
fun ArticlesListView(
    modifier: Modifier = Modifier,
    navController: NavController,
    source: String = ""
) {
    val viewModel: ArticlesListViewModel = viewModel()
    val uiState by viewModel.uiState

    ArticlesListViewContent(
        modifier = modifier,
        uiState = uiState,
        navController = navController
    )

    LaunchedEffect(Unit) {
        viewModel.fetchArticles(source)
    }
}

@Composable
fun ArticlesListViewContent(
    modifier: Modifier = Modifier,
    uiState: ArticlesListState,
    navController: NavController
) {

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }

            uiState.error != null -> {
                Text(
                    uiState.error,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    textAlign = TextAlign.Center
                )
            }

            else -> {
                LazyColumn(
                    modifier = modifier.fillMaxSize()
                ) {
                    itemsIndexed(
                        items = uiState.articles
                    ) { _, article ->
                        ArticleViewCell(article) {
                            val encoded = article.url?.encodeUrl() ?: ""
                            navController.navigate("article/$encoded")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArticlesListViewPreview() {
    MovieHubTheme {
        ArticlesListViewContent(
            modifier = Modifier.padding(10.dp),
            uiState = ArticlesListState(
                articles = listOf(
                    Article(
                        title = "Novo filme da Marvel anunciado!",
                        description = "Detalhes exclusivos sobre o próximo lançamento."
                    ),
                    Article(
                        title = "Trailer oficial de Dune 3",
                        description = "Veja o novo trailer que chegou hoje!"
                    )
                ),
                isLoading = false,
                error = null
            ),
            navController = rememberNavController()
        )
    }
}
