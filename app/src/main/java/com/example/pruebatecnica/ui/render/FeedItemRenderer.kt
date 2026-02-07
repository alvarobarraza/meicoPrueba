package com.example.pruebatecnica.ui.render

import androidx.compose.runtime.Composable
import com.example.pruebatecnica.domain.model.FeedItem

interface FeedItemRenderer {
    fun canRender(item: FeedItem): Boolean

    @Composable
    fun Render(item: FeedItem)
}