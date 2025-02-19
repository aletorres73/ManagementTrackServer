import com.mtc.data.datasource.repository.StockRepository
import com.mtc.data.datasource.services.ExcelDataSource
import com.mtc.data.datasource.services.StockService
import com.mtc.domain.models.ExcelFileModel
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

    @Before
    fun setUp() {
        MockKAnnotations.init(this)
        repository = StockRepository(stockService, excelDataSource, "defaultStockId")
    }

    @Test
    fun testToListStringToDomain() {
        // Datos de prueba
        val inputList = listOf(
            "idStock1",
            "idArticle1",
            "article1",
            "color1",
            "toDispatch1",
            "inProcess1",
            "stock1",
            "price1",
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
        val expectedExcelModel = ExcelFileModel(
            idStock = "idStock1",
            idArticle = "idArticle1",
            article = "article1",
            color = "color1",
            toDispatch = "toDispatch1",
            inProcess = "inProcess1",
            stock = "stock1",
            price = "price1",
            moduleMap = mutableMapOf(
                "27" to "1",
                "28" to "1",
                "29" to "1",
                "30" to "1",
                "31" to "1",
                "32" to "1",
                "33" to "1",
                "34" to "1"
            ),
            imageLink = "imageLink1",
            onSeason = "onSeason1",
            isFirstArticle = "isFirstArticle1"
        )

        // Llamar a la función toDomain
        val result = repository.run {
            inputList.toDomain()
        }

        // Verificar los resultados
        assertEquals("idStock1", result.idStock)
        assertEquals("idArticle1", result.idArticle)
        assertEquals("article1", result.article)
        assertEquals("color1", result.color)
        assertEquals("toDispatch1", result.toDispatch)
        assertEquals("inProcess1", result.inProcess)
        assertEquals("stock1", result.stock)
        assertEquals("price1", result.price)
        assertEquals("imageLink1", result.imageLink)
        assertEquals("onSeason1", result.onSeason)
        assertEquals("isFirstArticle1", result.isFirstArticle)

        // Verificar moduleMap
        assertEquals(expectedExcelModel, result, message = "$result")
        println("Expected: $expectedExcelModel")
        println("Result: $result")
    }

    @Test
    fun testListToListString() {
        val inputList = (1..4).map {
            listOf(
                "idStock$it",
                "idArticle$it",
                "article$it",
                "color$it",
                "toDispatch$it",
                "inProcess$it",
                "stock$it",
                "price$it",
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
                "isFirstArticle$it"
            )
        }

        val result = repository.run {
            inputList.map { it.toDomain() }
        }
        result.forEach { println(it) }
    }
}