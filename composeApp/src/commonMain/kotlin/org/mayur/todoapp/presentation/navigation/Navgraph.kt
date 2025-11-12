package org.mayur.todoapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavArgument
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import org.mayur.todoapp.presentation.ui.screens.TodoDetailsScreen
import org.mayur.todoapp.presentation.ui.screens.TodoScreen
import org.mayur.todoapp.presentation.viewmodel.TodoViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: TodoViewModel
) {
    val state = viewModel.state.collectAsState()

    NavHost(
        navController = navController,

        startDestination = Screen.TodoList.route
    ) {
        composable(route = Screen.TodoList.route) {
            TodoScreen(
                state = state.value,
                onEvent = viewModel::onEvent,
                onNavigateToDetail = { todoId ->
                    navController.navigate(Screen.TodoDetails.createRoute(todoId))
                }
            )
        }

        composable(
            route = Screen.TodoDetails.route,
            arguments = listOf(
                navArgument("todoId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getString("todoId") ?: return@composable
            TodoDetailsScreen(
                todoId = todoId,
                state = state.value,
                onEvent = viewModel::onEvent,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )


        }

    }
}
