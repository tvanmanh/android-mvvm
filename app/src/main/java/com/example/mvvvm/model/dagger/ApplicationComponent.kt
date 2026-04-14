package com.example.mvvvm.model.dagger

import com.example.mvvvm.presentation.activity.signIn.SignInActivity
import com.example.mvvvm.presentation.activity.signIn.SignInViewModel
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [RepositoryModule::class, ViewModelModule::class])
interface ApplicationComponent {
    fun inject(activity: SignInActivity)
}