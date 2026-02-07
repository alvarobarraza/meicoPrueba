package com.example.pruebatecnica.domain.section

import com.example.pruebatecnica.domain.model.FeedItem
import com.example.pruebatecnica.domain.model.LoadingItem
import com.example.pruebatecnica.domain.model.PromoBank
import com.example.pruebatecnica.domain.model.PromoCarouselItem
import com.example.pruebatecnica.domain.repository.PromoBankRepository

class PromoSection(
    private val repository: PromoBankRepository
) : DashboardSection {

    override val key = "promo"
    override val order = 1

    override fun placeholders(): List<FeedItem> =
        listOf(LoadingItem(id = "promo_loading", sectionKey = key, height = 140))

    override suspend fun load(): List<FeedItem> {
        return runCatching {
            val promos = repository.getPromoBankData().map { PromoBank(it.promoId, it.imageUrl, it.action) }
            listOf(
                PromoCarouselItem(
                    id = "promo_carousel",
                    sectionKey = key,
                    promos = promos
                )
            )
        }.getOrElse {
            emptyList()
        }
    }

}