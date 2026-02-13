package com.example.taskmanager.models

data class Task(
    var docId: String? = null,
    var listId: String? = null,
    var name: String? = null,
    var qtd: Double? = null,
    var checked: Boolean? = null
)
