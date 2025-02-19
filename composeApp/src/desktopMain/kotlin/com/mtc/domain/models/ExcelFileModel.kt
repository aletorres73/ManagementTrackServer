package com.mtc.domain.models

data class ExcelFileModel(
    val idStock: String,
    val idArticle: String,
    val article: String,
    val color: String,
    val toDispatch: String,
    val inProcess: String,
    val stock: String,
    val price: String,
    val moduleMap: Map<String, String>,
    val imageLink: String,
    val onSeason: String,
    val isFirstArticle: String,
)