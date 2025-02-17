package com.mtc.ui.screens.updatestock

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mtc.ui.screens.viewmodels.UpdateStockViewModel

@Composable
fun ShowAddFile(
    dropModifier: Modifier,
    vm: UpdateStockViewModel
) {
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
                onClick = { vm.readExcelFile() },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Abrir Excel")
            }
        }
    }
}
