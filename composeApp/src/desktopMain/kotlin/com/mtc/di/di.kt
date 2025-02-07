package com.mtc.di

import com.mtc.domain.repositories.StockRepository
import com.mtc.domain.service.StockService
import com.mtc.domain.uses_cases.CheckStockIdUseCase
import com.mtc.domain.uses_cases.GetStockDetailUseCase
import com.mtc.domain.uses_cases.GetStockUseCase
import com.mtc.domain.uses_cases.SaveStockIdUseCase
import com.mtc.ui.screens.stock.StockViewModel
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

    /*    single<HomeUseCase.GetAllFactories> { get<HomeUseCase>().GetAllFactories() }

        single<OrdersUseCase.GetAllOrders> { get<OrdersUseCase>().GetAllOrders() }
        single<OrdersUseCase.GetOrdersByFactory> { get<OrdersUseCase>().GetOrdersByFactory() }

        single<BuyOrderUseCase.GetBuyOrderById> { get<BuyOrderUseCase>().GetBuyOrderById() }
        single<BuyOrderUseCase.GetBillings> { get<BuyOrderUseCase>().GetBillings() }
        single<BuyOrderUseCase.AddPaymentToRegister> { get<BuyOrderUseCase>().AddPaymentToRegister() }
        single<BuyOrderUseCase.GetLastIdPaymentFromRegister> { get<BuyOrderUseCase>().GetLastIdPaymentFromRegister() }
        single<BuyOrderUseCase.UpdateBilling> { get<BuyOrderUseCase>().UpdateBilling() }
        single<BuyOrderUseCase.GetPaymentsRegister> { get<BuyOrderUseCase>().GetPaymentsRegister() }

        single<PaymentConditionsUseCase.GetPaymentsConditions> { get<PaymentConditionsUseCase>().GetPaymentsConditions() }
        single<PaymentConditionsUseCase.SetPaymentsConditionsFactory> { get<PaymentConditionsUseCase>().SetPaymentsConditionsFactory() }*/
}

val dataModule = module {
////services
    factoryOf(::StockService)
////repositories
//    factoryOf(::StockRepository)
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
//    factoryOf(::BuyOrderUseCase)
//    factoryOf(::HomeUseCase)
//    factoryOf(::PaymentConditionsUseCase)
}

val viewModelModule = module {
    viewModelOf(::StockViewModel)
//    viewModelOf(::BuyOrdersViewModel)
//    viewModelOf(::HomeViewModel)
}

//expect val nativeModule: Module

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(appModule, dataModule, viewModelModule)
    }
}
