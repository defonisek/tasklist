package com.example.tasklist

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY id DESC")
    fun observeAll(): Flow<List<TaskItem>>

    @Insert
    suspend fun insert(item: TaskItem): Long

    @Update
    suspend fun update(item: TaskItem)

    @Delete
    suspend fun delete(item: TaskItem)

    @Query("DELETE FROM tasks")
    suspend fun deleteAll()
}