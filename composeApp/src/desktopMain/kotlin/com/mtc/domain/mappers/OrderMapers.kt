package com.mtc.domain.mappers

import com.mtc.data.sourcemodels.OrderDetailRemoteResult
import com.mtc.data.sourcemodels.OrderRemoteResult
import com.mtc.domain.models.OrderDetailModel
import com.mtc.domain.models.OrderModel

fun OrderDetailModel.toOrderDetailRemoteResult() = OrderDetailRemoteResult(
    id = id,
    article = article,
    quantity = quantity,
    color = color,
    modules = modules
)

fun OrderDetailRemoteResult.toOrderDetailModel() = OrderDetailModel(
    id = id,
    article = article,
    modules = modules,
    color = color,
    quantity = quantity
)

fun OrderModel.toOrderRemoteResult() = OrderRemoteResult(
    id = id,
    clientId = clientId,
    clientName = clientName,
    comments = comments,
    deliveryTime = deliveryTime,
    date = date,
    orderDetail = orderDetail.map { it.toOrderDetailRemoteResult() }.toMutableList(),
    isComplete = isComplete,
    inProgress = inProgress,
    isFinished = isFinished,
    isPending = isPending,
    userId = userId,
    userName = userName
)

fun OrderRemoteResult.toOrderModel() = OrderModel(
    id = id,
    clientId = clientId,
    clientName = clientName,
    comments = comments,
    deliveryTime = deliveryTime,
    date = date,
    orderDetail = orderDetail.map { it.toOrderDetailModel() }.toMutableList(),
    isComplete = isComplete,
    inProgress = inProgress,
    isFinished = isFinished,
    isPending = isPending,
    userId = userId,
    userName = userName
)
