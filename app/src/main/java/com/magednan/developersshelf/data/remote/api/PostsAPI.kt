package com.magednan.developersshelf.data.remote.api

import com.magednan.developersshelf.data.remote.dto.PostDTO

interface PostsAPI {
    suspend fun getData(page: Int, itemsPerPage: Int = 20): List<PostDTO>

    suspend fun getPostDetails(postId: Int): PostDTO
}