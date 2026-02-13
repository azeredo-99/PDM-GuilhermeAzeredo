package com.example.taskmanager.ui.tasks

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.taskmanager.ui.theme.TaskManagerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksView(
    navController: NavController,
    modifier: Modifier = Modifier,
    taskListId: String
) {
    val viewModel: TasksViewModel = hiltViewModel()
    val uiState by viewModel.uiState

    LaunchedEffect(Unit) {
        viewModel.fetchTasks(taskListId)
    }

    Column(modifier = modifier.fillMaxSize()) {

        TopAppBar(
            title = { Text("Tasks") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        )

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomEnd
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator()
                }

                uiState.error != null -> {
                    Text(
                        uiState.error!!,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        textAlign = TextAlign.Center
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        itemsIndexed(uiState.tasks) { _, item ->
                            TaskViewCell(
                                task = item,
                                onClick = {
                                    navController.navigate("task_detail/$taskListId/${item.docId}")
                                },
                                onCheck = { checked ->
                                    viewModel.checkTask(item, checked)
                                }
                            )
                        }
                    }
                }
            }

            Button(
                modifier = Modifier.padding(16.dp),
                onClick = {
                    navController.navigate("task_detail/$taskListId")
                }
            ) {
                Text("Add Task")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TasksViewPreview() {
    TaskManagerTheme {
        TasksView(
            navController = rememberNavController(),
            taskListId = "123"
        )
    }
}
