package com.example.pruebatecnica.domain.useCase

import com.example.pruebatecnica.domain.model.PromoBank
import com.example.pruebatecnica.domain.repository.PromoBankRepository

class GetPromoBankUseCase(private val repository: PromoBankRepository) {
    suspend fun invoke(): List<PromoBank> {
        return repository.getPromoBankData()
    }
}