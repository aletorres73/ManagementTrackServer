package com.mtc.ui.screens.stock

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.example.atypicaltracker.ui.screens.stock.SearchbarTopBar
import com.mtc.ui.common.LoadingIndicator
import com.mtc.ui.common.MainTopAppBar
import com.mtc.ui.common.Screen
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(ExperimentalMaterial3Api::class, KoinExperimentalAPI::class)
@Composable
fun StockScreen(
    onStockClick: (String) -> Unit = {},
    vm: StockViewModel = koinViewModel()
) {
    val query = vm.state.query
    val isSearchBarVisible = vm.state.isSearchBarVisible
    val focusRequester = remember { FocusRequester() }

    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    var showDialog by remember { mutableStateOf(false) }

    Screen {
        Scaffold(
            topBar = {
                Box(
                    modifier = Modifier.wrapContentWidth(),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    AnimatedVisibility(
                        visible = isSearchBarVisible /*&& !vm.isQueryEmpty()*/,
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
                            focusRequester = focusRequester
                        )
                        LaunchedEffect(Unit) {
                            focusRequester.requestFocus()
                        }
                    }
                    AnimatedVisibility(
                        visible = !isSearchBarVisible /*|| vm.isQueryEmpty()*/,
                        enter = slideInHorizontally(initialOffsetX = { -it }) + fadeIn(),
                        exit = slideOutHorizontally(targetOffsetX = { -it }) + fadeOut()
                    ) {
                        MainTopAppBar(
                            title = "ATYPICAL: We walk Different",
                            scrollBehavior = scrollBehavior,
                            onSearchIconClick = {
                                vm.onSaveSearchBarVisibility(vm.isQueryEmpty())
                            },
                            onSignOutUser = { showDialog = true }
                        )
                    }
                }
            },
            modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        ) { padding ->
            val state = vm.state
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
            ) {
                TabRow(selectedTabIndex = state.selectedTabIndex) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = state.selectedTabIndex == index,
                            onClick = { vm.setSelectedTabIndex(index) },
                            text = { Text(text = title) },
                        )
                    }
                }
                when (state.selectedTabIndex) {
                    0 -> {
                        ShowSeason(state) { name, id ->
                            vm.onSaveSearchBarVisibility(!vm.isQueryEmpty())
                            onStockClick(name)
                            vm.saveStockId(id)
                        }
                    }

                    1 -> {
                        ShowSeason(state) { name, id ->
                            vm.onSaveSearchBarVisibility(!vm.isQueryEmpty())
                            onStockClick(name)
                            vm.saveStockId(id)
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun ShowSeason(
    state: StockViewModel.UiState,
    callback: (name: String, id: String) -> Unit
) {
    LoadingIndicator(enabled = state.loading)
    /*
        LazyVerticalGrid(
            columns = GridCells.Adaptive(120.dp),
            contentPadding = PaddingValues(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            items(state.stock, key = { it.id }) {
                StockItem(
                    stock = it,
                    onStockClick = { callback(it.name, it.id) }
                )
            }
        }
    */
    LazyColumn(
        modifier = Modifier.fillMaxHeight().padding(horizontal = 18.dp),
        contentPadding = PaddingValues(4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.Start
    ) {
        items(state.stock, key = { it.id }) {
            Box(
                modifier = Modifier.width(580.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                StockItem(
                    stock = it,
                    onStockClick = { callback(it.name, it.id) }
                )
            }
        }
    }
}