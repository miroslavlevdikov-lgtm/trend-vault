package com.app.mshekari

import android.app.Application
import com.app.mshekari.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class TRVTApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@TRVTApp)
            modules(appModule)
        }
    }
}
