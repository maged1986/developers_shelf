package com.magednan.developersshelf.data.localDB.entities

import kotlinx.serialization.Serializable

@Serializable
data class CachedUser(  val name:String,
                        val userName:String?=null,
                        val profileImage:String?=null)