package org.mayur.todoapp.domain.usecase

import kotlinx.coroutines.flow.Flow
import org.mayur.todoapp.domain.model.Todo
import org.mayur.todoapp.domain.repository.TodoRepository

class DeleteTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: String) {
        return repository.deleteTodo(id)
    }
}