package com.magednan.developersshelf.data.localDB.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.magednan.developersshelf.data.localDB.entities.CachedPost
import kotlinx.coroutines.flow.Flow

@Dao
interface CachedPostsDao {

    @Insert(onConflict = REPLACE)
    suspend fun insertPost(post: CachedPost)

    @Query("SELECT * FROM cache_data")
     fun getAllCachedData(): Flow<List<CachedPost>>

    @Query("SELECT * FROM cache_data")
     fun getPagingData(): PagingSource<Int, CachedPost>

    @Query("SELECT COUNT(*) cache_data")
    suspend fun getCount():Int

    @Query("SELECT * FROM cache_data WHERE id=:id")
    suspend fun getCachedFile(id:Int): CachedPost

    @Delete
    suspend fun deletePostByID(post: CachedPost)

    @Query("DELETE  FROM cache_data")
    suspend fun clearData()

}