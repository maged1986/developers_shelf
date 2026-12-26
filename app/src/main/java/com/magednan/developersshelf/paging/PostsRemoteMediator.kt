package com.magednan.developersshelf.paging

import android.net.http.HttpException
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresExtension
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.magednan.developersshelf.data.localDB.db.PostsDB
import com.magednan.developersshelf.data.localDB.entities.CachedPost
import com.magednan.developersshelf.data.localDB.entities.PostsRemoteKey
import com.magednan.developersshelf.data.mappers.toCachedPosts
import com.magednan.developersshelf.data.remote.api.PostsAPI
import kotlinx.coroutines.CancellationException
import kotlin.compareTo

@OptIn(ExperimentalPagingApi::class)
class PostsRemoteMediator(
    private val api: PostsAPI,
    private val db: PostsDB
) : RemoteMediator<Int, CachedPost>() {

    private val postsDao = db.getCachedDao()
    private val remoteKeyDao = db.getRemoteKeyDao()

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, CachedPost>
    ): MediatorResult {
        var requestedPage: Int? = null
        return try {
            val page = when (loadType) {
                LoadType.REFRESH -> 1
                LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
                LoadType.APPEND -> remoteKeyDao.getNextPage()
                    ?: return MediatorResult.Success(endOfPaginationReached = true)
            }
            requestedPage = page

            val posts = api.getData(page = page, itemsPerPage = state.config.pageSize)
            val endOfPaginationReached = posts.size < state.config.pageSize

            db.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    postsDao.clearData()
                    remoteKeyDao.clear()
                }
                posts.forEach { post ->
                    postsDao.insertPost(post.toCachedPosts())
                }
                remoteKeyDao.insert(
                    PostsRemoteKey(nextPage = if (endOfPaginationReached) null else page + 1)
                )
            }

            MediatorResult.Success(endOfPaginationReached)
        } catch (e: CancellationException) {
            throw e
        } catch (e: HttpException) {
            Log.e(
                TAG,
                "Failed to load posts (loadType=$loadType, page=" + (requestedPage ?: "unknown") + ")",
                e
            )
            MediatorResult.Error(e)
        }
    }

    private companion object {
        const val TAG = "PostsRemoteMediator"
    }
}
