package com.example.pruebatecnica.ui.render

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pruebatecnica.domain.model.FeedItem
import com.example.pruebatecnica.domain.model.LoadingItem

class LoadingRenderer : FeedItemRenderer {
    override fun canRender(item: FeedItem) = item is LoadingItem

    @Composable
    override fun Render(item: FeedItem) {
        val loading = item as LoadingItem
        Card(modifier = Modifier.fillMaxWidth()) {
            Box(
                Modifier
                    .height(loading.height.dp)
                    .padding(16.dp)
            ) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
        }
    }
}