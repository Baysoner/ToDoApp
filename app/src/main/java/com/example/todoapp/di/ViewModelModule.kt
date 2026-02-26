package com.example.todoapp.di

import androidx.lifecycle.ViewModel
import com.example.todoapp.presenter.viewmodel.CreateEditTaskViewModel
import com.example.todoapp.presenter.viewmodel.TaskListViewModel
import dagger.Module
import dagger.Provides
import javax.inject.Provider
import kotlin.reflect.KClass

@Module
object ViewModelModule {

    @Provides
    @JvmStatic
    fun provideViewModelMap(
        taskListViewModelProvider: Provider<TaskListViewModel>,
        createEditTaskViewModelProvider: Provider<CreateEditTaskViewModel>
    ): Map<KClass<out ViewModel>, @JvmSuppressWildcards Provider<ViewModel>> = mapOf(
        TaskListViewModel::class to Provider { taskListViewModelProvider.get() },
        CreateEditTaskViewModel::class to Provider { createEditTaskViewModelProvider.get() }
    )
}
