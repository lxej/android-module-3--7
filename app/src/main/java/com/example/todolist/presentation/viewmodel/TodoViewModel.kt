package com.example.todolist.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import java.io.IOException
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodoStatus: ToggleTodoUseCase
) : ViewModel() {
    var todos by mutableStateOf<List<TodoItem>>(emptyList())
        private set

    var isBusy by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        loadTodos()
    }

    fun loadTodos() {
        updateTodos()
    }

    fun toggleTodo(id: Int) {
        updateTodos(id)
    }

    private fun updateTodos(id: Int? = null) {
        if (isBusy) return
        isBusy = true
        errorMessage = null
        viewModelScope.launch {
            try {
                if (id != null) {
                    toggleTodoStatus(id)
                }
                todos = getTodos()
            } catch (error: IOException) {
                errorMessage = error.message ?: "Не удалось загрузить задачи"
            } finally {
                isBusy = false
            }
        }
    }
}
