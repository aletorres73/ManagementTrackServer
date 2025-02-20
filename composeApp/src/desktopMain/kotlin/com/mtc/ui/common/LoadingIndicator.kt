package com.mtc.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.LinearProgressIndicator
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoadingIndicator(
    enabled: Boolean = false,
    text: String = "",
    modifier: Modifier = Modifier,
    progressBar: Boolean = false,
    circularBar: Boolean = false,
    totalItems: Int = 0, // Tamaño de la lista (rango total)
    currentProgress: Int = 0, // Progreso actual (cuántos elementos se han procesado)
) {
    if (enabled) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                if (circularBar) {
                    CircularProgressIndicator() // Indicador circular por defecto
                }
                if (progressBar) {
                    // Barra de progreso lineal con rango
                    LinearProgressIndicator(
                        progress = if (totalItems > 0) currentProgress.toFloat() / totalItems else 0f,
                        modifier = Modifier.fillMaxWidth(0.8f)
                    )
                    // Calcula el porcentaje de progreso
                    val progressPercentage = if (totalItems > 0) {
                        (currentProgress.toFloat() / totalItems) * 100
                    } else {
                        0f
                    }
                    // Muestra el progreso en porcentaje
                    Text(
                        text = "%.0f%%".format(progressPercentage), // Formato de un decimal
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }
    }
}