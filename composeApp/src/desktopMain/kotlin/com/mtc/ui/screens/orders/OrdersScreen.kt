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
import androidx.compose.foundation.lazy.items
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
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mtc.domain.models.OrderDetailModel
import com.mtc.domain.models.OrderModel
import com.mtc.ui.common.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(onBack: () -> Unit) {


    val orderList = (1..10).map { order ->
        OrderModel(
            id = order,
            clientId = "C$order",
            clientName = "Client $order",
            userId = "U01",
            comments = emptyList(),
            deliveryTime = "",
            date = "24/09/2025",
            orderDetail = (1..3).map {
                OrderDetailModel(
                    id = "$it",
                    article = "Article $it",
                    modules = it,
                    color = "Color $it",
                )
            }.toMutableList(),
            isComplete = false,
            inProgress = false,
            isFinished = false,
            isPending = true
        )
    }

    var selectedOrder by remember { mutableStateOf<OrderModel?>(orderList.first()) }

    Screen {
        Scaffold(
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
                        var data by remember { mutableStateOf(orderList) }
                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                            value = searchText,
                            onValueChange = {
                                searchText = it
                                data = orderList.filter { order ->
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
                            items(data) { order ->
                                OrderCard(order) { selectedOrder = order }
                            }
                        }
                    }

                    AnimatedVisibility(
                        modifier = Modifier.weight(0.5f),
                        visible = true,
                        enter = slideInHorizontally(initialOffsetX = { it }),
                        exit = slideOutHorizontally(targetOffsetX = { it })
                    ) {
//                        selectedOrder?.let { order ->
                            Column(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .padding(8.dp)
                                    .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                                    .padding(8.dp)
                            ) {
                                OrderDetailCard(selectedOrder!!)
                            }
                        }
//                    }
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