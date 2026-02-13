package com.example.moviehub.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.moviehub.ui.theme.MovieHubTheme

@Composable
fun MyBottomBar(
    navController: NavController
) {
    BottomAppBar {

        NavigationBarItem(
            selected = false,
            icon = {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Hollywood Reporter"
                )
            },
            label = { Text("Hollywood") },
            onClick = {
                navController.navigate("hollywood")
            }
        )

        NavigationBarItem(
            selected = false,
            icon = {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "IGN"
                )
            },
            label = { Text("IGN") },
            onClick = {
                navController.navigate("ign")
            }
        )

        NavigationBarItem(
            selected = false,
            icon = {
                Icon(
                    imageVector = Icons.Default.Face,
                    contentDescription = "Celebrity"
                )
            },
            label = { Text("Celebrity") },
            onClick = {
                navController.navigate("Celebrity")
            }
        )

        NavigationBarItem(
            selected = false,
            icon = {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Favoritos"
                )
            },
            label = { Text("Favoritos") },
            onClick = {
                navController.navigate("favorites")
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MyBottomBarPreview() {
    MovieHubTheme {
        MyBottomBar(navController = rememberNavController())
    }
}
