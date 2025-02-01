package com.mtc.ui.screens.stock

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mtc.data.model.StockModel

@Composable
fun StockItem(stock: StockModel, onStockClick: () -> Unit) {
    Column(
        modifier = Modifier.clickable(onClick = onStockClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        SetImageStock(image = stock.image)
        Text(
            text = stock.name,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            modifier = Modifier.padding(1.dp),
        )
        Text(
            text = "$${stock.price}",
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            modifier = Modifier.padding(1.dp),
        )
        Spacer(modifier = Modifier.size(6.dp))
    }
}
