package com.example.todoapp.domain

import com.example.todoapp.data.entity.TaskEntity
import com.example.todoapp.data.repository.TaskRepository
import javax.inject.Inject

class UpdateTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: TaskEntity) = repository.updateTask(task)
}
