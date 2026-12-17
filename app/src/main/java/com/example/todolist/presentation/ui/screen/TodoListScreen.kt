package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoRow

@Composable
fun TodoListScreen(
    todos: List<TodoItem>,
    isBusy: Boolean,
    errorMessage: String?,
    onToggle: (Int) -> Unit,
    onRetry: () -> Unit,
    onOpen: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Задачи", style = MaterialTheme.typography.headlineMedium)
        }
        if (errorMessage != null) {
            item {
                Column {
                    Text(errorMessage, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = onRetry) {
                        Text("Повторить")
                    }
                }
            }
        } else if (todos.isEmpty()) {
            item {
                Text(if (isBusy) "Загрузка…" else "Список задач пуст")
            }
        }
        items(todos, key = { it.id }) { todo ->
            TodoRow(
                todo = todo,
                canToggle = !isBusy,
                onToggle = { onToggle(todo.id) },
                onOpen = { onOpen(todo.id) }
            )
        }
    }
}
