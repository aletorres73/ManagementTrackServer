package com.mtc.ui.screens.updatestock

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mtc.ui.common.MainTopAppBar
import com.mtc.ui.common.Screen
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(ExperimentalMaterial3Api::class, KoinExperimentalAPI::class)
@Composable
fun UpdateStockScreen(
//    vm: UpdateStockViewModel = koinViewModel(),
    onBack: () -> Unit = {}
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    // Estado para almacenar los datos del Excel
//    val excelData = vm.excelData
    val excelData = remember { emptyList<List<String>>() }

    val dropModifier = Modifier
        .size(width = 450.dp, height = 450.dp)

    Screen {
        Scaffold(
            topBar = {
                MainTopAppBar(
                    title = "Actualizar Stock",
                    isNavigationOn = true,
                    scrollBehavior = scrollBehavior,
                    onBack = onBack
                )
            },
            /*            floatingActionButton = {
                            FloatingActionButton(onClick = {  }) {
                                Icon(Icons.Default.Add, contentDescription = "Abrir Excel")
                            }
                        }*/
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                if (excelData.isNotEmpty()) {
                    // Muestra los datos del Excel en una tabla
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(excelData) { row ->
                            Row(modifier = Modifier.fillMaxWidth()) {
                                row.forEach { cell ->
                                    Text(
                                        text = cell,
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Box(
                        modifier = dropModifier,
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            modifier = Modifier
                                .size(width = 400.dp, height = 400.dp)
                                .border(
                                    width = 0.5.dp,
                                    color = Color.LightGray,
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Agregue un archivo excel",
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            FloatingActionButton(
                                onClick = { },
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Abrir Excel")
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
fun UpdateStockScreenPreview() {
    UpdateStockScreen()
}