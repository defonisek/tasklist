package com.example.tasklist

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [TaskItem::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}