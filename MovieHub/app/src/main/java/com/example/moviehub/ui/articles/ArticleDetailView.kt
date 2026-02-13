package com.example.moviehub.ui.articles

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.viewinterop.AndroidView
import com.example.moviehub.models.Article
import com.example.moviehub.ui.theme.MovieHubTheme

@Composable
fun ArticleDetailView(
    modifier: Modifier = Modifier,
    url: String,
    navController: NavController,
    viewModel: ArticleDetailViewModel = viewModel()
) {

    val decodedUrl = url


    val isFavorite by viewModel.isFavorite(decodedUrl).collectAsState(initial = false)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {


        Button(
            onClick = {
                if (isFavorite) {
                    viewModel.removeFavorite(decodedUrl)
                } else {
                    viewModel.addFavorite(decodedUrl)
                }
            },
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            Text(if (isFavorite) "Remover dos Favoritos" else "Adicionar aos Favoritos")
        }


        AndroidView(
            modifier = Modifier.weight(1f),
            factory = { context ->
                WebView(context).apply {
                    webViewClient = WebViewClient()
                    settings.javaScriptEnabled = true
                }
            },
            update = {
                it.loadUrl(decodedUrl)
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ArticleDetailViewPreview() {
    MovieHubTheme {
        ArticleDetailView(
            url = "https://www.imdb.com",
            navController = rememberNavController()
        )
    }
}
