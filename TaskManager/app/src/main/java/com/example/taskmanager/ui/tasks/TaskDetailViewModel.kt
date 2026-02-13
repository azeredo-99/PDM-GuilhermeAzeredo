package com.example.taskmanager.ui.tasks

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.taskmanager.models.Task
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

data class TaskDetailViewState(
    var name: String = "",
    var qtd: Double? = null,
    var error: String? = null,
    var isLoading: Boolean = false,
    var checked: Boolean = false
)

@HiltViewModel
class TaskDetailViewModel @Inject constructor() : ViewModel() {

    var uiState = mutableStateOf(TaskDetailViewState())
        private set

    private var currentTaskId: String? = null
    private val db: FirebaseFirestore = Firebase.firestore

    fun updateName(name: String) {
        uiState.value = uiState.value.copy(name = name)
    }

    fun updateQtd(qtd: Double?) {
        uiState.value = uiState.value.copy(qtd = qtd)
    }

    fun updateChecked(checked: Boolean) {
        uiState.value = uiState.value.copy(checked = checked)
    }

    fun createOrUpdateTask(taskListId: String, onFinished: () -> Unit) {
        uiState.value = uiState.value.copy(isLoading = true)

        val taskData = mapOf(
            "name" to uiState.value.name,
            "qtd" to uiState.value.qtd,
            "checked" to uiState.value.checked,
            "listId" to taskListId      // <- AQUI metemos o listId no documento
        )

        if (currentTaskId == null) {
            // CREATE
            db.collection("tasklists")
                .document(taskListId)
                .collection("tasks")
                .add(taskData)
                .addOnSuccessListener {
                    uiState.value = uiState.value.copy(isLoading = false)
                    onFinished()
                }
                .addOnFailureListener { e ->
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        error = e.localizedMessage ?: "Error creating task"
                    )
                }
        } else {
            // UPDATE
            db.collection("tasklists")
                .document(taskListId)
                .collection("tasks")
                .document(currentTaskId!!)
                .update(taskData)
                .addOnSuccessListener {
                    uiState.value = uiState.value.copy(isLoading = false)
                    onFinished()
                }
                .addOnFailureListener { e ->
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        error = e.localizedMessage ?: "Error updating task"
                    )
                }
        }
    }

    fun fetchTask(taskListId: String, taskId: String?) {
        currentTaskId = taskId
        if (taskId == null) return

        uiState.value = uiState.value.copy(isLoading = true)

        db.collection("tasklists")
            .document(taskListId)
            .collection("tasks")
            .document(taskId)
            .get()
            .addOnSuccessListener { snap ->
                val task = snap.toObject(Task::class.java)
                if (task != null) {
                    uiState.value = uiState.value.copy(
                        name = task.name ?: "",
                        qtd = task.qtd,
                        checked = task.checked ?: false,
                        isLoading = false,
                        error = null
                    )
                } else {
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        error = "Task not found"
                    )
                }
            }
            .addOnFailureListener { e ->
                uiState.value = uiState.value.copy(
                    isLoading = false,
                    error = e.localizedMessage ?: "Error loading task"
                )
            }
    }
}
