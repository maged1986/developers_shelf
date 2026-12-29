package com.magednan.developersshelf.data.repo

import androidx.paging.PagingSource
import com.magednan.developersshelf.comman.utils.DataState
import com.magednan.developersshelf.data.localDB.dao.BookMarkedPostDao
import com.magednan.developersshelf.data.localDB.dao.CachedPostsDao
import com.magednan.developersshelf.data.localDB.dao.PostsRemoteKeyDao
import com.magednan.developersshelf.data.localDB.db.PostsDB
import com.magednan.developersshelf.data.localDB.db.PostsDB_Impl
import com.magednan.developersshelf.data.localDB.entities.BookMarkedPost
import com.magednan.developersshelf.data.localDB.entities.CachedPost
import com.magednan.developersshelf.data.mappers.toDomainPost
import com.magednan.developersshelf.data.remote.api.PostsAPI
import com.magednan.developersshelf.data.remote.dto.PostDTO
import com.magednan.developersshelf.domain.repo.models.DomainPost
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test


class PostsRepoImplTest {

    private val api = mockk<PostsAPI>()
    private val db = mockk<PostsDB>()

    private val remoteKeyDao = mockk<PostsRemoteKeyDao>()
    private val bookMarkedPostDao = mockk<BookMarkedPostDao>()
    private lateinit var repo: PostsRepoImpl

    @Before
    fun setUp() {
        coEvery { db.getRemoteKeyDao() } returns remoteKeyDao
        coEvery { db.getBookMarkedDao() } returns bookMarkedPostDao
        repo = PostsRepoImpl(api, db)
    }

    @Test
    fun `getData emits PagingData backed by cached posts source`() = runTest {
        val cachedPostsDao = mockk<CachedPostsDao>(relaxed = true)
        every { db.getCachedDao() } returns cachedPostsDao
        every { cachedPostsDao.getPagingData() } returns mockk<PagingSource<Int, CachedPost>>(relaxed = true)

        val pagingData = repo.getData().first()

        assertNotNull(pagingData)
        verify(exactly = 1) { cachedPostsDao.getPagingData() }
    }

    @Test
    fun `getFavData maps database flow to success`() = runTest {
        val bookMarkedPost = BookMarkedPost(id = 1, title = "Saved post")
        coEvery { bookMarkedPostDao.getAllBookMarkedPosts() } returns flowOf(listOf(bookMarkedPost))

        val result = repo.getBookMarkedData().first()

        assertTrue(result is DataState.Success)
        assertEquals(
            listOf(bookMarkedPost.toDomainPost()),
            (result as DataState.Success).data
        )
        verify(exactly = 1) { bookMarkedPostDao.getAllBookMarkedPosts() }
    }

    @Test
    fun `getFavData emits empty success when there are no favorites`() = runTest {
        coEvery { bookMarkedPostDao.getAllBookMarkedPosts() } returns flowOf(emptyList())

        val result = repo.getBookMarkedData().first()

        assertTrue(result is DataState.Success)
        assertEquals(emptyList<DomainPost>(), (result as DataState.Success).data)
    }

    @Test
    fun `getPostDetails returns saved post without calling api`() = runTest {
        val bookMarkedPost = BookMarkedPost(id = 1, title = "Saved post")
        coEvery { bookMarkedPostDao.getBookMarkedFile(1) } returns bookMarkedPost

        val result = repo.getPostDetails(1)

        assertTrue(result is DataState.Success)
        assertEquals(bookMarkedPost.toDomainPost(), (result as DataState.Success).data)
        coVerify(exactly = 0) { api.getPostDetails(any()) }
    }


    @Test
    fun `removeBookMarkedPost deletes BookMarked by id`() = runTest {
        coEvery {
            bookMarkedPostDao.deleteBookMarkedFile(1)
        } just Runs

        val postId = 1

        repo.removeFBookMarkedPostById(postId)

        coVerify(exactly = 1) { bookMarkedPostDao.deleteBookMarkedFile(postId) }
    }
}