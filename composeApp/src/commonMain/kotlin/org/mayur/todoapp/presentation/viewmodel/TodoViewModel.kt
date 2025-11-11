package org.mayur.todoapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.mayur.todoapp.domain.model.Todo
import org.mayur.todoapp.domain.usecase.AddTodoUseCase
import org.mayur.todoapp.domain.usecase.DeleteTodoUseCase
import org.mayur.todoapp.domain.usecase.GetAllTodoUseCase
import org.mayur.todoapp.domain.usecase.GetTodoByIdUseCase
import org.mayur.todoapp.domain.usecase.UpdateTodoUseCase
import org.mayur.todoapp.presentation.event.TodoEvent
import org.mayur.todoapp.presentation.state.TodoState
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class TodoViewModel(
    private val getAllTodosUseCase: GetAllTodoUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase,
    private val getTodoByIdUseCase: GetTodoByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(TodoState())
    val state: StateFlow<TodoState> = _state.asStateFlow()

    init {
        observeTodos()
    }

    private fun observeTodos() {
        viewModelScope.launch {
            getAllTodosUseCase()
                .catch { e ->
                    _state.update {
                        it.copy(error = e.message, isLoading = false)
                    }
                }
                .collect { todos ->
                    _state.update {
                        it.copy(todos = todos, isLoading = false)
                    }
                }
        }
    }


    @OptIn(ExperimentalTime::class)
    fun addTodo(title: String, description: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val todo = Todo(
                    id = generateId(),
                    title = title,
                    description = description,
                    isCompleted = false,
                    createdAt = Clock.System.now().toEpochMilliseconds()
                )
                addTodoUseCase(todo)
                hideDialog()
            } catch (e: Exception) {
                _state.update {
                    it.copy(error = e.message, isLoading = false)
                }
            }
        }
    }

    private fun updateTodo(todo: Todo) {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true)
            }
            try {
                updateTodoUseCase(todo)
                hideDialog()
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }

    private fun deleteTodo(id: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true)
            }
            try {
                deleteTodoUseCase(id)
            } catch (e: Exception) {
                _state.update { it.copy(error = e.message) }
            }
        }
    }

    @OptIn(ExperimentalTime::class)
    private fun generateId(): String {
        return Clock.System.now().toEpochMilliseconds().toString()
    }

    private fun hideDialog() {
        _state.update {
            it.copy(
                isDialogVisible = false,
                selectedTodo = null
            )
        }
    }

    private fun toggleCompletion(todo: Todo) {
        viewModelScope.launch {
            try {
                val updatedTodo = todo.copy(isCompleted = !todo.isCompleted)
                updateTodoUseCase(updatedTodo)
            } catch (e: Exception) {
                _state.update { it.copy(error = e.message) }
            }
        }
    }

    private fun selectTodo(todo: Todo?) {
        _state.update { it.copy(selectedTodo = todo) }
    }

    private fun showDialog() {
        _state.update { it.copy(isDialogVisible = true) }
    }

    fun onEvent(event: TodoEvent) {
        when (event) {
            is TodoEvent.AddTodo -> addTodo(event.title, event.description)
            is TodoEvent.UpdateTodo -> updateTodo(event.todo)
            is TodoEvent.DeleteTodo -> deleteTodo(event.id)
            is TodoEvent.ToggleCompletion -> toggleCompletion(event.todo)
            is TodoEvent.SelectTodo -> selectTodo(event.todo)
            TodoEvent.ShowDialog -> showDialog()
            TodoEvent.HideDialog -> hideDialog()
        }
    }

}


