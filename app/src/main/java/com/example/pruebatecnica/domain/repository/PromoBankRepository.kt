package com.example.pruebatecnica.domain.repository

import com.example.pruebatecnica.data.model.PromoBankDto

interface PromoBankRepository {
    suspend fun getPromoBankData(): List<PromoBankDto>
}