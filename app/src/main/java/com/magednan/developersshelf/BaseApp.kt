package com.magednan.developersshelf

import android.app.Application
import com.magednan.developersshelf.di.HTTPClient
import com.magednan.developersshelf.di.localDB
import com.magednan.developersshelf.di.postsRepoModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


class BaseApp: Application(){

    override fun onCreate() {
        startKoin {
            androidContext(this@BaseApp)
            modules(localDB,HTTPClient,postsRepoModule)
        }
        super.onCreate()
    }
}