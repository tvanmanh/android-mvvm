package com.example.mvvvm.model.dagger

import com.example.mvvvm.model.repository.UserRepository
import com.example.mvvvm.presentation.activity.signIn.SignInViewModel
import dagger.Module
import dagger.Provides

@Module
class ViewModelModule {
    @Provides
    fun provideSignInViewModel(userRepository: UserRepository): SignInViewModel {
        return SignInViewModel(userRepository)
    }
}