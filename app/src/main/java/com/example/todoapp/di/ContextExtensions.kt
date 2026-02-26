package com.example.todoapp.di

import android.content.Context

fun Context.appComponent(): AppComponent {
    return (applicationContext as? HasAppComponent)?.appComponent
        ?: throw IllegalStateException("Application must implement HasAppComponent")
}

interface HasAppComponent {
    val appComponent: AppComponent
}
