package org.mayur.todoapp.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import org.mayur.todoapp.data.dto.TodoDto
import org.mayur.todoapp.data.local.dao.TodoDao
import org.mayur.todoapp.data.mapper.TodoMapper.toDomain
import org.mayur.todoapp.data.mapper.TodoMapper.toDto
import org.mayur.todoapp.domain.model.Todo
import org.mayur.todoapp.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val todoDao: TodoDao
): TodoRepository {

    override fun getAllTodos(): Flow<List<Todo>> {
        return todoDao.getAllTodos().map { dtos ->
            dtos.map { it.toDomain() }
        }
    }

    override suspend fun getTodoById(id: String): Todo? {
        return todoDao.getTodoById(id)?.toDomain()
    }

    override suspend fun addTodo(todo: Todo) {
        todoDao.addTodo(todo.toDto())
    }

    override suspend fun updateTodo(todo: Todo) {
        todoDao.updateTodo(todo.toDto())
    }

    override suspend fun deleteTodo(id: String) {
        todoDao.deleteTodo(id)

    }
}