package com.magednan.developersshelf

import android.app.Application
import com.magednan.developersshelf.di.localDB
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


class BaseApp: Application(){

    override fun onCreate() {
        startKoin {
            androidContext(this@BaseApp)
            modules(localDB)
        }
        super.onCreate()
    }
}