package com.example.midterm_project

import android.app.Application

class MyApplication : Application() {

    // Create a single instance of the repository for the whole app
    val repository by lazy {
        DataRepository(applicationContext)
    }

    // Pass the repository to the ViewModel
    val orderViewModel by lazy {
        OrderViewModel(repository)
    }
}