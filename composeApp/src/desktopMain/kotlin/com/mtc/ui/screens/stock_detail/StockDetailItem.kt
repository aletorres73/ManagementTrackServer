package com.mtc.ui.screens.stock_detail

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Text
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mtc.domain.models.StockDetail
import com.mtc.ui.screens.stock.SetImageStock


@Composable
fun StockDetailItem(stockDetail: StockDetail) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(6.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        SetImageStock(image = stockDetail.image)
        Column {
            SetInfoDetailStock(stockDetail)
        }
    }
}

@Composable
fun SetInfoDetailStock(detail: StockDetail) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SetTextInfoDetailStock("ID:", detail.idStock)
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
        SetTextInfoDetailStock("Estado de Stock")
        SetLightTraffic(detail.stock)
    }
}

@Composable
fun SetLightTraffic(stockDetail: Int) {
    when (stockDetail) {
        in 0..5 -> {
            IconLightTraffic(redColor = true)
        }

        in 5..10 -> {
            IconLightTraffic(yellowColor = true)
        }

        else -> {
            IconLightTraffic(greenColor = true)
        }
    }
}

@Composable
fun IconLightTraffic(
    yellowColor: Boolean = false,
    greenColor: Boolean = false,
    redColor: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        TrafficLightCircle(color = Color.Red, isOn = redColor)
        TrafficLightCircle(color = Color.Yellow, isOn = yellowColor)
        TrafficLightCircle(color = Color.Green, isOn = greenColor)
    }
}

@Composable
fun TrafficLightCircle(color: Color, isOn: Boolean) {
    Box(
        modifier = Modifier
            .size(25.dp)
            .background(
                color = if (isOn) color else Color.Transparent,
                shape = CircleShape
            )
            .border(
                width = 1.dp,
                color = Color.Black,
                shape = CircleShape
            )
    )
}


@Composable
fun SetTextInfoDetailStock(key: String, value: String = "") {
    Row(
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