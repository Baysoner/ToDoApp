package com.example.todoapp.presenter.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.entity.TaskEntity
import com.example.todoapp.data.entity.TaskStatus
import com.example.todoapp.domain.CreateTaskUseCase
import com.example.todoapp.domain.DeleteTaskUseCase
import com.example.todoapp.domain.GetTaskByIdUseCase
import com.example.todoapp.domain.UpdateTaskUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CreateEditTaskViewModel @javax.inject.Inject constructor(
    private val getTaskByIdUseCase: GetTaskByIdUseCase,
    private val createTaskUseCase: CreateTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    private val _task = MutableStateFlow<TaskEntity?>(null)
    val task: LiveData<TaskEntity?> = _task.asLiveData()

    private val _saveResult = MutableLiveData<SaveResult>()
    val saveResult: LiveData<SaveResult> = _saveResult

    sealed class SaveResult {
        data object Success : SaveResult()
        data object Deleted : SaveResult()
        data class Error(val message: String) : SaveResult()
    }

    fun loadTask(taskId: Long) {
        if (taskId <= 0L) {
            _task.value = null
            return
        }
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                _task.value = getTaskByIdUseCase(taskId)
            }
        }
    }

    fun createTask(title: String, description: String) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                try {
                    createTaskUseCase(title.trim(), description.trim())
                    _saveResult.postValue(SaveResult.Success)
                } catch (e: Exception) {
                    _saveResult.postValue(SaveResult.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }

    fun updateTask(
        id: Long,
        title: String,
        description: String,
        status: TaskStatus
    ) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                try {
                    val current = _task.value ?: getTaskByIdUseCase(id) ?: return@withContext
                    val updated = current.copy(
                        title = title.trim(),
                        description = description.trim(),
                        status = status
                    )
                    updateTaskUseCase(updated)
                    _task.value = updated
                    _saveResult.postValue(SaveResult.Success)
                } catch (e: Exception) {
                    _saveResult.postValue(SaveResult.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }

    fun updateStatus(task: TaskEntity, newStatus: TaskStatus) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                try {
                    val updated = task.copy(status = newStatus)
                    updateTaskUseCase(updated)
                    _task.value = updated
                } catch (_: Exception) { }
            }
        }
    }

    fun deleteTask(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                try {
                    deleteTaskUseCase(id)
                    _saveResult.postValue(SaveResult.Deleted)
                } catch (e: Exception) {
                    _saveResult.postValue(SaveResult.Error(e.message ?: "Unknown error"))
                }
            }
        }
    }

    fun clearSaveResult() {
        _saveResult.value = null
    }
}
