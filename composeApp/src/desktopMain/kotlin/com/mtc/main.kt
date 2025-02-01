package com.mtc

import android.app.Application
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import com.google.firebase.FirebasePlatform
import com.mtc.domain.di.initKoin
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.FirebaseOptions
import dev.gitlive.firebase.initialize
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = application {
    // Initialize Koin first
    initKoin()

    // Use runBlocking to ensure Firebase initialization completes before proceeding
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

    Window(
        onCloseRequest = ::exitApplication,
        title = "ManagementTrackServer",
        state = WindowState(
            size = DpSize(1200.dp, 780.dp),
            position = WindowPosition(Alignment.CenterStart)
        )
    ) {
        App()
    }
}