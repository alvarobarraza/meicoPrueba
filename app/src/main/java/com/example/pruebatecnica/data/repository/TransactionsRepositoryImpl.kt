package com.example.pruebatecnica.data.repository

import com.example.pruebatecnica.data.model.TransactionDto
import com.example.pruebatecnica.data.model.TransactionsDto
import com.example.pruebatecnica.domain.repository.TransactionsRepository
import kotlinx.coroutines.delay

class TransactionsRepositoryImpl: TransactionsRepository {
    override suspend fun getRecentTransactions(): TransactionsDto {
        delay(1100)
        return TransactionsDto(
            data = listOf(
                TransactionDto("Uber", -15.0, "https://img.freepik.com/fotos-premium/renderizacion-3d-logotipo-uber-negro-translucido-brillante-flotando-angulo-elegante-45-grados_1020495-781520.jpg?semt=ais_user_personalization&w=740&q=80"),
                TransactionDto("Amazon", 2000.0, "https://static.dezeen.com/uploads/2025/05/amazon-rebrand-2025_dezeen_2364_col_1-1.jpg"),
                TransactionDto("Netflix", -9.99, "https://images.ctfassets.net/4cd45et68cgf/Rx83JoRDMkYNlMC9MKzcB/2b14d5a59fc3937afd3f03191e19502d/Netflix-Symbol.png?w=700&h=456"),
            )
        )
    }
}