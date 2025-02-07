package com.mtc.ui.screens.stock_detail

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mtc.data.models.StockDetail
import com.mtc.ui.screens.stock.SetImageStock


@Composable
fun StockDetailItem(stockDetail: StockDetail) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        SetImageStock(image = stockDetail.image)
        Column(

        ) {
            SetInfoDetailStock(stockDetail)
        }
    }
}

@Composable
fun SetInfoDetailStock(detail: StockDetail) {
    Column {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SetTextInfoDetailStock("ID:", detail.id)
            SetTextInfoDetailStock("Color:", detail.color)
        }
        HorizontalDivider(color = Color.Black, thickness = 1.dp)
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SetTextInfoDetailStock("Producción:", detail.production.toString())
            SetTextInfoDetailStock("Stock:", detail.stock.toString())
            SetTextInfoDetailStock("A despachar:", detail.notDispatched.toString())
        }
        SetTextInfoDetailStock("Semáforo de Stock")
    }
}

@Composable
fun SetTextInfoDetailStock(key: String, value: String = "") {
    Row(
//        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(text = key, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Text(text = value, fontSize = 14.sp)
    }
}

@Preview
@Composable
fun StockDetailItemPreview() {
    val stockDetailList = StockDetail(
        id = "A10",
        idStock = "S189",
        color = "rojo",
        production = 5,
        stock = 10,
        notDispatched = 3,
        image = ""
    )
    StockDetailItem(stockDetail = stockDetailList)
}