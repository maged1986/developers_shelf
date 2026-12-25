package com.magednan.developersshelf.data.localDB.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.magednan.developersshelf.data.localDB.entities.BookMarkedPost
import kotlinx.coroutines.flow.Flow

@Dao
interface BookMarkedPostDao {
    @Insert(onConflict = REPLACE)
    suspend fun insertBookMarkedPost(post: BookMarkedPost)

    @Query("SELECT* FROM bookMark_Post")
     fun getAllBookMarkedPosts(): Flow<List<BookMarkedPost>>

    @Query("SELECT * FROM bookMark_Post WHERE id =:id")
    suspend fun getBookMarkedFile(id:Int): BookMarkedPost

    @Query("DELETE FROM bookMark_Post WHERE id=:id")
    suspend fun deleteBookMarkedFile(id:Int)

}