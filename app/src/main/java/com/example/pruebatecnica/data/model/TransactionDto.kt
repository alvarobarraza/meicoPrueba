package com.example.pruebatecnica.data.model

data class TransactionsDto(
    val data: List<TransactionDto>
)
data class TransactionDto(
    val desc: String,
    val value: Double,
    val img: String
)
