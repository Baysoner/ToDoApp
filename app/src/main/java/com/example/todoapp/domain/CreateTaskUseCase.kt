package com.example.todoapp.domain

import com.example.todoapp.data.entity.TaskEntity
import com.example.todoapp.data.entity.TaskStatus
import com.example.todoapp.data.repository.TaskRepository
import javax.inject.Inject

class CreateTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(title: String, description: String): Long {
        val task = TaskEntity(
            title = title,
            description = description,
            status = TaskStatus.TODO,
            createdAt = System.currentTimeMillis()
        )
        return repository.insertTask(task)
    }
}
