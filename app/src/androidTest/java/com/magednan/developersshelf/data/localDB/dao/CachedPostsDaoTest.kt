package com.magednan.developersshelf.data.localDB.dao

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.magednan.developersshelf.data.localDB.db.PostsDB
import com.magednan.developersshelf.data.localDB.entities.CachedPost
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CachedPostsDaoTest {

    private lateinit var dataBase: PostsDB
    private lateinit var cachedPostsDao: CachedPostsDao

    private val post = CachedPost(
        id = 1,
        title = "wow",
        description = "great"
    )

    private val newPost = post.copy(title = "good")

    @Before
    fun setupDb() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        dataBase = Room.inMemoryDatabaseBuilder(context, PostsDB::class.java)
            .allowMainThreadQueries()
            .build()
        cachedPostsDao = dataBase.getCachedDao()
    }

    @Test
    fun databaseIsCreated() {
        assertNotNull(dataBase)
    }

    @Test
    fun insertPostThenGetAllReturnsSamePost() = runTest {
        cachedPostsDao.insertPost(post)

        assertEquals(listOf(post), cachedPostsDao.getAllCachedData().first())
    }

    @Test
    fun insertingPostWithExistingIdReplacesOldPost() = runTest {
        cachedPostsDao.insertPost(post)
        cachedPostsDao.insertPost(newPost)

        assertEquals(1, cachedPostsDao.getAllCachedData().first().size)
        assertEquals(newPost, cachedPostsDao.getCachedFile(post.id))
    }

    @Test
    fun deleteRemovesCachedPost() = runTest {
        cachedPostsDao.insertPost(post)
        cachedPostsDao.deletePostByID(post)

        assertEquals(0, cachedPostsDao.getAllCachedData().first().size)
    }

    @Test
    fun getCachedFileReturnsExpectedPost() = runTest {
        cachedPostsDao.insertPost(post)

        assertEquals(post, cachedPostsDao.getCachedFile(post.id))
    }

    @After
    fun closeDb() {
        dataBase.close()
    }
}