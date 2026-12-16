package com.example.maingametime

import android.app.Application
import com.example.maingametime.di.AuthModule
import com.example.maingametime.di.GameModule
import com.example.maingametime.di.UserProfileModule
import com.example.maingametime.di.ViewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            androidLogger(Level.DEBUG)
            modules(AuthModule, ViewModelModule, UserProfileModule, GameModule)
        }
    }
}