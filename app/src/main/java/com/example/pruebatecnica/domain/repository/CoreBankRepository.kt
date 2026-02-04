package com.example.pruebatecnica.domain.repository

import com.example.pruebatecnica.domain.model.CoreBank

interface CoreBankRepository {
    fun getCoreBankData(): CoreBank
}
