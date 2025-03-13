package com.mtc.ui.screens.stock

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.example.atypicaltracker.ui.screens.stock.SearchbarTopBar
import com.mtc.domain.entities.MenuOptions
import com.mtc.ui.common.LoadingIndicator
import com.mtc.ui.common.Screen
import com.mtc.ui.common.topappbar.MainTopAppBar
import com.mtc.ui.common.topappbar.MenuOptions
import com.mtc.ui.common.topappbar.SearchButton
import com.mtc.ui.screens.viewmodels.StockViewModel
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(ExperimentalMaterial3Api::class, KoinExperimentalAPI::class)
@Composable
fun StockScreen(
    vm: StockViewModel = koinViewModel(),
    onMenuItemClick: (MenuOptions) -> Unit
) {
    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }
    val query = vm.state.query
    val isSearchBarVisible = vm.state.isSearchBarVisible
    val focusRequester = remember { FocusRequester() }
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
    val state = vm.state

    LaunchedEffect(state.updatingStockModel) {
        if (!state.updatingStockModel && state.resultState.isNotEmpty())
            scope.launch {
                snackBarHostState.showSnackbar(
                    message = state.resultState,
                    duration = SnackbarDuration.Short
                )
                vm.onCleanResult()
            }
    }

    Screen {
        Scaffold(
            snackbarHost = { SnackbarHost(snackBarHostState) },
            topBar = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface), // Fondo del topBar
                    contentAlignment = Alignment.BottomCenter
                ) {
                    AnimatedVisibility(
                        visible = isSearchBarVisible,
                        enter = slideInHorizontally(initialOffsetX = { -it }) + fadeIn(),
                        exit = slideOutHorizontally(targetOffsetX = { -it }) + fadeOut()
                    ) {
                        SearchbarTopBar(
                            query = query,
                            onQueryChange = { newQuery ->
                                vm.saveQuery(newQuery)
                                vm.filterList(newQuery)
                            },
                            onCleanQuery = { vm.onCleanQuery() },
                            onClose = {
                                vm.onSaveSearchBarVisibility(false)
                                vm.onCleanQuery()
                                vm.getCompleteList()
                            },
                            focusRequester = focusRequester,
                            modifier = Modifier.background(MaterialTheme.colorScheme.surface) // Fondo del searchBar
                        )
                        LaunchedEffect(Unit) {
                            focusRequester.requestFocus()
                        }
                    }
                    AnimatedVisibility(
                        visible = !isSearchBarVisible,
                        enter = slideInHorizontally(initialOffsetX = { -it }) + fadeIn(),
                        exit = slideOutHorizontally(targetOffsetX = { -it }) + fadeOut()
                    ) {
                        MainTopAppBar(
                            title = "ATYPICAL: We walk Different",
                            scrollBehavior = scrollBehavior,
                            modifier = Modifier.background(MaterialTheme.colorScheme.surface),
                            onActions = {
                                LastUpdate(true, state.lastUpdateDate)
                                SearchButton(false) { vm.onSaveSearchBarVisibility(vm.isQueryEmpty()) }
                                MenuOptions(true) { onMenuItemClick(it) }

                            }
                        )
                    }
                }
            },
            modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        ) { padding ->
            val tabs = listOf("New Season", "Preview Season")
            LaunchedEffect(state.selectedTabIndex) {
                if (state.selectedTabIndex == 0)
                    vm.init(true)
                else
                    vm.init(false)
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(MaterialTheme.colorScheme.background), // Fondo de la pantalla
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TabRow(
                    selectedTabIndex = state.selectedTabIndex,
                    containerColor = MaterialTheme.colorScheme.surface, // Fondo del TabRow
                    contentColor = MaterialTheme.colorScheme.primary // Color del texto seleccionado
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = state.selectedTabIndex == index,
                            onClick = {
                                if (state.selectedTabIndex != index) {
                                    vm.setSelectedTabIndex(index)
                                    vm.cleanStockDetailList()
                                }
                            },
                            text = {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        color = if (state.selectedTabIndex == index) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        }
                                    )
                                )
                            },
                            modifier = Modifier.background(MaterialTheme.colorScheme.surface) // Fondo de las pestañas
                        )
                    }
                }
                LoadingIndicator(
                    enabled = state.loading,
                    text = "Cargando Datos...",
                    modifier = Modifier.fillMaxSize(),
                    circularBar = true
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp), // Espaciado horizontal
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "ARTICULOS",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = MaterialTheme.colorScheme.onSurface // Color del texto
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) // Fondo del título
                                .padding(horizontal = 16.dp, vertical = 8.dp) // Espaciado interno
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        when (state.selectedTabIndex) {
                            0 -> {
                                ShowSeason(
                                    state,
                                    callback = { id ->
                                        vm.onSaveSearchBarVisibility(!vm.isQueryEmpty())
                                        if (vm.saveStockId(id))
                                            vm.getStockDetail(id)
                                    },
                                    onSaveInput = { vm.onSaveInput(it) }
                                )
                            }

                            1 -> {
                                ShowSeason(state,
                                    callback = { id ->
                                        vm.onSaveSearchBarVisibility(!vm.isQueryEmpty())
                                        if (vm.saveStockId(id))
                                            vm.getStockDetail(id)
                                    },
                                    onSaveInput = { vm.onSaveInput(it) }
                                )
                            }
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "DETALLE ARTICULOS",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = MaterialTheme.colorScheme.onSurface // Color del texto
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) // Fondo del título
                                .padding(horizontal = 16.dp, vertical = 8.dp) // Espaciado interno
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        AnimatedVisibility(!state.loadingStockDetail) {
                            if (state.stock.isNotEmpty()) {
                                val firstId = state.stock.first().id
                                if (vm.checkStockId(firstId).not())
                                    vm.saveStockId(firstId)
                                GetStockDetailList(state)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LastUpdate(enable: Boolean, lastUpdateDate: String) {
    if (enable) {
        Text(
            "Ultima actualización de stock: $lastUpdateDate",
            style = MaterialTheme.typography.titleSmall
        )
    }
}
