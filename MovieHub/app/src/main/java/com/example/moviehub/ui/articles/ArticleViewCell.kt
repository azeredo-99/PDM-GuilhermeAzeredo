package com.example.moviehub.ui.articles

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.moviehub.models.Article
import com.example.moviehub.ui.theme.MovieHubTheme

@Composable
fun ArticleViewCell(
    article: Article,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .padding(10.dp)
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = article.title ?: "",
                modifier = Modifier.padding(bottom = 8.dp),
                fontSize = 20.sp
            )

            AsyncImage(
                model = article.urlToImage,
                contentDescription = article.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )

            Text(
                text = article.description ?: "",
                modifier = Modifier.padding(bottom = 8.dp),
                fontSize = 14.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArticleViewCellPreview() {
    MovieHubTheme {
        ArticleViewCell(
            article = Article(
                title = "Novo filme anunciado!",
                description = "Um grande lançamento chega às salas em breve.",
                urlToImage = ""
            )
        )
    }
}
