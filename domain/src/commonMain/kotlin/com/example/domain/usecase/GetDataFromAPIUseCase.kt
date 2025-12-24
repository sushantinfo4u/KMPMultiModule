package com.example.domain.usecase

class GetDataFromAPIUseCase(private val repository: UserRepository) {

    suspend operator fun invoke() = repository.getDataFromAPI()
}