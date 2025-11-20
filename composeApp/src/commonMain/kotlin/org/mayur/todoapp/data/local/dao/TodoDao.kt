package org.mayur.todoapp.data.local.dao

import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import org.mayur.todoapp.data.dto.TodoDto

interface TodoDao {
    @Query("SELECT * FROM todos ORDER BY createdAt DESC")
    fun getAllTodos(): Flow<List<TodoDto>>

    @Query("SELECT * FROM todos WHERE id = :id")
    suspend fun getTodoById(id: String): TodoDto?

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    fun addTodo(todo: TodoDto)

    @Update(onConflict = OnConflictStrategy.Companion.REPLACE)
    fun updateTodo(todo: TodoDto)

    @Query("DELETE FROM todos WHERE id = :id")
    fun deleteTodo(id: String)

    @Query("DELETE FROM todos")
    fun deleteAllTodos()

}