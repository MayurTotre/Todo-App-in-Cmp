package org.mayur.todoapp.domain.usecase

import kotlinx.coroutines.flow.Flow
import org.mayur.todoapp.domain.model.Todo
import org.mayur.todoapp.domain.repository.TodoRepository

class GetAllTodoUseCase(private val repository: TodoRepository) {
    operator fun invoke(): Flow<List<Todo>> {
        return repository.getAllTodos()
    }
}
