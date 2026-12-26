package com.magednan.developersshelf.data.mappers

import com.magednan.developersshelf.data.localDB.entities.CachedPost
import com.magednan.developersshelf.data.localDB.entities.CachedUser
import com.magednan.developersshelf.data.remote.dto.PostDTO
import com.magednan.developersshelf.data.remote.dto.UserDTO

fun PostDTO.toCachedPosts() = CachedPost(
    id = id,
    title = title,
    description = description,
    coverImage = coverImage,
    publishedAt = publishedAt,
    url = url,
    readablePublishDate = readablePublishDate,
    user = user?.toCachedUser()
)

fun UserDTO.toCachedUser() = CachedUser(
    name = name,
    userName = userName,
    profileImage = profileImage
)
