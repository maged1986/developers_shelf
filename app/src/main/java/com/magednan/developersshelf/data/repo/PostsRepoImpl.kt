package com.magednan.developersshelf.data.repo

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import coil.network.HttpException
import com.magednan.developersshelf.comman.utils.DataState
import com.magednan.developersshelf.data.localDB.db.PostsDB
import com.magednan.developersshelf.data.localDB.entities.CachedPost
import com.magednan.developersshelf.data.mappers.toBookMarkedPost
import com.magednan.developersshelf.data.mappers.toCachedPosts
import com.magednan.developersshelf.data.mappers.toDomainPost
import com.magednan.developersshelf.data.remote.api.PostsAPI
import com.magednan.developersshelf.domain.repo.PostsRepo
import com.magednan.developersshelf.domain.repo.models.DomainPost
import com.magednan.developersshelf.paging.PostsRemoteMediator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PostsRepoImpl(
    private val api: PostsAPI,
    private val db: PostsDB
) : PostsRepo {
    val dao = db.getBookMarkedDao()

    @OptIn(ExperimentalPagingApi::class)
    override suspend fun getData(): Flow<PagingData<DomainPost>> =
        Pager(
            PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                enablePlaceholders = false
            ),
            remoteMediator = PostsRemoteMediator(api, db),
            pagingSourceFactory = { db.getCachedDao().getPagingData() }
        ).flow.map { pagingData ->
            pagingData.map(CachedPost::toDomainPost)
        }

    override suspend fun getBookMarkedData(): Flow<DataState<List<DomainPost>>> =
        dao.getAllBookMarkedPosts().map { posts ->
            DataState.Success(posts.map { it.toDomainPost() })
        }

    override suspend fun getPostDetails(postId: Int): DataState<DomainPost> {
        val savedPost = dao.getBookMarkedFile(postId)
        if (savedPost != null) {
            return DataState.Success(savedPost.toDomainPost())
        }
        return try {
            val detailDto = api.getPostDetails(postId)
            val post = detailDto.toCachedPosts().toDomainPost()
                .copy(bodyMarkdown = detailDto.bodyMarkdown)
            DataState.Success(post)
        } catch (e: HttpException) {
            DataState.Error(e.localizedMessage ?: "Unable to load post details")
        }
    }

    override suspend fun insertBookMarkedPost(post: DomainPost) {
        dao.insertBookMarkedPost(post.toBookMarkedPost())
    }

    override suspend fun removeFBookMarkedPostById(postId: Int) {
        dao.deleteBookMarkedFile(postId)
    }
}
