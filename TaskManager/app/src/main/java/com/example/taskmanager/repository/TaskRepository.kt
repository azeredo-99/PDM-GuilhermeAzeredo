package com.example.taskmanager.repository

import android.util.Log
import com.example.taskmanager.models.Task
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class TaskRepository @Inject constructor(
    private val db: FirebaseFirestore
) {

    fun fetchTasks(taskListId: String): Flow<ResultWrapper<List<Task>>> = flow {
        try {
            emit(ResultWrapper.Loading())

            val query = db.collection("tasklists")
                .document(taskListId)
                .collection("tasks")

            query.snapshotFlow().collect { snapshot ->
                val tasks = snapshot.documents.mapNotNull { doc ->
                    doc.toObject<Task>()?.apply { docId = doc.id }
                }

                emit(ResultWrapper.Success(tasks))
            }

        } catch (e: Exception) {
            Log.e("TaskRepository", "Error fetching tasks", e)
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unexpected error"))
        }
    }.flowOn(Dispatchers.IO)


    fun createTask(taskListId: String, task: Task): Flow<ResultWrapper<Unit>> = flow {
        try {
            emit(ResultWrapper.Loading())

            db.collection("tasklists")
                .document(taskListId)
                .collection("tasks")
                .add(task)
                .await()

            emit(ResultWrapper.Success(Unit))

        } catch (e: Exception) {
            Log.e("TaskRepository", "Error creating task", e)
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unexpected error"))
        }
    }.flowOn(Dispatchers.IO)


    fun updateTask(taskListId: String, taskId: String, updates: Map<String, Any?>): Flow<ResultWrapper<Unit>> = flow {
        try {
            emit(ResultWrapper.Loading())

            db.collection("tasklists")
                .document(taskListId)
                .collection("tasks")
                .document(taskId)
                .update(updates)
                .await()

            emit(ResultWrapper.Success(Unit))

        } catch (e: Exception) {
            Log.e("TaskRepository", "Error updating task", e)
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unexpected error"))
        }
    }.flowOn(Dispatchers.IO)


    fun deleteTask(taskListId: String, taskId: String): Flow<ResultWrapper<Unit>> = flow {
        try {
            emit(ResultWrapper.Loading())

            db.collection("tasklists")
                .document(taskListId)
                .collection("tasks")
                .document(taskId)
                .delete()
                .await()

            emit(ResultWrapper.Success(Unit))

        } catch (e: Exception) {
            Log.e("TaskRepository", "Error deleting task", e)
            emit(ResultWrapper.Error(e.localizedMessage ?: "Unexpected error"))
        }
    }.flowOn(Dispatchers.IO)
}
