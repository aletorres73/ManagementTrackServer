package com.mtc.ui.screens.orders

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mtc.ui.common.Screen
import com.mtc.ui.screens.viewmodels.OrdersViewModel
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(ExperimentalMaterial3Api::class, KoinExperimentalAPI::class)
@Composable
fun OrdersScreen(
    vm: OrdersViewModel = koinViewModel(),
    onBack: () -> Unit
) {
    val state by vm.state.collectAsState()
    val event by vm.event.collectAsState()

    var data by remember { mutableStateOf(state.orders) }
    var selectedOrder by remember { mutableStateOf(state.orders.firstOrNull()) }

    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.orders) {
        if (state.orders.isNotEmpty()) {
            selectedOrder = state.orders.first()
            data = state.orders
        }
    }
    LaunchedEffect(event) {
        when (event) {
            is OrdersViewModel.UiEvent.OrderUpdated -> {
                scope.launch {
                    snackBarHostState.showSnackbar(event.message)
                }
            }

            is OrdersViewModel.UiEvent.Error -> {
                scope.launch {
                    snackBarHostState.showSnackbar(event.message)
                }
            }

            OrdersViewModel.UiEvent.Idle -> {}
        }
        vm.cleanEvent()
    }

    Screen {
        Scaffold(
            snackbarHost = { SnackbarHost(snackBarHostState) },
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "Atypical Tracker: Pedidos",
                            style = MaterialTheme.typography.titleMedium
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    },
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp, vertical = 16.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(0.5f)
                    ) {
                        var searchText by remember { mutableStateOf("") }
                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                            value = searchText,
                            onValueChange = {
                                searchText = it
                                data = state.orders.filter { order ->
                                    order.clientName.contains(searchText, ignoreCase = true) ||
                                            order.id.toString()
                                                .contains(searchText, ignoreCase = true)

                                }
                            },
                            label = {
                                Text(
                                    "Ingrese Cliente / Vendedor",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            singleLine = true,
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search"
                                )
                            }
                        )
                        LazyColumn {
                            itemsIndexed(data) { index, order ->
                                OrderCard(order) { selectedOrder = order }
                                if (index == data.lastIndex && state.hasMore && !state.updatingData) {
                                    LaunchedEffect(Unit) {
                                        vm.loadNextPage()
                                    }
                                }
                            }
                        }
                    }

                    AnimatedVisibility(
                        modifier = Modifier.weight(0.5f),
                        visible = true,
                        enter = slideInHorizontally(initialOffsetX = { it }),
                        exit = slideOutHorizontally(targetOffsetX = { it })
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(8.dp)
                                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                                .padding(8.dp)
                        ) {
                            selectedOrder?.let {
                                OrderDetailCard(it) { orderUpdated ->
                                    vm.updateOrder(orderUpdated)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun OrdersScreenPreview() {
    OrdersScreen { }
}