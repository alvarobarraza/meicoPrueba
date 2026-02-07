package com.example.pruebatecnica.domain.model

sealed interface FeedItem {
    val id: String
    val sectionKey: String
}