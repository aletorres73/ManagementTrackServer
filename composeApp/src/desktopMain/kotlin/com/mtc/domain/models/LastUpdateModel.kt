package com.mtc.domain.models

import com.mtc.data.sourcemodels.LastUpdateRemoteResult

data class LastUpdateModel(
    val lastUpdateModel: String
)

fun LastUpdateModel.toRemoteDomain() = LastUpdateRemoteResult(
    lastUpdateModel = lastUpdateModel
)