package com.magednan.developersshelf.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDTO(
    val name: String,
    @SerialName("username")
    val userName: String? = null,
    @SerialName("profile_image")
    val profileImage: String? = null
)