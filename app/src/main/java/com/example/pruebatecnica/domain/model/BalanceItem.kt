package com.example.pruebatecnica.domain.model

data class BalanceItem (
    override val id: String,
    override val sectionKey: String,
    val accountId: String,
    val amount: Double,
    val status: String
) : FeedItem