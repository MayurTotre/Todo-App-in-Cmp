package org.mayur.todoapp.domain.usecase

import org.mayur.todoapp.domain.repository.TodoRepository

class DeleteTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: String) {
        return repository.deleteTodo(id)
    }
}