package org.mayur.todoapp.data.local

import android.content.Context
import org.mayur.todoapp.data.local.database.DatabaseBuilder

lateinit var appContext: Context

actual object DatabaseProvider {
    actual fun provideDatabaseBuilder(): DatabaseBuilder {
        return DatabaseBuilder(appContext)
    }
}