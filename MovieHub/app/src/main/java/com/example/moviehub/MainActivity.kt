package com.example.moviehub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.moviehub.ui.articles.ArticleDetailView
import com.example.moviehub.ui.articles.ArticlesListView
import com.example.moviehub.ui.components.MyBottomBar
import com.example.moviehub.ui.favorites.FavoritesListView
import com.example.moviehub.ui.theme.MovieHubTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            val navController = rememberNavController()

            var navTitle by remember { mutableStateOf("Hollywood") }
            var isHomeScreen by remember { mutableStateOf(true) }

            MovieHubTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize(),

                    topBar = {
                        TopAppBar(
                            title = { Text(text = navTitle) },
                            navigationIcon = {
                                if (!isHomeScreen)
                                    IconButton(onClick = { navController.popBackStack() }) {
                                        Icon(
                                            Icons.AutoMirrored.Filled.ArrowBack,
                                            contentDescription = "Back"
                                        )
                                    }
                            }
                        )
                    },

                    bottomBar = {
                        MyBottomBar(navController = navController)
                    }
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "hollywood",
                        modifier = Modifier.padding(innerPadding)
                    ) {

                        // --- HOLLYWOOD ---
                        composable("hollywood") {
                            navTitle = "Hollywood"
                            isHomeScreen = true
                            ArticlesListView(
                                navController = navController,
                                source = "hollywood"
                            )
                        }

                        // --- IGN ---
                        composable("ign") {
                            navTitle = "IGN"
                            isHomeScreen = true
                            ArticlesListView(
                                navController = navController,
                                source = "ign"
                            )
                        }

                        // --- CELEBRITY ---
                        composable("celebrity") {
                            navTitle = "Celebrity"
                            isHomeScreen = true
                            ArticlesListView(
                                navController = navController,
                                source = "celebrity"
                            )
                        }

                        // --- FAVORITOS ---
                        composable("favorites") {
                            navTitle = "Favoritos"
                            isHomeScreen = true
                            FavoritesListView(
                                navController = navController
                            )
                        }

                        // --- DETALHE DO ARTIGO ---
                        composable("article/{url}") {
                            val url = it.arguments?.getString("url") ?: ""
                            navTitle = "Detalhe"
                            isHomeScreen = false
                            ArticleDetailView(
                                url = url,
                                navController = navController
                            )
                        }
                    }
                }
            }
        }
    }
}
