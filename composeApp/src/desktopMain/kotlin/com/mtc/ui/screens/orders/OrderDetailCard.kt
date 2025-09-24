package com.mtc.ui.screens.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
import com.mtc.domain.models.OrderModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
    Spacer(Modifier.height(8.dp))
    Text(text = "Fecha: ${order.date}", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(8.dp))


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
