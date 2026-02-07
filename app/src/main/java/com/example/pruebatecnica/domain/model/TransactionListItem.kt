package com.example.pruebatecnica.domain.model

data class TransactionListItem(
    override val id: String,
    override val sectionKey: String,
    val title: String = "Ultimas Transacciones",
    val items: List<TransactionBank>
): FeedItem
