package com.example.todoapp.domain

import com.example.todoapp.data.entity.TaskEntity
import com.example.todoapp.data.repository.TaskRepository
import javax.inject.Inject

class GetTaskByIdUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id: Long): TaskEntity? = repository.getTaskById(id)
}
