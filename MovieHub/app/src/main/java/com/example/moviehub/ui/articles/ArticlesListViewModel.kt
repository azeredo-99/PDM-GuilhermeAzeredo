package com.example.moviehub.ui.articles

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.moviehub.models.Article
import okhttp3.*
import org.json.JSONObject
import java.io.IOException

data class ArticlesListState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ArticlesListViewModel : ViewModel() {

    var uiState = mutableStateOf(ArticlesListState())
        private set

    fun fetchArticles(query: String) {
        uiState.value = uiState.value.copy(isLoading = true)

        val apiKey = "3b8eed5ddd5b4398a4caefef26e1f947"

        val url =
            "https://newsapi.org/v2/everything?q=$query&language=en&sortBy=publishedAt&apiKey=$apiKey"

        val request = Request.Builder()
            .url(url)
            .build()

        OkHttpClient().newCall(request).enqueue(object : Callback {

            override fun onFailure(call: Call, e: IOException) {
                uiState.value = uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Erro ao aceder à internet."
                )
            }

            override fun onResponse(call: Call, response: Response) {
                response.use {

                    if (!response.isSuccessful) {
                        uiState.value = uiState.value.copy(
                            isLoading = false,
                            error = "Erro ao obter artigos (${response.code})"
                        )
                        return
                    }

                    val bodyStr = response.body?.string()
                    if (bodyStr == null) {
                        uiState.value = uiState.value.copy(
                            isLoading = false,
                            error = "Resposta vazia da API."
                        )
                        return
                    }

                    val json = JSONObject(bodyStr)
                    val list = arrayListOf<Article>()

                    if (json.optString("status") == "ok") {
                        val jsonArticles = json.getJSONArray("articles")

                        for (i in 0 until jsonArticles.length()) {
                            val articleJson = jsonArticles.getJSONObject(i)
                            list.add(Article.fromJson(articleJson))
                        }

                        uiState.value = uiState.value.copy(
                            isLoading = false,
                            articles = list
                        )

                    } else {
                        uiState.value = uiState.value.copy(
                            isLoading = false,
                            error = "API retornou erro."
                        )
                    }
                }
            }
        })
    }
}

