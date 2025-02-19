package com.mtc.ui.common.topappbar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable

@Composable
fun MenuButton(onMenuIconClick: () -> Unit) {
    IconButton(onClick = { onMenuIconClick() }) {
        Icon(
            imageVector = Icons.Default.Menu,
            contentDescription = null,
        )
    }
}
