package com.mtc.ui.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun AlertDialogCommon(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
    onConfirmFullUpdate: () -> Unit,
    dialogTitle: String,
    dialogText: String,
    icon: ImageVector,
    confirmButtonText: String = "Aceptar",
    dismissButtonText: String = "Cancelar",
) {
    AlertDialog(
        icon = { Icon(icon, contentDescription = null) },
        title = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) { Text(text = dialogTitle) }
        },
        text = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) { Text(text = dialogText) }
        },
        onDismissRequest = { onDismissRequest() },
        confirmButton = {
            TextButton(
                onClick = { onConfirmation() },
                modifier = Modifier.padding(horizontal = 25.dp)
            ) {
                Text(confirmButtonText)
            }
        },
        dismissButton = {
            TextButton(
                onClick = { onConfirmFullUpdate() },
                modifier = Modifier.padding(horizontal = 25.dp)
            ) {
                Text(dismissButtonText)
            }
        }
    )
}