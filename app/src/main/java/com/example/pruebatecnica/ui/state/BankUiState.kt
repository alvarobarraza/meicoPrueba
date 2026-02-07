package com.example.pruebatecnica.ui.state

import com.example.pruebatecnica.domain.model.FeedItem
import com.example.pruebatecnica.domain.model.LoadingItem

data class BankUiState(
    val orderedSectionKeys: List<String> = emptyList(),
    val sectionItems: Map<String, List<FeedItem>> = emptyMap(),
) {
    val feed: List<FeedItem> get() = orderedSectionKeys.flatMap { sectionItems[it].orEmpty() }

    val totalSections: Int get() = orderedSectionKeys.size
    val loadedSections: Int get() = orderedSectionKeys.count { key ->
        val items = sectionItems[key].orEmpty()
        items.isNotEmpty() && items.none { it is LoadingItem }
    }

    val isAllLoaded: Boolean get() = totalSections > 0 && loadedSections == totalSections
    val isPartial: Boolean get() = loadedSections in 1 until totalSections
}