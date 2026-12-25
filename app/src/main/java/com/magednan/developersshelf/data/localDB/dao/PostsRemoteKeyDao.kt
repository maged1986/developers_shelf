package com.magednan.developersshelf.data.localDB.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.magednan.developersshelf.data.localDB.entities.PostsRemoteKey

@Dao
interface PostsRemoteKeyDao {
    @Query("SELECT nextPage FROM posts_remote_keys WHERE id = :id")
    suspend fun getNextPage(id: Int = PostsRemoteKey.SINGLETON_ID): Int?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(key: PostsRemoteKey)

    @Query("DELETE FROM posts_remote_keys")
    suspend fun clear()
}
