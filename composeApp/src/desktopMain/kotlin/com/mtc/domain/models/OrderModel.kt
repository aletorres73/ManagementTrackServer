package com.mtc.domain.models

data class OrderModel(
    val id: Int,
    val clientId: String,
    val clientName: String,
    val userId: String,
    val userName: String,
    var comments: List<CommentModel>, // comentario y fecha
    val deliveryTime: String,
    val date: String,
    val orderDetail: MutableList<OrderDetailModel>,
    val isComplete: Boolean,
    val inProgress: Boolean,
    val isFinished: Boolean,
    val isPending: Boolean //agregar una variable el estado de la orden
)