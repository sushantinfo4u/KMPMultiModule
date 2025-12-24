package com.example.data

import com.example.domain.User
import com.example.domain.usecase.UserRepository

class UserRepositoryImpl(private val apiService: UserApi) : UserRepository {

    override fun getDataFromAPI(): List<String> {
        return apiService.fetchUsers()
    }
}