package com.example.tasklist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    val tasks: StateFlow<List<TaskItem>> =
        repository.observeTasks()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )

    fun addTask(rawTitle: String) {
        val title = rawTitle.trim()
        if (title.isEmpty()) return

        viewModelScope.launch {
            repository.add(title)
        }
    }

    fun deleteTask(item: TaskItem) {
        viewModelScope.launch {
            repository.delete(item)
        }
    }

    fun setDone(item: TaskItem, done: Boolean) {
        viewModelScope.launch {
            repository.update(item.copy(isDone = done))
        }
    }

    fun renameTask(item: TaskItem, newTitle: String) {
        val title = newTitle.trim()
        if (title.isEmpty()) return

        viewModelScope.launch {
            repository.update(item.copy(title = title))
        }
    }
}