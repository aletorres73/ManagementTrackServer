package com.mtc.data.sourcemodels

import com.mtc.domain.models.LastUpdateModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class LastUpdateRemoteResult(
    @SerialName("ULTIMA ACTUALIZACION")
    val lastUpdateModel: String = ""
)

fun LastUpdateRemoteResult.toDomain() = LastUpdateModel(
    lastUpdateModel = lastUpdateModel
)