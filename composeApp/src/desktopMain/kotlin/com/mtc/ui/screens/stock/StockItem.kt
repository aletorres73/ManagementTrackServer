package com.mtc.ui.screens.stock

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.Notifications
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mtc.domain.models.StockModel

@Composable
fun StockItem(stock: StockModel, onStockClick: () -> Unit) {
    Column(
        modifier = Modifier.clickable { onStockClick() },
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        Text(
            text = stock.name,
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1,
            modifier = Modifier.padding(1.dp),
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.Top
        ) {
            SetImageStock(image = stock.image)
            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
//                    horizontalArrangement = Arrangement.SpaceAround,
                ) {
                    Box(modifier = Modifier.weight(1.5f)) { GetStockModule(stock) }
                    Box(modifier = Modifier.weight(1f)) { GetTotalAmount(stock) }
                }
                HorizontalDivider()
                GetArticleComments(stock)
            }
        }
        HorizontalDivider()
    }
}

@Preview
@Composable
fun StockItemPreview() {
    val stock = StockModel(
        id = "1",
        name = "Nombre de artículo",
        image = "",
        module = mapOf(
            "36" to 1,
            "37" to 2,
            "38" to 2,
            "39" to 2,
            "40" to 1,
        ),
        comments = "@comentarios",
    )
    StockItem(stock) {}
}

@Composable
fun GetArticleComments(stock: StockModel) {
    Column {
        Text(text = "Comentarios sobre el artículo", style = MaterialTheme.typography.titleSmall)
        if (stock.comments.isNotEmpty())
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Sharp.Notifications,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(26.dp).padding(4.dp)
                )
                Text(text = stock.comments)
            }
    }
}

@Composable
fun GetTotalAmount(stock: StockModel) {
    Column {
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Pares totales:", style = MaterialTheme.typography.titleSmall)
            Text(text = stock.module.values.sum().toString())
        }
    }
}

@Composable
fun GetStockModule(stock: StockModel) {
    Column {
        Text(text = "Disposición de la curva", style = MaterialTheme.typography.titleSmall)
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            stock.module.forEach { (key, value) ->
                Text(text = "$key:", style = MaterialTheme.typography.titleSmall)
                Text(text = value.toString())
            }
        }
    }
}
