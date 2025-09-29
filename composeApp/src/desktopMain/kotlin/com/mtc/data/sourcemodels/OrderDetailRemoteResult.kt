package com.mtc.data.sourcemodels

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class OrderDetailRemoteResult(
    @SerialName("ID_ARTICULO")
    var id: String = "",
    @SerialName("ARTICULO")
    var article: String = "",
    @SerialName("CANTIDAD")
    var quantity: Int = 0,
    @SerialName("COLOR")
    var color: String = "",
    @SerialName("MODULOS")
    var modules: Int = 0
)
