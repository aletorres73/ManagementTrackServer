package com.mtc.data.remote_models

import com.mtc.domain.models.StockDetail
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RemoteResultStockDetail(
    @SerialName("ID")
    var id: String = "",
    @SerialName("ID STOCK")
    var idStock: String = "",
    @SerialName("COLOR")
    var color: String = "",
    @SerialName("PROCESO")
    var production: Int = 0,
    @SerialName("STOCK ACTUALIZADO")
    var stock: Int = 0,
    @SerialName("IMAGEN")
    var image: String = "",
    @SerialName("POR DESPACHAR")
    var notDispatched: Int = 0,
)

fun RemoteResultStockDetail.toStockDetailModel() = StockDetail(
    id = id,
    idStock = idStock,
    color = color,
    production = production,
    stock = stock,
    image = image,
    notDispatched = notDispatched,
)
