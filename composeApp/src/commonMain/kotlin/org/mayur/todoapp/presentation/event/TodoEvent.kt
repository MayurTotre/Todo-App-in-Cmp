package org.mayur.todoapp.presentation.event

import org.mayur.todoapp.domain.model.Todo

sealed class TodoEvent {
    data class AddTodo(val title: String, val description: String) : TodoEvent()
    data class UpdateTodo(val todo: Todo) : TodoEvent()
    data class DeleteTodo(val id: String) : TodoEvent()
    data class ToggleCompletion(val todo: Todo) : TodoEvent()
    data class SelectTodo(val todo: Todo?) : TodoEvent()
    object ShowDialog : TodoEvent()
    object HideDialog : TodoEvent()
}