package com.example.todoapp.presenter.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.todoapp.data.entity.TaskEntity
import com.example.todoapp.data.entity.TaskStatus
import com.example.todoapp.domain.DeleteTaskUseCase
import com.example.todoapp.domain.ObserveAllTasksUseCase
import com.example.todoapp.domain.UpdateTaskUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.lifecycle.viewModelScope

class TaskListViewModel @javax.inject.Inject constructor(
    private val observeAllTasksUseCase: ObserveAllTasksUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    val tasks: LiveData<List<TaskEntity>> = observeAllTasksUseCase()
        .flowOn(Dispatchers.IO)
        .asLiveData()

    fun changeStatus(task: TaskEntity) {
        val nextStatus = when (task.status) {
            TaskStatus.TODO -> TaskStatus.IN_PROGRESS
            TaskStatus.IN_PROGRESS -> TaskStatus.DONE
            TaskStatus.DONE -> TaskStatus.DONE
        }
        if (nextStatus == task.status) return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                updateTaskUseCase(task.copy(status = nextStatus))
            }
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                deleteTaskUseCase(task.id)
            }
        }
    }
}
