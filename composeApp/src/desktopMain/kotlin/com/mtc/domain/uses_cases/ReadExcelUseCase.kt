package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

class ReadExcelUseCase(private val stockRepository: StockRepository) {
    operator fun invoke(): List<List<String>> {
        // Abre la ventana de selección de archivos
        val fileDialog = FileDialog(null as Frame?, "Seleccionar archivo de Excel", FileDialog.LOAD)
        fileDialog.mode = FileDialog.LOAD
        fileDialog.isVisible = true

        // Obtiene el archivo seleccionado
        val selectedFile = fileDialog.file
        val selectedDirectory = fileDialog.directory

        return if (selectedFile != null && selectedDirectory != null) {
            val file = File(selectedDirectory, selectedFile)
            // Verifica que el archivo tenga una extensión válida
            if (file.extension in listOf("xls", "xlsx")) {
                stockRepository.readExcelFile(file)
            } else {
                emptyList() // Retorna una lista vacía si el archivo no es válido
            }
        } else {
            emptyList() // Retorna una lista vacía si no se selecciona ningún archivo
        }
    }
}