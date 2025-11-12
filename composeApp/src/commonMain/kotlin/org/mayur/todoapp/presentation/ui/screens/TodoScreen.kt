package org.mayur.todoapp.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.mayur.todoapp.presentation.event.TodoEvent
import org.mayur.todoapp.presentation.state.TodoState
import org.mayur.todoapp.presentation.ui.components.AddEditTodoDialog
import org.mayur.todoapp.presentation.ui.components.TodoItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoScreen(
    state: TodoState,
    onEvent: (TodoEvent) -> Unit,
    onNavigateToDetail: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Todo App") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onEvent(TodoEvent.ShowDialog) }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Todo"
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                state.todos.isEmpty() -> {
                    Text(
                        text = "No todos yet. Add one!",
                        modifier = Modifier.align(Alignment.Center),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                            bottom = 88.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(
                            items = state.todos,
                            key = { it.id }
                        ) { todo ->
                            TodoItem(
                                todo = todo,
                                onToggleComplete = {
                                    onEvent(TodoEvent.ToggleCompletion(todo))
                                },
                                onEdit = {
                                    onEvent(TodoEvent.SelectTodo(todo))
                                    onEvent(TodoEvent.ShowDialog)
                                },
                                onDelete = {
                                    onEvent(TodoEvent.DeleteTodo(todo.id))
                                },
                                onClick = {
                                    onNavigateToDetail(todo.id)
                                }
                            )
                        }
                    }

                }

            }

            if (state.isDialogVisible) {
                AddEditTodoDialog(
                    todo = state.selectedTodo,
                    onDismiss = { onEvent(TodoEvent.HideDialog) },
                    onSave = { title, description ->
                        if (state.selectedTodo != null) {
                            onEvent(
                                TodoEvent.UpdateTodo(
                                    state.selectedTodo.copy(
                                        title = title,
                                        description = description
                                    )
                                )
                            )
                        } else {
                            onEvent(
                                TodoEvent.AddTodo(title, description)
                            )
                        }
                    }
                )
            }
            state.error?.let { error ->
                Snackbar(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp)
                ) {
                    Text(text = error)
                }
            }
        }
    }

}