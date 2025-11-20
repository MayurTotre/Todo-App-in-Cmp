package org.mayur.todoapp.data.local.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers

actual class DatabaseBuilder(private val context: Context) {
    actual fun build(): TodoDatabase {
        val dbFile = context.getDatabasePath(TodoDatabase.DATABASE_NAME)
        return Room.databaseBuilder<TodoDatabase>(
            context = context,
            name = dbFile.absolutePath
        )
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()
    }
}