package com.magednan.developersshelf.domain.repo.models

import kotlinx.serialization.Serializable

@Serializable
data class DomainUser(val name:String,
                      val userName:String?=null,
                      val profileImage:String?=null)
