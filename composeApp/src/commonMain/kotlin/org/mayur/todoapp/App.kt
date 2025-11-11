package org.mayur.todoapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.mayur.todoapp.di.AppModule
import org.mayur.todoapp.presentation.ui.screens.TodoScreen

import todoappcmp.composeapp.generated.resources.Res
import todoappcmp.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    val viewModel = remember { AppModule.provideTodoViewModel() }
    val state by viewModel.state.collectAsState()

    MaterialTheme {
        TodoScreen(
            state = state,
            onEvent = viewModel::onEvent,

        )
    }
}