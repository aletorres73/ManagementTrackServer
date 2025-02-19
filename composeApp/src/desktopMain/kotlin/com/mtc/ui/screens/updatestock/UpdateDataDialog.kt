package com.mtc.ui.screens.updatestock

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.runtime.Composable
import com.mtc.ui.common.AlertDialogCommon

@Composable
fun UpdateDataDialog(
    onConfirm: () -> Unit,
    onDismissRequest: () -> Unit = {},
    enable: Boolean,
) {
    if (enable)
        AlertDialogCommon(
            onDismissRequest = onDismissRequest,
            onConfirmation = onConfirm,
            dialogTitle = "Sincronizar base de datos",
            dialogText = "¿Desea actualizar la nube de firestore?",
            icon = Icons.Default.Build
        )
}
