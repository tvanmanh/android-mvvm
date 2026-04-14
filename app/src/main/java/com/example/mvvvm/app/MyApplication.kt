package com.example.mvvvm.app

import android.app.Application
import com.example.mvvvm.model.dagger.ApplicationComponent
import com.example.mvvvm.model.dagger.DaggerApplicationComponent
import com.example.mvvvm.model.dagger.RepositoryModule
import com.example.mvvvm.model.dagger.ViewModelModule

class MyApplication: Application() {
    lateinit var appComponent: ApplicationComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerApplicationComponent.create()
    }
}