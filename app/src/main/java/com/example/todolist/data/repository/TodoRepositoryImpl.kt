package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(private val dataSource: TodoJsonDataSource) : TodoRepository {
    override suspend fun getTodos(): List<TodoItem> = withContext(Dispatchers.IO) {
        dataSource.getTodos().map { todo ->
            TodoItem(
                id = todo.id,
                title = todo.title,
                description = todo.description,
                isCompleted = dataSource.getStatus(todo.id, todo.isCompleted)
            )
        }
    }

    override suspend fun toggleTodo(id: Int) {
        withContext(Dispatchers.IO) {
            val todo = dataSource.getTodos().firstOrNull { it.id == id }
            if (todo != null) {
                val isCompleted = dataSource.getStatus(id, todo.isCompleted)
                dataSource.saveStatus(id, !isCompleted)
            }
        }
    }
}
