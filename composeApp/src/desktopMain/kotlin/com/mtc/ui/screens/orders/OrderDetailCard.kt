package com.mtc.ui.screens.orders

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mtc.domain.entities.OrderStatus
import com.mtc.domain.models.CommentModel
import com.mtc.domain.models.OrderModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun OrderDetailCard(order: OrderModel, onUpdateOrder: (OrderModel) -> Unit) {
    var comments by remember { mutableStateOf(order.comments.toMutableList()) }
    var newComment by remember { mutableStateOf("") }
    var orderUpdated by remember { mutableStateOf(order) }

    LaunchedEffect(order) {
        orderUpdated = order
        comments = order.comments.toMutableList()
    }

    // 🔹 Cabecera
    Text(
        text = "Detalle de pedido",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )
    Spacer(Modifier.height(8.dp))
    Text(
        text = "Cliente: ${order.clientName}",
        style = MaterialTheme.typography.titleMedium
    )

    // 🔹 Estado del pedido
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        StatusChip(OrderStatus.Pending.state, orderUpdated.isPending) {
            orderUpdated = setStatus(OrderStatus.Pending, orderUpdated)
        }
        StatusChip(OrderStatus.InProgress.state, orderUpdated.inProgress) {
            orderUpdated = setStatus(OrderStatus.InProgress, orderUpdated)
        }
        StatusChip(OrderStatus.Completed.state, orderUpdated.isFinished) {
            orderUpdated = setStatus(OrderStatus.Completed, orderUpdated)
        }
    }
    Spacer(Modifier.height(8.dp))
    HorizontalDivider(color = Color.Black)

    // 🔹 Información general
    Spacer(Modifier.height(8.dp))
    Text(text = "Fecha de carga: ${order.date}", style = MaterialTheme.typography.titleMedium)
    Text(text = "Pedido ID: ${order.id}", style = MaterialTheme.typography.titleMedium)

    Spacer(Modifier.height(8.dp))

    // 🔹 Detalle de artículos en formato tabla
    Spacer(Modifier.height(8.dp))
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
    ) {
        // Encabezados
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(vertical = 6.dp, horizontal = 8.dp)
        ) {
            Text("Artículo", Modifier.weight(1f), style = MaterialTheme.typography.labelLarge)
            Text("Color", Modifier.weight(1f), style = MaterialTheme.typography.labelLarge)
            Text(
                "Módulos",
                Modifier.weight(1f),
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center
            )
            Text(
                "Pares",
                Modifier.weight(1f),
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center
            )
        }

        // Filas
        orderUpdated.orderDetail.forEach { detail ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp, horizontal = 8.dp)
            ) {
                Text(
                    detail.article,
                    Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(detail.color, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                Text(
                    detail.modules.toString(),
                    Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center

                )
                Text(
                    detail.quantity.toString(),
                    Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
            Divider()
        }
    }

    // 🔹 Comentarios
    Spacer(Modifier.height(8.dp))
    Text(text = "Comentarios:", style = MaterialTheme.typography.titleSmall)
    Spacer(Modifier.height(8.dp))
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
    Spacer(Modifier.height(12.dp))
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
                }
            }
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "Enviar comentario"
            )
        }
    }

    // 🔹 Cálculo de cambios
    val hasStatusChanged = orderUpdated != order
    val hasCommentsChanged = comments.toList() != order.comments
    val hasChanges = hasStatusChanged || hasCommentsChanged

    Spacer(Modifier.height(16.dp))
    Button(
        onClick = {
            orderUpdated.comments = comments.toList()
            println("orderUpdated: $orderUpdated")
            println("comments: $comments")
            onUpdateOrder(orderUpdated)
        },
        enabled = hasChanges
    ) {
        Text("Actualizar orden")
    }

}

fun setStatus(orderStatus: OrderStatus, order: OrderModel): OrderModel {
    return when (orderStatus) {
        OrderStatus.Completed -> {
            order.copy(isFinished = true, isPending = false, inProgress = false)
        }

        OrderStatus.Pending -> {
            order.copy(isPending = true, isFinished = false, inProgress = false)
        }

        OrderStatus.InProgress -> {
            order.copy(inProgress = true, isPending = false, isFinished = false)
        }
    }
}
