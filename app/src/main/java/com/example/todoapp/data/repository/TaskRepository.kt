package com.example.todoapp.data.repository

import com.example.todoapp.data.database.TaskDao
import com.example.todoapp.data.entity.TaskEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepository @Inject constructor(
    private val taskDao: TaskDao
) {

    fun observeAllTasks(): Flow<List<TaskEntity>> = taskDao.observeAll()

    suspend fun getTaskById(id: Long): TaskEntity? = taskDao.getById(id)

    suspend fun insertTask(task: TaskEntity): Long = taskDao.insert(task)

    suspend fun updateTask(task: TaskEntity) = taskDao.update(task)

    suspend fun deleteTask(id: Long) = taskDao.deleteById(id)
}
