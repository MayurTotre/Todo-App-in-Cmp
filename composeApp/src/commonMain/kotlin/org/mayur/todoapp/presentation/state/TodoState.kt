package org.mayur.todoapp.presentation.state

import org.mayur.todoapp.domain.model.Todo

data class TodoState(
    val todos: List<Todo> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedTodo: Todo? = null,
    val isDialogVisible: Boolean = false
)