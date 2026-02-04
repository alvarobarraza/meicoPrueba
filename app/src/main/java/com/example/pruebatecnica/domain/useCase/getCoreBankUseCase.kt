package com.example.pruebatecnica.domain.useCase

import com.example.pruebatecnica.domain.model.CoreBank
import com.example.pruebatecnica.domain.repository.CoreBankRepository

class GetCoreBankUseCase(private val repository: CoreBankRepository) {
    suspend operator fun invoke(): CoreBank {
        return repository.getCoreBankData()
    }
}