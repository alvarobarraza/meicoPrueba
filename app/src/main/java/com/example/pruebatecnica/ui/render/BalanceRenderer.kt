package com.example.pruebatecnica.ui.render

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pruebatecnica.domain.model.BalanceItem
import com.example.pruebatecnica.domain.model.FeedItem

class BalanceRenderer : FeedItemRenderer {
    override fun canRender(item: FeedItem) = item is BalanceItem

    @Composable
    override fun Render(item: FeedItem) {
        val balance = item as BalanceItem

        val cardShape = RoundedCornerShape(18.dp)

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = cardShape,
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color.Gray.copy(0.30f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(18.dp)
            ) {
                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(end = 120.dp)
                ) {
                    Text(
                        text = "BALANCE TOTAL",
                        fontSize = 12.sp,
                        letterSpacing = 1.sp,
                        color = Color(0xFF7A879A),
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        text = "$ ${balance.amount}",
                        fontSize = 38.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0B1220),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(Modifier.height(22.dp))

                    Text(
                        text = "Id: ${balance.accountId}",
                        fontSize = 14.sp,
                        color = Color(0xFF0B1220),
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 2.sp
                    )
                }

                BrandChip(
                    modifier = Modifier.align(Alignment.TopEnd)
                )

            }
        }

    }
}

@Composable
private fun BrandChip(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = Color(0xFF2F61FF),
        border = BorderStroke(1.dp, Color(0xFF2F61FF)),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Text(
            text = "Visa".uppercase(),
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            fontSize = 12.sp,
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.sp
        )
    }
}