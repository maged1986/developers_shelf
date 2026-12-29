package com.magednan.developersshelf.domain.repo

import androidx.paging.PagingData
import com.magednan.developersshelf.comman.utils.DataState
import com.magednan.developersshelf.domain.repo.models.DomainPost
import kotlinx.coroutines.flow.Flow

interface PostsRepo {

    suspend fun getData(): Flow<PagingData<DomainPost>>

    suspend fun getBookMarkedData(): Flow<DataState<List<DomainPost>>>

    suspend fun getPostDetails(postId:Int): DataState<DomainPost>

    suspend fun insertBookMarkedPost(favPosts: DomainPost)

    suspend fun removeFBookMarkedPostById(postId: Int)
}
