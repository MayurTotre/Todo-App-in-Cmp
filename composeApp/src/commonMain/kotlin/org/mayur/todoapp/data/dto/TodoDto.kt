package org.mayur.todoapp.data.dto

data class TodoDto(
    val id: String,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val createdAt: Long
)