package com.example.taskmanager.ui.home

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanager.models.TaskList
import com.example.taskmanager.repository.ResultWrapper
import com.example.taskmanager.repository.TaskListRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

data class HomeViewState(
    val taskLists: List<TaskList> = emptyList(),
    val error: String? = null,
    val isLoading: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val taskListRepository: TaskListRepository
) : ViewModel() {

    var uiState = mutableStateOf(HomeViewState())
        private set

    fun fetchTaskLists() {
        taskListRepository.fetchTaskLists().onEach { result ->
            when (result) {
                is ResultWrapper.Success -> {
                    uiState.value = uiState.value.copy(
                        taskLists = result.data ?: emptyList(),
                        isLoading = false,
                        error = null
                    )
                }

                is ResultWrapper.Loading -> {

                    if (uiState.value.taskLists.isEmpty()) {
                        uiState.value = uiState.value.copy(isLoading = true)
                    }
                }

                is ResultWrapper.Error -> {
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    fun createTaskList() {
        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (uid == null) {
            uiState.value = uiState.value.copy(error = "User not authenticated")
            return
        }

        val taskList = TaskList(
            name = "New list ${uiState.value.taskLists.size + 1}",
            owners = listOf(uid)
        )

        taskListRepository.createTaskList(taskList).onEach { result ->
            when (result) {
                is ResultWrapper.Success -> {
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        error = null
                    )


                    fetchTaskLists()
                }

                is ResultWrapper.Loading -> {
                    uiState.value = uiState.value.copy(isLoading = true)
                }

                is ResultWrapper.Error -> {
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
            }
        }.launchIn(viewModelScope)
    }
}
