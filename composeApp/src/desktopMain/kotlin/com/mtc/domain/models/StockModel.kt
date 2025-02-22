package com.mtc.domain.models

import com.mtc.data.sourcemodels.RemoteResultStock

data class StockModel(
    var id: String = "",
    var stockId: String = "",
    var name: String = "",
    var image: String = "",
    var module: Map<String, Int> = mapOf(),
    var price: Int = 0,
    var onSeason: Boolean = false,
    var comments: String = "",
)

fun StockModel.toRemoteDomain() = RemoteResultStock(
    stockId = stockId,
    id = id,
    name = name,
    image = image,
    module = module,
    comments = comments,
    price = price,
    onSeason = onSeason,
)
