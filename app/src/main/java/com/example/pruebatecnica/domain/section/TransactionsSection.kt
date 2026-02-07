package com.example.pruebatecnica.domain.section

import com.example.pruebatecnica.domain.model.FeedItem
import com.example.pruebatecnica.domain.model.LoadingItem
import com.example.pruebatecnica.domain.model.TransactionBank
import com.example.pruebatecnica.domain.model.TransactionListItem
import com.example.pruebatecnica.domain.repository.TransactionsRepository

class TransactionsSection(
    private val repository: TransactionsRepository
) : DashboardSection {

    override val key = "transactions"
    override val order = 2

    override fun placeholders(): List<FeedItem> =
        listOf(LoadingItem(id = "ts_loading", sectionKey = key, height = 180))

    override suspend fun load(): List<FeedItem> {
        val dto = repository.getRecentTransactions()
        return listOf(
            TransactionListItem(
                id = "ts_list",
                sectionKey = key,
                items = dto.data.map { TransactionBank(it.desc, it.value, it.img) }
            )
        )
    }
}