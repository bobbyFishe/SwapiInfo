package com.example.swapiinfo

import android.app.Application
import databaseModule
import domainModule
import networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import repositoryModule
import viewModelModule

class StarWarsApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@StarWarsApp)
            modules(
                listOf(
                    networkModule,
                    databaseModule,
                    repositoryModule,
                    domainModule,
                    viewModelModule
                )
            )
        }
    }
}
