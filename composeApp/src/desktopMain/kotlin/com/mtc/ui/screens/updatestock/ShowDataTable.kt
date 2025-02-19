package com.mtc.ui.screens.updatestock

import androidx.compose.foundation.HorizontalScrollbar
import androidx.compose.foundation.ScrollbarStyle
import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ShowDataTable(header: List<String>, data: List<List<String>>) {
    /*val header = excelData[0] // Suponiendo que la primera fila es la cabecera
    val data = excelData.drop(1) // El resto de los datos*/
    val horizontalScrollState = rememberScrollState() // Estado de scroll horizontal
    val lazyListState = rememberLazyListState() // Estado de scroll vertical
    val cellSize = DpSize(100.dp, 65.dp) // Tamaño fijo de las celdas

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Contenedor scrolleable horizontalmente
        Column(
            modifier = Modifier
                .fillMaxSize()
                .horizontalScroll(horizontalScrollState) // Scroll horizontal para toda la tabla
        ) {
            // Cabecera fija
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer) // Fondo del encabezado
            ) {
                header.forEach { cell ->
                    Box(
                        modifier = Modifier
                            .size(cellSize) // Ancho fijo para las celdas del encabezado
                            .padding(8.dp)
                    ) {
                        Text(
                            text = cell,
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = MaterialTheme.colorScheme.onPrimaryContainer, // Color del texto
                                fontSize = 12.sp
                            ),
                            modifier = Modifier.align(Alignment.CenterStart) // Alineación del texto
                        )
                    }
                }
            }

            // Contenido scrolleable verticalmente
            LazyColumn(
                state = lazyListState, // Estado de scroll vertical
                modifier = Modifier.fillMaxSize()
            ) {
                itemsIndexed(data) { index, row ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (index % 2 == 0) MaterialTheme.colorScheme.surface
                                else MaterialTheme.colorScheme.surfaceVariant // Fondo alterno
                            )
                            .padding(vertical = 4.dp) // Espaciado vertical entre filas
                    ) {
                        row.forEach { cell ->
                            Box(
                                modifier = Modifier
                                    .size(cellSize) // Ancho fijo para las celdas del contenido
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = cell,
                                    modifier = Modifier
                                        .clipToBounds(), // Oculta el contenido que excede el tamaño
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurface // Color del texto
                                    ),
                                    maxLines = 1, // Muestra solo una línea
                                    overflow = TextOverflow.Ellipsis // Agrega "..." si el texto es demasiado largo
                                )
                            }
                        }
                    }
                }
            }
        }

        // Barra de scroll horizontal
        HorizontalScrollbar(
            adapter = rememberScrollbarAdapter(scrollState = horizontalScrollState),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            style = ScrollbarStyle(
                minimalHeight = 16.dp,
                thickness = 8.dp,
                shape = RoundedCornerShape(4.dp),
                hoverDurationMillis = 300,
                unhoverColor = MaterialTheme.colorScheme.outline,
                hoverColor = MaterialTheme.colorScheme.primary
            )
        )

        // Barra de scroll vertical
        VerticalScrollbar(
            adapter = rememberScrollbarAdapter(scrollState = lazyListState),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight(),
            style = ScrollbarStyle(
                minimalHeight = 16.dp,
                thickness = 8.dp,
                shape = RoundedCornerShape(4.dp),
                hoverDurationMillis = 300,
                unhoverColor = MaterialTheme.colorScheme.outline,
                hoverColor = MaterialTheme.colorScheme.primary
            )
        )
    }
}