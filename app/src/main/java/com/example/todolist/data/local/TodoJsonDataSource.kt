package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.JsonParseException
import java.io.IOException

class TodoJsonDataSource(private val context: Context) {
    private val gson = Gson()
    private val preferences = context.getSharedPreferences("todo_status", Context.MODE_PRIVATE)

    fun getTodos(): List<TodoItemDto> {
        val json = context.assets.open("todos.json").bufferedReader().use { it.readText() }
        try {
            val todos = gson.fromJson(json, Array<TodoItemDto>::class.java)
            return todos?.toList() ?: throw IOException("Файл todos.json пуст")
        } catch (error: JsonParseException) {
            throw IOException("Не удалось прочитать todos.json", error)
        }
    }

    fun getStatus(id: Int, defaultStatus: Boolean): Boolean {
        return preferences.getBoolean(id.toString(), defaultStatus)
    }

    fun saveStatus(id: Int, isCompleted: Boolean) {
        val saved = preferences.edit().putBoolean(id.toString(), isCompleted).commit()
        if (!saved) {
            throw IOException("Не удалось сохранить статус задачи")
        }
    }
}
