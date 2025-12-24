package com.example.domain.usecase

import com.example.domain.User

interface UserRepository {
    fun getDataFromAPI(): List<String>
}