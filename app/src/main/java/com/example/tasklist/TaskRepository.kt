package com.example.tasklist

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao: TaskDao) {

    fun observeTasks(): Flow<List<TaskItem>> = dao.observeAll()

    suspend fun add(title: String) {
        dao.insert(TaskItem(title = title))
    }

    suspend fun update(item: TaskItem) {
        dao.update(item)
    }

    suspend fun delete(item: TaskItem) {
        dao.delete(item)
    }
}