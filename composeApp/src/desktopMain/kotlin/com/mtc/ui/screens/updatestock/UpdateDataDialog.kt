package com.mtc.ui.screens.updatestock

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.runtime.Composable
import com.mtc.ui.common.AlertDialogCommon

@Composable
fun UpdateDataDialog(
    onConfirmStockUpdate: () -> Unit,
    onConfirmFullUpdate: () -> Unit,
    onDismissRequest: () -> Unit = {},
    enable: Boolean,
    confirmButtonText: String,
    dismissButtonText: String
) {
    if (enable)
        AlertDialogCommon(
            onDismissRequest = onDismissRequest,
            onConfirmFullUpdate = onConfirmFullUpdate,
            onConfirmation = onConfirmStockUpdate,
            confirmButtonText = confirmButtonText,
            dismissButtonText = dismissButtonText,
            dialogTitle = "Sincronizar base de datos",
            dialogText = "¿Desea actualizar la nube de firestore completa o solo el stock?",
            icon = Icons.Default.Build
        )
}
