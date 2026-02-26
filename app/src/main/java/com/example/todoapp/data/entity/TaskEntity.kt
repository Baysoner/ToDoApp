package com.example.todoapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE
}

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val status: TaskStatus,
    val createdAt: Long
)
