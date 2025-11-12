package org.mayur.todoapp.presentation.navigation

sealed class Screen(val route: String) {
    object TodoList: Screen("todo_list")
    object TodoDetails: Screen("todo_detail/{todoId}") {
        fun createRoute(todoId: String) = "todo_detail/$todoId"
    }
}
