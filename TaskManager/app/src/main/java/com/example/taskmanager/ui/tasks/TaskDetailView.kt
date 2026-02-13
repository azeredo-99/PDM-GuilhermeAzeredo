package com.example.taskmanager.ui.tasks

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.taskmanager.ui.theme.TaskManagerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailView(
    navController: NavController,
    modifier: Modifier = Modifier,
    taskListId: String,
    taskId: String?
) {
    val viewModel: TaskDetailViewModel = hiltViewModel()
    val uiState by viewModel.uiState

    LaunchedEffect(taskId) {
        viewModel.fetchTask(taskListId, taskId)
    }

    Column(modifier = modifier.padding(8.dp)) {

        TopAppBar(
            title = { Text(if (taskId == null) "New Task" else "Edit Task") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        )

        TextField(
            value = uiState.name,
            onValueChange = { viewModel.updateName(it) },
            label = { Text("Task name") },
            modifier = Modifier.padding(8.dp)
        )

        TextField(
            value = uiState.qtd?.toString().takeUnless { it == "null" } ?: "",
            onValueChange = {
                val number = it.toDoubleOrNull()
                viewModel.updateQtd(number)
            },
            label = { Text("Est. hours") },
            modifier = Modifier.padding(8.dp)
        )

        Button(
            modifier = Modifier.padding(8.dp),
            onClick = {
                viewModel.createOrUpdateTask(
                    taskListId = taskListId,
                    onFinished = { navController.popBackStack() }
                )
            }
        ) {
            Text(if (taskId == null) "Create" else "Update")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskDetailViewPreview() {
    TaskManagerTheme {
        TaskDetailView(
            navController = rememberNavController(),
            taskListId = "123",
            taskId = null
        )
    }
}
