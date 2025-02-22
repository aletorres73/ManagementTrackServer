package com.mtc.data.sourcemodels

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RemoteResultStock(
    @SerialName("ID")
    var id: String = "",
    @SerialName("ID STOCK")
    var stockId: String = "",
    @SerialName("ARTICULO")
    var name: String = "",
    @SerialName("IMAGEN")
    var image: String = "",
    @SerialName("CURVA")
    var module: Map<String, Int> = mapOf(),
    @SerialName("PRECIO")
    var price: Int = 0,
    @SerialName("TEMPORADA ACTUAL")
    var onSeason: Boolean = false,
    @SerialName("COMENTARIOS")
    var comments: String = "",
)