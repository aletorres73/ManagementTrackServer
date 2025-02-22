import com.mtc.data.datasource.repository.StockRepository
import com.mtc.data.datasource.services.ExcelDataSource
import com.mtc.data.datasource.services.StockService
import com.mtc.data.sourcemodels.RemoteResultStockDetail
import io.mockk.MockKAnnotations
import io.mockk.impl.annotations.RelaxedMockK
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

class StockRepositoryTest {

    @RelaxedMockK
    private lateinit var stockService: StockService

    @RelaxedMockK
    private lateinit var excelDataSource: ExcelDataSource

    private lateinit var repository: StockRepository
    private lateinit var inputList: List<List<String>>
    private var isFirstArticle = false

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        repository = StockRepository(stockService, excelDataSource, "defaultStockId")
        inputList = (1..10).map {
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
                "0", // Valores para moduleMap
                "imageLink$it",
                "onSeason$it",
                "$isFirstArticle"
            )
        }
    }

    @Test
    fun testToListStringToDomain() {
        // Datos de prueba
        val input = listOf(
            "idStock1",
            "idArticle1",
            "article1",
            "color1",
            "1",
            "2",
            "3",
            "100",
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
            "0", // Valores para moduleMap
            "imageLink1",
            "onSeason1",
            "isFirstArticle1"
        )
        val expectedExcelModel = RemoteResultStockDetail(
            idStock = "idStock1",
            id = "idArticle1",
            color = "color1",
            notDispatched = 1,
            production = 2,
            stock = 3,
            image = "imageLink1",
        )

        // Llamar a la función toDomain
        val result = repository.run {
            input.toDomainStockDetail()
        }

        // Verificar moduleMap
        assertEquals(expectedExcelModel, result, message = "$result")
        println("Expected: $expectedExcelModel")
        println("Result: $result")
    }

    @Test
    fun testListToListStringStock() {
        val result = repository.run {
            inputList.map { it.toDomainStockDetail() }
        }
        result.forEach { println(it) }
    }

    @Test
    fun testListToListStringArticles() {
        val result = repository.run {
            inputList.map { it.toDomainArticles() }
        }
        result.forEach { println(it) }
    }
}