package com.mtc.ui.screens.orders

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mtc.domain.models.OrderModel

@Composable
fun OrderCard(order: OrderModel, onClickListener: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.elevatedCardElevation(),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier
                .clickable { onClickListener() }
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val modifierRow = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
            val horizontal = Arrangement.spacedBy(50.dp)
            Row(
                modifier = modifierRow,
                horizontalArrangement = horizontal
            ) {
                InfoText(text = "Pedido:", value = order.id.toString())
                InfoText(text = "Fecha:", value = order.date)
            }
            HorizontalDivider()
            Row(
                modifier = modifierRow,
                horizontalArrangement = horizontal
            )
            {
                InfoText(text = "Cliente:", value = order.clientName)
                InfoText(text = "Vendedor:", value = order.userName)
            }
        }
        HorizontalDivider()
    }
}