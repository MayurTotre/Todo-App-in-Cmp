package org.mayur.todoapp.domain.model

data class Todo(
    val id: String,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val createdAt: Long
)