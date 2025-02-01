package com.mtc.data.remote

import com.google.firebase.firestore.PropertyName
import com.mtc.data.model.StockDetail

data class RemoteResultStockDetail(
    @get:PropertyName("ID")
    @set:PropertyName("ID")
    var id: String = "",
    @get: PropertyName("ID STOCK")
    @set: PropertyName("ID STOCK")
    var idStock: String = "",
    @get: PropertyName("COLOR")
    @set: PropertyName("COLOR")
    var color: String = "",
    @get: PropertyName("PROCESO")
    @set: PropertyName("PROCESO")
    var production: Int = 0,
    @get: PropertyName("STOCK ACTUALIZADO")
    @set: PropertyName("STOCK ACTUALIZADO")
    var stock: Int = 0,
    @get: PropertyName("IMAGEN")
    @set: PropertyName("IMAGEN")
    var image: String = "",
    @get: PropertyName("POR DESPACHAR")
    @set: PropertyName("POR DESPACHAR")
    var notDispatched: Int = 0,
)

fun RemoteResultStockDetail.toStockDetailModel() = StockDetail(
    id = id,
    idStock = idStock,
    color = color,
    production = production,
    stock = stock,
    image = image,
    notDispatched = notDispatched,
)
