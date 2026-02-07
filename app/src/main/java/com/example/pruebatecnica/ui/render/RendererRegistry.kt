package com.example.pruebatecnica.ui.render

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.pruebatecnica.domain.model.FeedItem

class RendererRegistry(
    private val renderers: List<FeedItemRenderer>
) {
    @Composable
    fun RenderItem(item: FeedItem) {
        val renderer = renderers.firstOrNull { it.canRender(item) }
        if (renderer != null) renderer.Render(item)
        else UnknownRenderer(item)
    }
}

@Composable
private fun UnknownRenderer(item: FeedItem) {
    Text("No se puede pintar: ${item::class.simpleName}")
}