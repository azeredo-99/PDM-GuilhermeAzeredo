package com.example.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import dagger.hilt.android.AndroidEntryPoint
import com.example.taskmanager.ui.home.HomeView
import com.example.taskmanager.ui.login.LoginView
import com.example.taskmanager.ui.tasks.TaskDetailView
import com.example.taskmanager.ui.tasks.TasksView
import com.example.taskmanager.ui.theme.TaskManagerTheme

const val TAG = "TaskManager"

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            val navController = rememberNavController()

            TaskManagerTheme {


                LaunchedEffect(Unit) {
                    val user = Firebase.auth.currentUser
                    if (user != null) {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("login") {
                            LoginView(navController = navController)
                        }
                        composable("home") {
                            HomeView(navController = navController)
                        }
                        composable("tasks/{taskListId}") { backStackEntry ->
                            val taskListId = backStackEntry.arguments?.getString("taskListId")!!
                            TasksView(
                                navController = navController,
                                taskListId = taskListId
                            )
                        }
                        composable("task_detail/{taskListId}/{taskId}") { backStackEntry ->
                            val taskListId = backStackEntry.arguments?.getString("taskListId")!!
                            val taskId = backStackEntry.arguments?.getString("taskId")
                            TaskDetailView(
                                navController = navController,
                                taskListId = taskListId,
                                taskId = taskId
                            )
                        }
                        composable("task_detail/{taskListId}") { backStackEntry ->
                            val taskListId = backStackEntry.arguments?.getString("taskListId")!!
                            TaskDetailView(
                                navController = navController,
                                taskListId = taskListId,
                                taskId = null
                            )
                        }
                    }
                }
            }
        }
    }
}
