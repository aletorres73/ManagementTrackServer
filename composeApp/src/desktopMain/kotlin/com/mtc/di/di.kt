package com.mtc.di

import com.mtc.data.datasource.repository.StockRepository
import com.mtc.data.datasource.services.ExcelDataSource
import com.mtc.data.datasource.services.OrderService
import com.mtc.data.datasource.services.StockService
import com.mtc.domain.uses_cases.CheckStockIdUseCase
import com.mtc.domain.uses_cases.GetOrdersUseCase
import com.mtc.domain.uses_cases.GetStockDetailUseCase
import com.mtc.domain.uses_cases.GetStockUseCase
import com.mtc.domain.uses_cases.LastUpdateDateUseCase
import com.mtc.domain.uses_cases.ReadExcelUseCase
import com.mtc.domain.uses_cases.SaveStockIdUseCase
import com.mtc.domain.uses_cases.UpdateArticlesByExcelUseCase
import com.mtc.domain.uses_cases.UpdateStockByExcelFileUseCase
import com.mtc.domain.uses_cases.UpdateStockModelUseCase
import com.mtc.ui.screens.viewmodels.OrdersViewModel
import com.mtc.ui.screens.viewmodels.StockViewModel
import com.mtc.ui.screens.viewmodels.UpdateStockViewModel
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.firestore
import org.koin.compose.viewmodel.dsl.viewModelOf
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

// Módulo para la capa de datos (data)
val dataModule = module {
    // Configuración de Firebase
    single<FirebaseFirestore> { Firebase.firestore }

    // Servicios
    factory { StockService(get()) } // Inyecta FirebaseFirestore
    factory { OrderService(get()) }
    factory { ExcelDataSource() }
//    factoryOf(::StockRepository)

    // Repositorios
    factory {
        StockRepository(
            get(),
            get(),
            ""
        )
    }

    factoryOf(::LastUpdateDateUseCase)
}

// Módulo para la capa de dominio (domain)
val domainModule = module {
    // Casos de uso
    factory<GetStockUseCase> { GetStockUseCase(get()) } // Inyecta StockRepository
    factory<SaveStockIdUseCase> { SaveStockIdUseCase(get()) }
    factory<GetStockDetailUseCase> { GetStockDetailUseCase(get()) }
    factory<CheckStockIdUseCase> { CheckStockIdUseCase(get()) }
    factory<ReadExcelUseCase> { ReadExcelUseCase(get()) }
    factory<UpdateStockByExcelFileUseCase> { UpdateStockByExcelFileUseCase(get()) }
    factory<UpdateArticlesByExcelUseCase> { UpdateArticlesByExcelUseCase(get()) }
    factory<UpdateStockModelUseCase> { UpdateStockModelUseCase(get()) }
    factory<LastUpdateDateUseCase.GetLastUpdateDateUseCase> { get<LastUpdateDateUseCase>().GetLastUpdateDateUseCase() }
    factory<LastUpdateDateUseCase.SetLastUpdateDateUseCase> { get<LastUpdateDateUseCase>().SetLastUpdateDateUseCase() }
    factory<GetOrdersUseCase> { GetOrdersUseCase(get()) }
}

// Módulo para la capa de UI (ui)
val uiModule = module {
    // ViewModels
    /*viewModel<StockViewModel> {
        StockViewModel(
            getStockUseCase = get(), // Inyecta GetStockUseCase
            getStockDetailUseCase = get(), // Inyecta GetStockDetailUseCase
            saveStockIdUseCase = get(), // Inyecta SaveStockIdUseCase
            checkStockIdUseCase = get() // Inyecta CheckStockIdUseCase
        )
    }*/
    viewModelOf(::StockViewModel)
    viewModelOf(::UpdateStockViewModel)
    viewModelOf(::OrdersViewModel)
}

// Inicialización de Koin
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(dataModule, domainModule, uiModule)
    }
}
