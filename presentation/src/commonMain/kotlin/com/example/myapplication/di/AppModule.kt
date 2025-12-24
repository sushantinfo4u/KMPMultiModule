package com.example.myapplication.di

import com.example.data.UserApi
import com.example.data.UserRepositoryImpl
import com.example.domain.usecase.GetDataFromAPIUseCase
import com.example.myapplication.viewmodel.UserViewModel

object AppModule {
    private val api = UserApi()
    private val repository = UserRepositoryImpl(api)
    private val getUsersUseCase = GetDataFromAPIUseCase(repository)

    fun provideUserViewModel() =
        UserViewModel(getUsersUseCase)
}
