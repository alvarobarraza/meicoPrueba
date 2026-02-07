package com.example.pruebatecnica.domain.section

import com.example.pruebatecnica.domain.model.BalanceItem
import com.example.pruebatecnica.domain.model.FeedItem
import com.example.pruebatecnica.domain.model.LoadingItem
import com.example.pruebatecnica.domain.repository.CoreBankRepository

class BalanceSection(
    private val repository: CoreBankRepository
) : DashboardSection {

    override val key = "balance"
    override val order = 0

    override fun placeholders(): List<FeedItem> =
        listOf(LoadingItem(id = "balance_loading", sectionKey = key, height = 110))

    override suspend fun load(): List<FeedItem> {
        val dto = repository.getCoreBankData()
        return listOf(
            BalanceItem(
                id = "balance_card",
                sectionKey = key,
                accountId = dto.accountId,
                amount = dto.amount,
                status = dto.status
            )
        )
    }

}