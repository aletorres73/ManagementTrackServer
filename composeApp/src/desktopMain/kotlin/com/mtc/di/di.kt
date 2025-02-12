package com.mtc.di

import com.mtc.data.datasource.repository.StockRepository
import com.mtc.data.datasource.services.StockService
import com.mtc.domain.uses_cases.CheckStockIdUseCase
import com.mtc.domain.uses_cases.GetStockDetailUseCase
import com.mtc.domain.uses_cases.GetStockUseCase
import com.mtc.domain.uses_cases.SaveStockIdUseCase
import com.mtc.ui.screens.viewmodels.StockViewModel
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.firestore
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

// Módulo para la capa de datos (data)
val dataModule = module {
    // Configuración de Firebase
    single<FirebaseFirestore> { Firebase.firestore }

    // Servicios
    factory { StockService(get()) } // Inyecta FirebaseFirestore

    // Repositorios
    single<StockRepository> {
        StockRepository(
            service = get(),
            stockId = "" // Inyecta StockService
        )
    }
}

// Módulo para la capa de dominio (domain)
val domainModule = module {
    // Casos de uso
    factory<GetStockUseCase> { GetStockUseCase(get()) } // Inyecta StockRepository
    factory<SaveStockIdUseCase> { SaveStockIdUseCase(get()) }
    factory<GetStockDetailUseCase> { GetStockDetailUseCase(get()) }
    factory<CheckStockIdUseCase> { CheckStockIdUseCase(get()) }
}

// Módulo para la capa de UI (ui)
val uiModule = module {
    // ViewModels
    viewModel<StockViewModel> {
        StockViewModel(
            getStockUseCase = get(), // Inyecta GetStockUseCase
            getStockDetailUseCase = get(), // Inyecta GetStockDetailUseCase
            saveStockIdUseCase = get(), // Inyecta SaveStockIdUseCase
            checkStockIdUseCase = get() // Inyecta CheckStockIdUseCase
        )
    }
}

// Inicialización de Koin
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(dataModule, domainModule, uiModule)
    }
}
