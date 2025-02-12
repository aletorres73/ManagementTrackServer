package com.mtc.di

import com.mtc.data.remote_services.StockService
import com.mtc.domain.repositories.StockRepository
import com.mtc.domain.uses_cases.CheckStockIdUseCase
import com.mtc.domain.uses_cases.GetStockDetailUseCase
import com.mtc.domain.uses_cases.GetStockUseCase
import com.mtc.domain.uses_cases.SaveStockIdUseCase
import com.mtc.ui.screens.viewmodels.StockViewModel
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.firestore
import org.koin.compose.viewmodel.dsl.viewModelOf
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val appModule = module {
    single<FirebaseFirestore> { Firebase.firestore }

    single<GetStockUseCase> { GetStockUseCase(get()) }
    single<SaveStockIdUseCase> { SaveStockIdUseCase(get()) }
    single<GetStockDetailUseCase> { GetStockDetailUseCase(get()) }
    single<CheckStockIdUseCase> { CheckStockIdUseCase(get()) }
}

val dataModule = module {
////services
    factoryOf(::StockService)
////repositories
    single {
        StockRepository(
            service = get(), // Inyectar StockService
            stockId = "" // Valor inicial para stockId
        )
    }
//// use cases
    factoryOf(::GetStockUseCase)
    factoryOf(::SaveStockIdUseCase)
    factoryOf(::GetStockDetailUseCase)
    factoryOf(::CheckStockIdUseCase)
}

val viewModelModule = module {
    viewModelOf(::StockViewModel)
}

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(appModule, dataModule, viewModelModule)
    }
}
