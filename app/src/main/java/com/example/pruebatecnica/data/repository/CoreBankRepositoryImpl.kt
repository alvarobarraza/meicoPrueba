package com.example.pruebatecnica.data.repository

import com.example.pruebatecnica.data.model.CoreBankDto
import com.example.pruebatecnica.domain.repository.CoreBankRepository
import kotlinx.coroutines.delay

class CoreBankRepositoryImpl(): CoreBankRepository {
    override suspend fun getCoreBankData(): CoreBankDto {
        delay(900)
        return CoreBankDto("892747939", 5000.0, "active")
    }
}