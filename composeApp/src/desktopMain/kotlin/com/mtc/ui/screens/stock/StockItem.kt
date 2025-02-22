package com.mtc.ui.screens.stock

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.sharp.Check
import androidx.compose.material.icons.sharp.Notifications
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mtc.domain.models.StockModel

@Composable
fun StockItem(
    stock: StockModel,
    onStockClick: () -> Unit,
    onSaveInput: (stock: StockModel) -> Unit
) {
    Column(
        modifier = Modifier
//            .clickable { /*onStockClick()*/ }
            .background(
                MaterialTheme.colorScheme.surfaceVariant,
                RoundedCornerShape(8.dp)
            ) // Fondo del ítem
            .padding(8.dp) // Espaciado interno
            .fillMaxWidth(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = stock.name,
            style = MaterialTheme.typography.titleMedium.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant // Color del texto
            ),
            maxLines = 1,
            modifier = Modifier.padding(vertical = 4.dp), // Espaciado vertical
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.Top
        ) {
            SetImageStock(image = stock.image)
            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Box(modifier = Modifier.weight(1.5f)) { GetStockModule(stock) }
                    Box(modifier = Modifier.weight(1f)) { GetTotalAmount(stock) }
                    Box(
                        modifier = Modifier.weight(0.3f),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        IconButton(onClick = { onStockClick() }) {
                            Icon(
                                imageVector = Icons.Default.ArrowForward,
                                contentDescription = null,
                            )
                        }
                    }
                }
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline, // Color del divisor
                    thickness = 1.dp
                )
                GetArticleComments(stock.comments) {
                    stock.comments = it
                    onSaveInput(stock)
                }
            }
        }
    }
}

@Composable
fun GetArticleComments(comments: String, onSaveInput: (String) -> Unit) {
    var inputComment by remember { mutableStateOf(comments) }
    var checkInput by remember { mutableStateOf(false) }
    Column {
        Text(
            text = "Comentarios sobre el artículo",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant // Color del texto
            )
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 4.dp) // Espaciado vertical
        ) {
            Icon(
                imageVector = Icons.Sharp.Notifications,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary, // Color del ícono
                modifier = Modifier.size(26.dp).padding(4.dp)
            )
            OutlinedTextField(
                value = inputComment,
                onValueChange = { inputComment = it },
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurface // Color del texto
                ),
                singleLine = true,
                label = { Text("Ingresar comentario") },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    disabledTextColor = MaterialTheme.colorScheme.onSurface,
                ),
                trailingIcon = {
                    checkInput = inputComment != comments
                    if (checkInput) {
                        IconButton(onClick = {
                            checkInput = false
                            onSaveInput(inputComment)
                        })
                        {
                            Icon(
                                imageVector = Icons.Sharp.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary, // Color del ícono
                                modifier = Modifier.size(26.dp).padding(4.dp)
                            )
                        }
                    }
                },
                keyboardActions = KeyboardActions(
                    onDone = { onSaveInput(inputComment) }
                )

            )
        }
    }
}

@Composable
fun GetTotalAmount(stock: StockModel) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Pares totales:",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant // Color del texto
                )
            )
            Text(
                text = stock.module.values.sum().toString(),
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurface // Color del texto
                )
            )
        }
    }
}

@Composable
fun GetStockModule(stock: StockModel) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Disposición de la curva",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant // Color del texto
            )
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            stock.module.forEach { (key, value) ->
                Text(
                    text = "$key:",
                    style = MaterialTheme.typography.titleSmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant // Color del texto
                    )
                )
                Text(
                    text = value.toString(),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface // Color del texto
                    )
                )
            }
        }
    }
}

@Preview
@Composable
fun StockItemPreview() {
    val stock = StockModel(
        id = "1",
        name = "Nombre de artículo",
        image = "",
        module = mapOf(
            "36" to 1,
            "37" to 2,
            "38" to 2,
            "39" to 2,
            "40" to 1,
        ),
        comments = "@comentarios",
    )
    StockItem(
        stock,
        onStockClick = { }
    ) {}
}
