package com.example.pruebatecnica.domain.repository

import com.example.pruebatecnica.data.model.TransactionsDto

interface TransactionsRepository {
    suspend fun getRecentTransactions(): TransactionsDto
}