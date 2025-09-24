package com.mtc.ui.common.topappbar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mtc.domain.entities.MenuOptions

@Composable
fun MenuOptions(
    isDropdownMenuOn: Boolean,
    onMenuItemClick: (MenuOptions) -> Unit
) {
    var isMenuExpanded by remember { mutableStateOf(false) }

    if (isDropdownMenuOn) {
        MenuButton { isMenuExpanded = !isMenuExpanded }
        DropdownMenu(
            expanded = isMenuExpanded,
            onDismissRequest = { isMenuExpanded = false },
        ) {
            DropdownMenuItem(
                modifier = Modifier.width(240.dp),
                onClick = {
                    onMenuItemClick(MenuOptions.UpdateStock)
                    isMenuExpanded = false
                },
                text = {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(imageVector = Icons.Default.Build, contentDescription = null)
                        Text("Sincronizar Stock")
                    }
                })
            DropdownMenuItem(
                modifier = Modifier.width(240.dp),
                onClick = {
                    onMenuItemClick(MenuOptions.OrderStock)
                    isMenuExpanded = false
                },
                text = {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.List,
                            contentDescription = null
                        )
                        Text("Pedidos")
                    }
                })
        }
    }
}
