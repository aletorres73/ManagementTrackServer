package com.mtc.ui.screens.updatestock

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.material.Scaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import com.mtc.ui.common.MainTopAppBar
import com.mtc.ui.common.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateStockScreen(
    onBack: () -> Unit = {}
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    Screen {
        Scaffold(
            topBar = {
                MainTopAppBar(
                    title = "Actualizar Stock",
                    isNavigationOn = true,
                    scrollBehavior = scrollBehavior,
                    onBack = { onBack() }
                )
            }
        ) {

        }
    }
}

@Preview
@Composable
fun UpdateStockScreenPreview() {
    UpdateStockScreen()
}