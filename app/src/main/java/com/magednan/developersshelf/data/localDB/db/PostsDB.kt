package com.magednan.developersshelf.data.localDB.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.magednan.developersshelf.data.localDB.converters.BookMarkedUserConverter
import com.magednan.developersshelf.data.localDB.converters.CachedUserConverter
import com.magednan.developersshelf.data.localDB.dao.BookMarkedPostDao
import com.magednan.developersshelf.data.localDB.dao.CachedPostsDao
import com.magednan.developersshelf.data.localDB.dao.PostsRemoteKeyDao
import com.magednan.developersshelf.data.localDB.entities.BookMarkedPost
import com.magednan.developersshelf.data.localDB.entities.BookMarkedUser
import com.magednan.developersshelf.data.localDB.entities.CachedPost
import com.magednan.developersshelf.data.localDB.entities.PostsRemoteKey

@Database(entities = [CachedPost::class, BookMarkedPost::class, PostsRemoteKey::class],
exportSchema = false, version = 1)
@TypeConverters(CachedUserConverter::class, BookMarkedUserConverter::class)
abstract class PostsDB : RoomDatabase(){

    abstract fun getCachedDao(): CachedPostsDao
    abstract fun getBookMarkedDao(): BookMarkedPostDao
    abstract fun getRemoteKeyDao(): PostsRemoteKeyDao
}