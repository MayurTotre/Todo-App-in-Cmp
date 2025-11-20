package org.mayur.todoapp.data.local

import org.mayur.todoapp.data.local.database.DatabaseBuilder

expect object DatabaseProvider {
    fun provideDatabaseBuilder(): DatabaseBuilder
}