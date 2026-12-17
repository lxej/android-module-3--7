package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.example.todolist.navigation.TodoNavHost
import com.example.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    private val todoViewModel by viewModels<TodoViewModel> {
        viewModelFactory {
            initializer {
                val dataSource = TodoJsonDataSource(applicationContext)
                val repository = TodoRepositoryImpl(dataSource)
                TodoViewModel(
                    getTodos = GetTodosUseCase(repository),
                    toggleTodoStatus = ToggleTodoUseCase(repository)
                )
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme(colorScheme = TodoColors) {
                TodoNavHost(todoViewModel)
            }
        }
    }
}

private val TodoColors = lightColorScheme(
    primary = Color(0xFF2C6148),
    background = Color(0xFFF7F9F4),
    surface = Color(0xFFF7F9F4),
    surfaceContainerLow = Color(0xFFEBF0E8),
    onSurface = Color(0xFF19231C),
    onSurfaceVariant = Color(0xFF4A574E)
)
