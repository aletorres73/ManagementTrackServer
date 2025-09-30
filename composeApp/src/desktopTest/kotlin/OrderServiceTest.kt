import android.app.Application
import com.google.firebase.FirebasePlatform
import com.mtc.data.datasource.services.OrderService
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.FirebaseOptions
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.initialize
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test

class OrderServiceTest {
    private lateinit var service: OrderService
    private lateinit var db: FirebaseFirestore
    private lateinit var userIdList: List<String>

    @Before
    fun setUp() {
        runBlocking {
            launch(Dispatchers.IO) {
                try {
                    FirebasePlatform.initializeFirebasePlatform(
                        object : FirebasePlatform() {
                            val storage = mutableMapOf<String, String>()
                            override fun clear(key: String) {
                                storage.remove(key)
                            }

                            override fun log(msg: String) = println(msg)

                            override fun retrieve(key: String) = storage[key]

                            override fun store(key: String, value: String) = storage.set(key, value)
                        }
                    )
                    val firebaseOptions = FirebaseOptions(
                        projectId = "atypicaltracker",
                        apiKey = System.getenv("FIREBASE_API_KEY") ?: "",
                        applicationId = "1:540434784039:web:4bc9b94875b8a7bd27d302"
                    )
                    Firebase.initialize(Application(), firebaseOptions)
                } catch (e: Exception) {
                    // Log the exception properly
                    System.err.println("Firebase initialization failed: ${e.message}")
                    e.printStackTrace()
                }
            }
        }
        db = Firebase.firestore
        service = OrderService(db)
        userIdList = listOf("U1", "U2", "U3")
    }

    @Test
    fun testGetUserName() = runBlocking {
        userIdList.forEach { userId ->
            val result = service.getUserName(userId)
            println(result)
        }
    }

    @Test
    fun testGetAllOrders() = runBlocking {
        val filters = listOf("PENDIENTE", "EN PROCESO", "FINALIZADO")
        filters.forEach { filter ->
            val result = service.getAllOrders(10, filter, true)
            println(result)
        }
    }
}
