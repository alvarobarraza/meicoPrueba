package com.example.pruebatecnica.domain.repository

import com.example.pruebatecnica.data.model.CoreBankDto

interface CoreBankRepository {
    suspend fun getCoreBankData(): CoreBankDto
}
