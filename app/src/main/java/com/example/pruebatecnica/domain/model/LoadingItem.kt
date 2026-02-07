package com.example.pruebatecnica.domain.model

data class LoadingItem(
    override val id: String,
    override val sectionKey: String,
    val height: Int
): FeedItem
