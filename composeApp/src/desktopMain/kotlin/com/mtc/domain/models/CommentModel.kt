package com.mtc.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class CommentModel(
    var text: String = "",
    var date: String = ""
)
