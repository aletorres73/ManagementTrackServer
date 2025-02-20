package com.mtc.data.sourcemodels

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RemoteResultExcelModel(
    @SerialName("ID STOCK")
    val idStock: String,
    @SerialName("ID")
    val idArticle: String,
    @SerialName("ARTICULO")
    val article: String,
    @SerialName("COLOR")
    val color: String,
    @SerialName("POR DESPACHAR")
    val toDispatch: String,
    @SerialName("PROCESO")
    val inProcess: String,
    @SerialName("STOCK ACTUALIZADO")
    val stock: String,
    @SerialName("PRECIO")
    val price: String,
    @SerialName("CURVA")
    val moduleMap: Map<String, Int>,
    @SerialName("IMAGEN")
    val imageLink: String,
    @SerialName("TEMPORADA ACTUAL")
    val onSeason: String,
    @SerialName("PRINCIPAL")
    val isFirstArticle: String,
)