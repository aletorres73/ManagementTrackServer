package com.mtc.data.datasource.services

import org.apache.poi.openxml4j.exceptions.NotOfficeXmlFileException
import org.apache.poi.poifs.filesystem.NotOLE2FileException
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.WorkbookFactory
import java.io.File
import java.io.IOException

class ExcelDataSource {
    fun readExcelFile(file: File): List<List<String>> {
        val data = mutableListOf<List<String>>()
        try {
            if (!file.exists()) {
                throw IllegalArgumentException("El archivo no existe: ${file.absolutePath}")
            }
            if (file.extension !in listOf("xls", "xlsx")) {
                throw IllegalArgumentException("El archivo no es un archivo de Excel válido.")
            }

            WorkbookFactory.create(file).use { workbook ->
                val sheet = workbook.getSheet("SincronizarStock")
                    ?: throw IllegalStateException("La hoja 'SincronizarStock' no existe en el archivo.")
                for (row in sheet) {
                    val rowData = mutableListOf<String>()
                    for (cell in row) {
                        when (cell.cellType) {
                            CellType.STRING -> rowData.add(cell.stringCellValue)
                            CellType.NUMERIC -> rowData.add(
                                cell.numericCellValue.toInt().toString()
                            )

                            CellType.BOOLEAN -> rowData.add(cell.booleanCellValue.toString())
//                            CellType.FORMULA -> rowData.add(cell.cellFormula)
                            CellType.FORMULA -> {
                                try {
                                    rowData.add(cell.stringCellValue)
                                } catch (e: Exception) {
                                    rowData.add(cell.numericCellValue.toInt().toString())
                                }
                            }

                            else -> rowData.add("")
                        }
                    }
                    data.add(rowData)
                }
            }
        } catch (e: NotOLE2FileException) {
            println("Error: El archivo no es un archivo OLE2 válido (.xls).")
        } catch (e: NotOfficeXmlFileException) {
            println("Error: El archivo no es un archivo OOXML válido (.xlsx).")
        } catch (e: IOException) {
            println("Error de E/S: ${e.message}")
        } catch (e: Exception) {
            println("Error inesperado: ${e.message}")
        }
        return data
    }
}