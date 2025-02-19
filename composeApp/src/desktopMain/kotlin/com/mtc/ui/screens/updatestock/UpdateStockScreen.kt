package com.mtc.ui.screens.updatestock

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Scaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mtc.ui.common.LoadingIndicator
import com.mtc.ui.common.MainTopAppBar
import com.mtc.ui.common.Screen
import com.mtc.ui.screens.viewmodels.UpdateStockViewModel
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(ExperimentalMaterial3Api::class, KoinExperimentalAPI::class)
@Composable
fun UpdateStockScreen(
    vm: UpdateStockViewModel = koinViewModel(),
    onBack: () -> Unit = {}
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    // Estado para almacenar los datos del Excel
    val state by vm.state.collectAsState()
//    val excelData = remember { emptyList<List<String>>() }

    val dropModifier = Modifier
        .size(width = 450.dp, height = 450.dp)

    Screen {
        Scaffold(
            topBar = {
                MainTopAppBar(
                    title = "Actualizar Stock",
                    scrollBehavior = scrollBehavior,
                    onBack = onBack,
                    isNavigationOn = true,
                    modifier = Modifier.background(MaterialTheme.colorScheme.surface)
                )
            },
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                if (state.excelData.isNotEmpty()) {
                    LoadingIndicator(state.isLoading)
                    ShowDataTable(state.excelHeader, state.excelData)
                } else {
                    ShowAddFile(dropModifier, vm)
                }
            }
        }
    }
}


@Preview
@Composable
fun UpdateStockScreenPreview() {
    UpdateStockScreen()
}