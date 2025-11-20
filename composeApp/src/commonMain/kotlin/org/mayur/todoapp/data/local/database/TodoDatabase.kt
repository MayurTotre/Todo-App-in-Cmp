package org.mayur.todoapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import org.mayur.todoapp.data.dto.TodoDto
import org.mayur.todoapp.data.local.dao.TodoDao

@Database(
    entities = [TodoDto::class],
    version = 1,
    exportSchema = false
)
abstract class TodoDatabase: RoomDatabase(){
    abstract fun todoDao(): TodoDao

    companion object {
        const val DATABASE_NAME = "todo_database.db"
    }
}