package org.mayur.todoapp.di

import org.mayur.todoapp.data.local.DatabaseProvider
import org.mayur.todoapp.data.local.database.TodoDatabase
import org.mayur.todoapp.data.repository.TodoRepositoryImpl
import org.mayur.todoapp.domain.repository.TodoRepository
import org.mayur.todoapp.domain.usecase.AddTodoUseCase
import org.mayur.todoapp.domain.usecase.DeleteTodoUseCase
import org.mayur.todoapp.domain.usecase.GetAllTodoUseCase
import org.mayur.todoapp.domain.usecase.GetTodoByIdUseCase
import org.mayur.todoapp.domain.usecase.UpdateTodoUseCase
import org.mayur.todoapp.presentation.viewmodel.TodoViewModel

object AppModule {

    private val database: TodoDatabase by lazy {
        DatabaseProvider.provideDatabaseBuilder().build()
    }
    private val todoRepository: TodoRepository by lazy {
        TodoRepositoryImpl(database.todoDao())
    }

    private val getAllTodosUseCase: GetAllTodoUseCase by lazy {
        GetAllTodoUseCase(todoRepository)
    }

    private val getTodoByIdUseCase: GetTodoByIdUseCase by lazy {
        GetTodoByIdUseCase(todoRepository)
    }

    private val addTodoUseCase: AddTodoUseCase by lazy {
        AddTodoUseCase(todoRepository)
    }

    private val updateTodoUseCase: UpdateTodoUseCase by lazy {
        UpdateTodoUseCase(todoRepository)
    }

    private val deleteTodoUseCase: DeleteTodoUseCase by lazy {
        DeleteTodoUseCase(todoRepository)
    }

    fun provideTodoViewModel(): TodoViewModel {
        return TodoViewModel(
            getAllTodosUseCase = getAllTodosUseCase,
            addTodoUseCase = addTodoUseCase,
            updateTodoUseCase = updateTodoUseCase,
            deleteTodoUseCase = deleteTodoUseCase,
            getTodoByIdUseCase = getTodoByIdUseCase
        )
    }
}
