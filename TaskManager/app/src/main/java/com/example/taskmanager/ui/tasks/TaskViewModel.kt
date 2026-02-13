package com.example.taskmanager.ui.tasks

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanager.models.Task
import com.example.taskmanager.repository.snapshotFlow
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

data class TasksViewState(
    val tasks: List<Task> = emptyList(),
    val error: String? = null,
    val isLoading: Boolean = false
)

@HiltViewModel
class TasksViewModel @Inject constructor(
    private val db: FirebaseFirestore
) : ViewModel() {

    var uiState = mutableStateOf(TasksViewState())
        private set

    private var currentListId: String? = null

    fun fetchTasks(taskListId: String) {
        currentListId = taskListId
        uiState.value = uiState.value.copy(isLoading = true)

        db.collection("tasklists")
            .document(taskListId)
            .collection("tasks")
            .snapshotFlow()
            .onEach { snapshot ->
                val list = snapshot.documents.mapNotNull { doc ->
                    doc.toObject(Task::class.java)?.apply {
                        docId = doc.id
                    }
                }

                uiState.value = uiState.value.copy(
                    tasks = list,
                    isLoading = false,
                    error = null
                )
            }
            .launchIn(viewModelScope)
    }

    fun checkTask(task: Task, checked: Boolean) {
        val listId = currentListId ?: return
        val taskId = task.docId ?: return

        db.collection("tasklists")
            .document(listId)
            .collection("tasks")
            .document(taskId)
            .update("checked", checked)
            .addOnFailureListener { e ->
                uiState.value = uiState.value.copy(error = e.localizedMessage)
            }
    }
}
