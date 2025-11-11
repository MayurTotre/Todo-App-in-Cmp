package org.mayur.todoapp.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import org.mayur.todoapp.data.dto.TodoDto
import org.mayur.todoapp.data.mapper.TodoMapper.toDomain
import org.mayur.todoapp.data.mapper.TodoMapper.toDto
import org.mayur.todoapp.domain.model.Todo
import org.mayur.todoapp.domain.repository.TodoRepository

class TodoRepositoryImpl: TodoRepository {
    private val _todosFlow = MutableStateFlow<List<TodoDto>>(emptyList())

    override fun getAllTodos(): Flow<List<Todo>> {
        return _todosFlow.map { dtoList ->
            dtoList.map { it.toDomain() }
        }
    }

    override suspend fun getTodoById(id: String): Todo? {
        return _todosFlow.value.find { it.id == id }?.toDomain()
    }

    override suspend fun addTodo(todo: Todo) {
        _todosFlow.update { todoDtos ->
            todoDtos + todo.toDto()
        }
    }

    override suspend fun updateTodo(todo: Todo) {
        _todosFlow.update { currentList ->
            currentList.map {
                if (it.id == todo.id) todo.toDto() else it
            }
        }
    }

    override suspend fun deleteTodo(id: String) {
        _todosFlow.update { currentList ->
            currentList.filter { it.id != id }
        }
    }
}