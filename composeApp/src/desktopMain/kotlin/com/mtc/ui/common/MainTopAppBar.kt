package com.mtc.ui.common


import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mtc.domain.entities.MenuOptions

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopAppBar(
    title: String = String(),
    scrollBehavior: TopAppBarScrollBehavior,
    onBack: () -> Unit = {},
    isNavigationOn: Boolean = false,
    isDropdownMenuOn: Boolean = false,
    onSearchIconClick: () -> Unit = {},
    onSignOutUser: () -> Unit = {},
    onMenuItemClick: (MenuOptions) -> Unit = {},
    modifier: Modifier = Modifier
) {
    TopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = title,
                fontSize = 18.sp
            )
        },
        scrollBehavior = scrollBehavior,
        actions = {
            SearchButton(isNavigationOn, onSearchIconClick)
            MenuOptions(isDropdownMenuOn, onMenuItemClick)
        },
        navigationIcon = {
            NavigationButton(isNavigationOn, onBack)
        }
    )
}

@Composable
private fun MenuOptions(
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
        }
    }
}

@Composable
private fun NavigationButton(isNavigationOn: Boolean, onBack: () -> Unit) {
    if (isNavigationOn) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
            )
        }
    }
}

@Composable
private fun SearchButton(isNavigationOn: Boolean, onSearchIconClick: () -> Unit) {
    if (!isNavigationOn) {
        IconButton(onClick = onSearchIconClick) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
            )
        }
    }
}

@Composable
private fun MenuButton(onMenuIconClick: () -> Unit) {
    IconButton(onClick = { onMenuIconClick() }) {
        Icon(
            imageVector = Icons.Default.Menu,
            contentDescription = null,
        )
    }
}

@Preview
@Composable
fun DropdownMenuStatePreview() {
    DropdownMenuItem(
        modifier = Modifier.width(240.dp),
        onClick = {
        },
        text = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(imageVector = Icons.Default.Build, contentDescription = null)
                Text("Sincronizar Stock")
            }
        })
}