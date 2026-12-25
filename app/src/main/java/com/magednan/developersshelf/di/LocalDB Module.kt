package com.magednan.developersshelf.di

import androidx.room.Room
import com.magednan.developersshelf.data.localDB.dao.CachedPostsDao
import com.magednan.developersshelf.data.localDB.db.PostsDB
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val localDB= module {
    single {
        Room.databaseBuilder(
        androidContext(), PostsDB::class.java,"Posts_DB"
        ).build()
    }

    single{
        get<PostsDB>().getCachedDao()
    }
    single{
        get<PostsDB>().getBookMarkedDao()
    }
    single{
        get<PostsDB>().getRemoteKeyDao()
    }


}