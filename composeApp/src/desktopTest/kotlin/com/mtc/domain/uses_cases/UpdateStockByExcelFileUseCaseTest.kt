package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository
import io.mockk.MockKAnnotations
import io.mockk.impl.annotations.RelaxedMockK
import org.junit.Before
import org.junit.Test


class UpdateStockByExcelFileUseCaseTest {
    @RelaxedMockK
    private lateinit var repository: StockRepository

    private lateinit var useCase: UpdateStockByExcelFileUseCase
    private lateinit var inputList: List<List<String>>
    private var isFirstArticle = false

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        useCase = UpdateStockByExcelFileUseCase(repository)
        inputList = (1..6).map {
            isFirstArticle = !isFirstArticle
            listOf(
                "idStock$it",
                "idArticle$it",
                "article$it",
                "color$it",
                "$it",
                "$it",
                "$it",
                "${it * 10}",
                "1",
                "1",
                "1",
                "1",
                "1",
                "1",
                "1",
                "1",
                "0",
                "0",
                "0",
                "0",
                "0",
                "0",
                "0",
                "0",
                "0",
                "0",
                "0",
                "imageLink$it",
                "onSeason$it",
                "$isFirstArticle"
            )
        }
    }

    @Test
    fun testUpdateStockByExcelFile() {
        inputList.forEach { data ->
            useCase.run {
                if (data.isArticle())
                    println(data)
            }
        }
    }

}