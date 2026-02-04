package com.example.pruebatecnica.data

import com.example.pruebatecnica.domain.model.CoreBank
import com.example.pruebatecnica.domain.repository.CoreBankRepository

class CoreBankRepositoryImpl(): CoreBankRepository {
    override fun getCoreBankData(): CoreBank {
        return CoreBank("123", 5000.0, "active")
        /*return listOf(
            CoreBank("123", 5000.0, "active"),
            CoreBank("456", 3000.0, "inactive"),
            CoreBank("789", 2000.0, "active")
        )*/
    }
}