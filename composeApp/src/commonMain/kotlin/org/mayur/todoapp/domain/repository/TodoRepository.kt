package org.mayur.todoapp.domain.repository

import kotlinx.coroutines.flow.Flow
import org.mayur.todoapp.data.dto.TodoDto
import org.mayur.todoapp.domain.model.Todo

interface TodoRepository {
    fun getAllTodos(): Flow<List<Todo>>
    suspend fun getTodoById(id: String): Todo?
    suspend fun addTodo(todo: Todo)
    suspend fun updateTodo(todo: Todo)
    suspend fun deleteTodo(id: String)
}
