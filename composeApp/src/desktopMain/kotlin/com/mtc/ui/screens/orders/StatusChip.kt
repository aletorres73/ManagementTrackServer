package com.mtc.ui.screens.orders

import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun StatusChip(text: String, isActive: Boolean, onClick: () -> Unit) {
    AssistChip(
        onClick = { onClick() },
        label = { Text(text) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (isActive) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f) else Color.Transparent,
            labelColor = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
    )
}
