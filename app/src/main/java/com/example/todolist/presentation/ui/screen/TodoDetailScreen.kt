package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(todo: TodoItem?, isLoading: Boolean, errorMessage: String?, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("Назад")
        }
        if (todo == null) {
            Text(errorMessage ?: if (isLoading) "Загрузка…" else "Задача не найдена")
        } else {
            Text(todo.title, style = MaterialTheme.typography.headlineMedium)
            Text(todo.description, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = if (todo.isCompleted) "Выполнено" else "Не выполнено",
                style = MaterialTheme.typography.titleMedium,
                color = if (todo.isCompleted) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}
