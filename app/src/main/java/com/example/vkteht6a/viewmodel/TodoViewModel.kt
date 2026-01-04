package com.example.vkteht6a.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkteht6a.model.Todo
import com.example.vkteht6a.model.TodosApi
import kotlinx.coroutines.launch

class TodoViewModel: ViewModel() {
    val todos = mutableListOf<Todo>()
    init {
        getTodosList()
    }

    private fun getTodosList() {
        viewModelScope.launch {
            var todosApi: TodosApi? = null
            try {
                todosApi = TodosApi.Companion!!.getInstance()
                todos.clear()
                todos.addAll(todosApi.getTodos())
            } catch (e: Exception) {
                Log.d("TODOVIEWMODEL",e.message.toString())
            }
        }
    }
}
