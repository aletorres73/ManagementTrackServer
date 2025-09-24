package com.mtc.ui.screens.orders

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mtc.domain.entities.OrderStatus
import com.mtc.domain.models.CommentModel
import com.mtc.domain.models.OrderDetailModel
import com.mtc.domain.models.OrderModel
import com.mtc.ui.common.Screen
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(onBack: () -> Unit) {

//    var isOrderClicked by remember { mutableStateOf(false) }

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
                    }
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
                    LazyColumn(
                        modifier = Modifier.weight(0.5f)
                    ) {
                        items(orderList) { order ->
                            OrderCard(order) { selectedOrder = order }
                        }
                    }

                    AnimatedVisibility(
                        modifier = Modifier.weight(0.5f),
                        visible = true,
                        enter = slideInHorizontally(initialOffsetX = { it }),
                        exit = slideOutHorizontally(targetOffsetX = { it })
                    ) {
                        selectedOrder?.let { order ->
                            Column(
                                modifier = Modifier
//                                    .width(350.dp) // 👈 ancho fijo del panel derecho
                                    .fillMaxHeight()
                                    .border(1.dp, Color.Black, RoundedCornerShape(8.dp))
                                    .padding(8.dp)
                            ) {
                                OrderDetailCard(order)
                            }
                        }
                    }
                }
            }
        }
    }

}

@Composable
fun OrderDetailCard(order: OrderModel) {
    val comments = remember { mutableStateListOf(*order.comments.toTypedArray()) }
    var newComment by remember { mutableStateOf("") }


    // 🔹 Cabecera
    Text(
        text = "Detalle de pedido",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )

    Text(
        text = "Cliente: ${order.clientName}",
        style = MaterialTheme.typography.titleMedium
    )

    // 🔹 Estado del pedido
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StatusChip(OrderStatus.Pending.state, order.isPending)
        StatusChip(OrderStatus.InProgress.state, order.inProgress)
        StatusChip(OrderStatus.Completed.state, order.isFinished)
    }

    HorizontalDivider(color = Color.Black)

    // 🔹 Información general
    Text(text = "Fecha: ${order.date}", style = MaterialTheme.typography.bodyMedium)


    // 🔹 Detalle de artículos
    Text(text = "Artículos:", style = MaterialTheme.typography.titleSmall)
    order.orderDetail.forEach { detail ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 3.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp, horizontal = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = detail.article, style = MaterialTheme.typography.titleMedium)
                VerticalDivider(color = Color.Black, modifier = Modifier.height(15.dp))
                Text(
                    text = "Color: ${detail.color}",
                    style = MaterialTheme.typography.bodyMedium
                )
                VerticalDivider(color = Color.Black, modifier = Modifier.height(15.dp))
                Text(
                    text = "Módulos: ${detail.modules}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }

    HorizontalDivider(color = Color.Black)

    // 🔹 Comentarios
    Text(text = "Comentarios:", style = MaterialTheme.typography.titleSmall)
    if (comments.isEmpty()) {
        Text(
            "Sin comentarios aún",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
    } else {
        comments.forEach { comment ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("• ${comment.text}", style = MaterialTheme.typography.bodyMedium)
                Text(" - ${comment.date}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }

    // 🔹 Caja para agregar nuevo comentario
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = newComment,
            onValueChange = { newComment = it },
            placeholder = { Text("Escribe un comentario...") },
            singleLine = true,
        )
        IconButton(
            onClick = {
                val formatDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    .format(Date())
                if (newComment.isNotBlank()) {
                    comments.add(CommentModel(newComment, formatDate))
                    newComment = ""
//                    onAddComments(comments)
                }
            }
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "Enviar comentario"
            )
        }
    }

}

@Composable
fun StatusChip(text: String, isActive: Boolean) {
    AssistChip(
        onClick = {},
        label = { Text(text) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (isActive) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f) else Color.Transparent,
            labelColor = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
    )
}


@Preview
@Composable
fun OrdersScreenPreview() {
    OrdersScreen { }
}