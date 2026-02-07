package com.example.pruebatecnica.ui.render

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.pruebatecnica.domain.model.FeedItem
import com.example.pruebatecnica.domain.model.PromoCarouselItem

class PromoCarouselRenderer : FeedItemRenderer {
    override fun canRender(item: FeedItem) = item is PromoCarouselItem

    @Composable
    override fun Render(item: FeedItem) {
        val promo = item as PromoCarouselItem

        Column(Modifier.fillMaxWidth()) {
            Spacer(Modifier.height(12.dp))
            Text("Promociones", fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(promo.promos, key = { it.promoId }) { p ->
                    Card(modifier = Modifier.height(200.dp)) {
                        AsyncImage(
                            model = p.imageUrl,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }
    }
}