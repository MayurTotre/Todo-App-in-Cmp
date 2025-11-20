package org.mayur.todoapp.data.local.database

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import platform.Foundation.NSHomeDirectory

actual class DatabaseBuilder {
    actual fun build(): TodoDatabase {
        val dbFile = NSHomeDirectory() + "/${TodoDatabase.DATABASE_NAME}"
        return Room.databaseBuilder<TodoDatabase>(
            name = dbFile
        )
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()

    }
}