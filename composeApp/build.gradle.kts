import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    jvm("desktop")

    sourceSets {
        val desktopMain by getting

        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtime.compose)

            implementation(libs.gitlive.firebase.firestore)
            implementation(libs.koin.core)
            implementation(project.dependencies.platform(libs.koin.bom))
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.kotlinx.serilization.json)
            implementation(libs.androidx.navigation.compose)
//            implementation(libs.material.icons.extended) generan un error en la durante la ejecución
            implementation(libs.coil.network.ktor)
            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor)
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.contentnegotiation)
        }
        desktopMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.kotlinx.coroutines.swing)
            implementation(libs.ktor.client.cio)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.apache.poi)
            implementation(libs.apache.poi.ooxml)
            implementation(libs.kotlin.test.junit)
            implementation(libs.kotlin.test)
            implementation(libs.junit)
            implementation(libs.mockito)
            implementation(libs.mockk)
        }
    }
}

compose.desktop {
    application {
        mainClass = "com.mtc.MainKt"

        nativeDistributions {
            windows {
                includeAllModules = true
            }
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "AtypicalServer"
            packageVersion = "1.0.1"
        }
    }
}
