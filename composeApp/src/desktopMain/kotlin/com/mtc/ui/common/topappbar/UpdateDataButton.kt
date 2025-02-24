package com.mtc.ui.common.topappbar

import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Done
import androidx.compose.runtime.Composable

@Composable
fun UpdateDataButton(enabled: Boolean, onSave: () -> Unit) {
    IconButton(onClick = { onSave() }, enabled = enabled) {
        Icon(
            imageVector = Icons.Outlined.Done,
            contentDescription = null,
        )
    }
}