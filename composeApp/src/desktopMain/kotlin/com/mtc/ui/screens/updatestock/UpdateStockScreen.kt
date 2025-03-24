package com.mtc.ui.screens.updatestock

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Scaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mtc.ui.common.LoadingIndicator
import com.mtc.ui.common.Screen
import com.mtc.ui.common.topappbar.MainTopAppBar
import com.mtc.ui.common.topappbar.UpdateDataButton
import com.mtc.ui.screens.viewmodels.UpdateStockViewModel
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(ExperimentalMaterial3Api::class, KoinExperimentalAPI::class)
@Composable
fun UpdateStockScreen(
    vm: UpdateStockViewModel = koinViewModel(),
    onBack: () -> Unit = {}
) {
    var isUpdatePressed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    val state by vm.state.collectAsState()
    val dropModifier = Modifier
        .size(width = 450.dp, height = 450.dp)

    LaunchedEffect(state.isUpdateFinished) {
        if (state.isUpdateFinished) {
            scope.launch {
                snackBarHostState.showSnackbar(
                    message = state.updatingState,
                    duration = SnackbarDuration.Short
                )
            }
        }
    }

    Screen {
        Scaffold(
            snackbarHost = { SnackbarHost(snackBarHostState) },
            topBar = {
                MainTopAppBar(
                    title = "Actualizar Stock",
                    scrollBehavior = scrollBehavior,
                    onBack = {
                        if (state.isUpdating) {
                            scope.launch {
                                snackBarHostState.showSnackbar(
                                    message = "Espere a que termine el proceso de actualización...",
                                    duration = SnackbarDuration.Short
                                )
                            }
                        } else
                            onBack()
                    },
                    isNavigationOn = true,
                    modifier = Modifier.background(MaterialTheme.colorScheme.surface),
                    onActions = {
                        UpdateDataButton(
                            enabled = !state.isUpdating
                        ) {
                            if (state.excelData.isEmpty())
                                scope.launch {
                                    snackBarHostState.showSnackbar(
                                        message = "No hay datos para actualizar",
                                        duration = SnackbarDuration.Short
                                    )
                                }
                            else
                                isUpdatePressed = true
                        }
                    }
                )
            },
        ) { paddingValues ->
            LoadingIndicator(
                text = if (state.isUpdating) "Actualizando ${state.updatingState} en la nube ..." else "Cargando Archivo Excel...",
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                enabled = state.isLoading || state.isUpdating,
                progressBar = state.isUpdating,
                circularBar = state.isLoading,
                totalItems = state.excelData.size,
                currentProgress = state.currentProgress
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                if (state.excelData.isNotEmpty()) {
                    if (!state.isLoading && !state.isUpdating) {
                        ShowDataTable(state.excelHeader, state.excelData)
                    }
                } else {
                    if (!state.isLoading)
                        ShowAddFile(dropModifier, vm)
                }
                UpdateDataDialog(
                    enable = isUpdatePressed,
                    onConfirmStockUpdate = {
                        isUpdatePressed = false
                        vm.updateStockByExcelFile()
                    },
                    onConfirmFullUpdate = {
                        isUpdatePressed = false
                        vm.updateArticlesAndStockByExcelFile()
                    },
                    onDismissRequest = { isUpdatePressed = false },
                    confirmButtonText = "Stock",
                    dismissButtonText = "Completa"
                )
            }
        }
    }
}