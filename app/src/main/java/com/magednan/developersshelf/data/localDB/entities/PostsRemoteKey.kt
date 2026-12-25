package com.magednan.developersshelf.data.localDB.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts_remote_keys")
data class PostsRemoteKey(
    @PrimaryKey val id: Int = SINGLETON_ID,
    val nextPage: Int?
) {
    companion object {
        const val SINGLETON_ID = 1
    }
}

