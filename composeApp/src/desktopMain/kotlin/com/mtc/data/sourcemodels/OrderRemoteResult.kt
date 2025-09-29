package com.mtc.data.sourcemodels

import com.mtc.domain.models.CommentModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OrderRemoteResult(
    @SerialName("ID")
    var id: Int = 0,
    @SerialName("ID CLIENTE")
    var clientId: String = "",
    @SerialName("NOMBRE CLIENTE")
    var clientName: String = "",
    @SerialName("COMENTARIOS")
    var comments: List<CommentModel> = listOf(),
    @SerialName("PLAZO DE ENTREGA")
    var deliveryTime: String = "",
    @SerialName("FECHA")
    var date: String = "",
    @SerialName("ARTICULOS")
    var orderDetail: MutableList<OrderDetailRemoteResult> = mutableListOf(),
    @SerialName("COMPLETADO")
    var isComplete: Boolean = false,
    @SerialName("EN PROCESO")
    var inProgress: Boolean = false,
    @SerialName("FINALIZADO")
    var isFinished: Boolean = false,
    @SerialName("PENDIENTE")
    var isPending: Boolean = true,
    @SerialName("ID USUARIO")
    var userId: String = "",
    @SerialName("NOMBRE USUARIO")
    var userName: String = ""
)
