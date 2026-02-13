package com.example.taskmanager.repository

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.example.taskmanager.models.TaskList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class TaskListRepository @Inject constructor(
    private val db: FirebaseFirestore
) {

    // ============================================================
    // FETCH TASK LISTS (tempo real sem crash)
    // ============================================================
    fun fetchTaskLists(): Flow<ResultWrapper<List<TaskList>>> = channelFlow {
        trySend(ResultWrapper.Loading())

        val uid = Firebase.auth.currentUser?.uid
        if (uid == null) {
            trySend(ResultWrapper.Error("User not authenticated"))
            return@channelFlow
        }

        val query = db
            .collection("tasklists")
            .whereArrayContains("owners", uid)

        // Listener sem usar collect → evita Flow invariant crash
        val listener = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                trySend(ResultWrapper.Error(error.localizedMessage ?: "Unexpected Error"))
                return@addSnapshotListener
            }

            if (snapshot != null) {
                val lists = snapshot.documents.mapNotNull { doc ->
                    doc.toObject(TaskList::class.java)?.apply {
                        docId = doc.id
                    }
                }

                trySend(ResultWrapper.Success(lists))
            }
        }

        awaitClose { listener.remove() }
    }.flowOn(Dispatchers.IO)

    // ============================================================
    // CREATE TASK LIST
    // ============================================================
    fun createTaskList(taskList: TaskList): Flow<ResultWrapper<Unit>> = channelFlow {
        trySend(ResultWrapper.Loading())

        val uid = Firebase.auth.currentUser?.uid
        if (uid == null) {
            trySend(ResultWrapper.Error("User not authenticated"))
            return@channelFlow
        }

        val newList = taskList.copy(
            owners = listOf(uid)
        )

        db.collection("tasklists")
            .add(newList)
            .addOnSuccessListener {
                trySend(ResultWrapper.Success(Unit))
            }
            .addOnFailureListener { e ->
                trySend(ResultWrapper.Error(e.localizedMessage ?: "Unexpected Error"))
            }

        awaitClose { }
    }.flowOn(Dispatchers.IO)
}
