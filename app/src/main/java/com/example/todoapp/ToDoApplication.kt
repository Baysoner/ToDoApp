package com.example.todoapp

import com.example.todoapp.di.AppComponent
import com.example.todoapp.di.DaggerAppComponent
import com.example.todoapp.di.HasAppComponent

class ToDoApplication : android.app.Application(), HasAppComponent {

    override val appComponent: AppComponent by lazy {
        DaggerAppComponent.factory().create(this)
    }
}
