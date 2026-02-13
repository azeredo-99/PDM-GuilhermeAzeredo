package com.example.taskmanager.models

data class TaskList(
    var docId: String? = null,
    var name: String = "",
    var owners: List<String> = emptyList()
)
