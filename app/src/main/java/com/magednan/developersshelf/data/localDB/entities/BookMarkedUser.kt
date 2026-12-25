package com.magednan.developersshelf.data.localDB.entities

import kotlinx.serialization.Serializable

@Serializable
data class BookMarkedUser(val name:String,
                          val userName:String?=null,
                          val profileImage:String?=null)
