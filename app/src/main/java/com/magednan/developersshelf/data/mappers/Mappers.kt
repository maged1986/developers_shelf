package com.magednan.developersshelf.data.mappers

import com.magednan.developersshelf.data.localDB.entities.BookMarkedPost
import com.magednan.developersshelf.data.localDB.entities.BookMarkedUser
import com.magednan.developersshelf.data.localDB.entities.CachedPost
import com.magednan.developersshelf.data.localDB.entities.CachedUser
import com.magednan.developersshelf.data.remote.dto.PostDTO
import com.magednan.developersshelf.data.remote.dto.UserDTO
import com.magednan.developersshelf.domain.repo.models.DomainPost
import com.magednan.developersshelf.domain.repo.models.DomainUser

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

fun CachedPost.toDomainPost() = DomainPost(
    id = id,
    title = title,
    description = description,
    coverImage = coverImage,
    publishedAt = publishedAt,
    url = url,
    readablePublishDate = readablePublishDate,
    user = user?.toDomainUser()
)

fun CachedUser.toDomainUser() = DomainUser(
    name = name,
    userName = userName,
    profileImage = profileImage
)

fun BookMarkedPost.toDomainPost() = DomainPost(
    id = id,
    title = title,
    description = description,
    coverImage = coverImage,
    publishedAt = publishedAt,
    url = url,
    readablePublishDate = readablePublishDate,
    bodyMarkdown = "",
    user = user?.toDomainUser()
)

fun BookMarkedUser.toDomainUser() = DomainUser(
    name = name ,
    userName = userName,
    profileImage = profileImage
)
fun CachedPost.toBookMarkedPost() = BookMarkedPost(
    id = id,
    title = title,
    description = description,
    coverImage = coverImage,
    publishedAt = publishedAt,
    url = url,
    readablePublishDate = readablePublishDate,
    user = user?.toBookMarkedUser()
)

fun CachedUser.toBookMarkedUser() = BookMarkedUser(
    name = name ,
    userName = userName,
    profileImage = profileImage
)

fun DomainPost.toBookMarkedPost() = BookMarkedPost(
    id = id,
    title = title,
    description = description,
    coverImage = coverImage,
    publishedAt = publishedAt,
    url = url,
    readablePublishDate = readablePublishDate,
    user = user?.toBookMarkedUser()
)

fun DomainUser.toBookMarkedUser() = BookMarkedUser(
    name = name ,
    userName = userName,
    profileImage = profileImage
)
