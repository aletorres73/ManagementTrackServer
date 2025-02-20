package com.mtc.data.sourcemodels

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
