package com.mtc.ui.screens.stock_detail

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mtc.domain.models.StockDetail
import com.mtc.ui.screens.stock.SetImageStock


@Composable
fun StockDetailItem(stockDetail: StockDetail) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant, // Fondo del ítem
                shape = RoundedCornerShape(8.dp) // Bordes redondeados
            )
            .padding(12.dp), // Espaciado interno
//            .clickable { /* Acción al hacer clic */ },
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
        HorizontalDivider(
            color = MaterialTheme.colorScheme.outline, // Color del divisor
            thickness = 1.dp
        )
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
fun SetTextInfoDetailStock(label: String, value: String = "") {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant // Color del texto
            )
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurface // Color del texto
            )
        )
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
                color = MaterialTheme.colorScheme.outline, // Color del borde
                shape = CircleShape
            )
    )
}