package com.magednan.developersshelf.data.remote.api

import com.magednan.developersshelf.data.remote.dto.PostDTO
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class PostsAPIImpl(val client: HttpClient) : PostsAPI{
    override suspend fun getData(
        page: Int,
        itemsPerPage: Int
    ): List<PostDTO> {
        return client.get("articles") {
            parameter("page",page)
            parameter("itemsPerPage",itemsPerPage)
        }.body()
    }

    override suspend fun getPostDetails(postId: Int): PostDTO {
       return client.get("articles/$postId").body()
    }

}