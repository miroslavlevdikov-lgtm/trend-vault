package com.app.mshekari.di

import androidx.room.Room
import com.app.mshekari.data.local.TRVTAppDatabase
import com.app.mshekari.data.local.DataStoreManager
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(androidContext(), TRVTAppDatabase::class.java, "mshekari_database").build()
    }

    single { get<TRVTAppDatabase>().cartDao() }
    single { get<TRVTAppDatabase>().orderDao() }

    single { DataStoreManager(androidContext()) }
    single { com.app.mshekari.data.repository.TRVTProductRepository() }

    factory { com.app.mshekari.ui.screens.splash.TRVTSplashViewModel(get()) }
    factory { com.app.mshekari.ui.screens.onboarding.TRVTOnboardingViewModel(get()) }
    factory { com.app.mshekari.ui.screens.home.TRVTHomeViewModel() }
    factory { com.app.mshekari.ui.screens.catalog.TRVTCatalogViewModel(get()) }
    factory { com.app.mshekari.ui.screens.catalog.TRVTViewModel(get(), get()) }
    factory { com.app.mshekari.ui.screens.order.TRVTOrderFormViewModel(get(), get(), get()) }
    factory { com.app.mshekari.ui.screens.cart.TRVTCartViewModel(get(), get()) }
    factory { com.app.mshekari.ui.screens.orders.TRVTOrdersViewModel(get()) }
}
