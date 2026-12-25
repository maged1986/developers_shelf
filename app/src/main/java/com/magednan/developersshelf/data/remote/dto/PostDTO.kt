package com.magednan.developersshelf.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class PostDTO(
    val id: Int,
    val title: String,
    val description: String? = null,
    @SerialName("cover_image")
    val coverImage: String? = null,
    @SerialName("published_at")
    val publishedAt: String? = null,
    val url: String? = null,
    @SerialName("readable_publish_date")
    val readablePublishDate: String? = null,
    @SerialName("body_markdown")
    val bodyMarkdown: String? = null,
    val user: UserDTO? = null,
)