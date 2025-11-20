package org.mayur.todoapp.data.local.database
import androidx.room.Room
import androidx.room.RoomDatabase

expect class DatabaseBuilder {
    fun build(): TodoDatabase
}


