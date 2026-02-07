package com.example.pruebatecnica.domain.section

import com.example.pruebatecnica.domain.model.FeedItem

interface DashboardSection {
    val key: String
    val order: Int

    fun placeholders(): List<FeedItem>

    suspend fun load(): List<FeedItem>
}