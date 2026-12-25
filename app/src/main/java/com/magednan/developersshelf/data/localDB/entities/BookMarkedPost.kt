package com.magednan.developersshelf.data.localDB.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity("bookMark_Post")
data class BookMarkedPost(@PrimaryKey(autoGenerate = false)
                     val id:Int,
                     val title :String,
                     val description:String?=null,
                     val  coverImage:String?= null,
                     val publishedAt:String?=null,
                     val url:String?=null,
                     val readablePublishDate:String?=null,
                     val user: BookMarkedUser? =null)
