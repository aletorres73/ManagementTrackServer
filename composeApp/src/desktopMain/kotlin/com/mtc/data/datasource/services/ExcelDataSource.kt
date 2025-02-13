package com.mtc.data.datasource.services

import org.apache.poi.ss.usermodel.WorkbookFactory
import java.io.File

class ExcelDataSource {
    fun readExcelFile(file: File): List<List<String>> {
        val data = mutableListOf<List<String>>()
        WorkbookFactory.create(file).use { workbook ->
            val sheet = workbook.getSheetAt(0) // Lee la primera hoja
            for (row in sheet) {
                val rowData = mutableListOf<String>()
                for (cell in row) {
                    rowData.add(cell.toString())
                }
                data.add(rowData)
            }
        }
        return data
    }
}