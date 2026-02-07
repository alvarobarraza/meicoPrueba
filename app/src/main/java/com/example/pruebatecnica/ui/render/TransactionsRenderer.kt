package com.example.pruebatecnica.ui.render

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pruebatecnica.domain.model.FeedItem
import com.example.pruebatecnica.domain.model.TransactionBank
import com.example.pruebatecnica.domain.model.TransactionListItem

class TransactionsRenderer : FeedItemRenderer {
    override fun canRender(item: FeedItem) = item is TransactionListItem

    @Composable
    override fun Render(item: FeedItem) {
        val tx = item as TransactionListItem

        Column {
            Spacer(Modifier.height(12.dp))
            Text(tx.title, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            tx.items.forEachIndexed { idx, t ->
                TransactionCard(t)
                Spacer(Modifier.height(10.dp))
            }
        }

    }
}

@Composable
private fun TransactionCard(tx: TransactionBank) {
    val shape = RoundedCornerShape(22.dp)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color.Gray.copy(0.30f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Bubble + Image
            val bubbleBg = Color(0xFFEAF1FF)

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(bubbleBg),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = tx.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(Modifier.width(12.dp))

            // Title + subtitle (left)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tx.desc,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF0B1220),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "sab 7 feb",
                    fontSize = 13.sp,
                    color = Color(0xFF7A879A),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(10.dp))

            // Amount + category (right)
            Column(horizontalAlignment = Alignment.End) {
                val amountColor = if (tx.value >= 0) Color(0xFF2F61FF) else Color(0xFF0B1220)

                Text(
                    text = formatMoney(tx.value),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = amountColor
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "App",
                    fontSize = 12.sp,
                    color = Color(0xFF7A879A),
                    letterSpacing = 0.6.sp
                )
            }
        }
    }
}

private fun formatMoney(value: Double): String {
    val abs = kotlin.math.abs(value)
    val formatted = String.format("%,.2f", abs)
    return if (value >= 0) "+$$formatted" else "-$$formatted"
}