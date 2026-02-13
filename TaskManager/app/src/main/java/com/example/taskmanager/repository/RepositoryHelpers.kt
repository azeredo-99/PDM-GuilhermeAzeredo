package com.example.taskmanager.repository

import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.QuerySnapshot
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow


fun Query.snapshotFlow(): Flow<QuerySnapshot> = callbackFlow {
    val listenerRegistration = addSnapshotListener { snapshot, error ->
        if (error != null) {
            close(error)
            return@addSnapshotListener
        }

        if (snapshot != null) {
            trySend(snapshot).isSuccess
        }
    }


    awaitClose {
        listenerRegistration.remove()
    }
}


fun DocumentReference.snapshotFlow(): Flow<DocumentSnapshot> = callbackFlow {
    val listenerRegistration = addSnapshotListener { snapshot, error ->
        if (error != null) {
            close(error)
            return@addSnapshotListener
        }

        if (snapshot != null) {
            trySend(snapshot).isSuccess
        }
    }

    awaitClose {
        listenerRegistration.remove()
    }
}
