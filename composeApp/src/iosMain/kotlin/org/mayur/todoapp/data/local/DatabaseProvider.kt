package org.mayur.todoapp.data.local

import org.mayur.todoapp.data.local.database.DatabaseBuilder

actual object DatabaseProvider {
    actual fun provideDatabaseBuilder(): DatabaseBuilder {
        return DatabaseBuilder()
    }
}