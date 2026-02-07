package com.example.pruebatecnica.domain.model

data class PromoCarouselItem(
    override val id: String,
    override val sectionKey: String,
    val promos: List<PromoBank>
) : FeedItem
