package com.example.todolist.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoNavHost(viewModel: TodoViewModel) {
    val navController = rememberNavController()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        NavHost(
            navController = navController,
            startDestination = "list",
            modifier = Modifier.safeDrawingPadding()
        ) {
            composable("list") {
                TodoListScreen(
                    todos = viewModel.todos,
                    isBusy = viewModel.isBusy,
                    errorMessage = viewModel.errorMessage,
                    onToggle = viewModel::toggleTodo,
                    onRetry = viewModel::loadTodos,
                    onOpen = { id ->
                        navController.navigate("detail/$id") {
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(
                route = "detail/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { entry ->
                val id = entry.arguments?.getInt("id")
                val todo = viewModel.todos.firstOrNull { it.id == id }
                TodoDetailScreen(
                    todo = todo,
                    isLoading = viewModel.isBusy,
                    errorMessage = viewModel.errorMessage,
                    onBack = { navController.navigateUp() }
                )
            }
        }
    }
}
