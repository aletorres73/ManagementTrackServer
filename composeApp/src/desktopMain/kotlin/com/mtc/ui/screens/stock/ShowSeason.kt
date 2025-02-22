package com.mtc.ui.screens.stock

import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mtc.domain.models.StockModel
import com.mtc.ui.screens.viewmodels.StockViewModel

@Composable
fun ShowSeason(
    state: StockViewModel.UiState,
    callback: (id: String) -> Unit,
    onSaveInput: (StockModel) -> Unit
) {
    val stateList = rememberLazyListState()
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = stateList,
            modifier = Modifier.padding(horizontal = 18.dp),
            contentPadding = PaddingValues(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.Start
        ) {
            items(state.stock, key = { it.id }) {
                Box(
                    contentAlignment = Alignment.CenterStart
                ) {
                    StockItem(
                        stock = it,
                        onStockClick = { callback(it.id) },
                        onSaveInput = { onSaveInput(it) }
                    )
                }
            }
        }
        VerticalScrollbar(
            modifier = Modifier.align(Alignment.CenterEnd).fillMaxHeight(),
            adapter = rememberScrollbarAdapter(stateList)
        )
    }
}