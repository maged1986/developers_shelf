package com.magednan.developersshelf.data.localDB.dao

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.magednan.developersshelf.data.localDB.db.PostsDB
import com.magednan.developersshelf.data.localDB.entities.BookMarkedPost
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
class BookMarkedPostDaoTest {

    private lateinit var dataBase: PostsDB
    private lateinit var bookMarkedPostDao: BookMarkedPostDao

    private val post = BookMarkedPost(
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
        bookMarkedPostDao = dataBase.getBookMarkedDao()
    }

    @Test
    fun databaseIsCreated() {
        assertNotNull(dataBase)
    }

    @Test
    fun insertPostThenGetAllReturnsSamePost() = runTest {
        bookMarkedPostDao.insertBookMarkedPost(post)

        assertEquals(listOf(post), bookMarkedPostDao.getAllBookMarkedPosts().first())
    }

    @Test
    fun insertingPostWithExistingIdReplacesOldPost() = runTest {
        bookMarkedPostDao.insertBookMarkedPost(post)
        bookMarkedPostDao.insertBookMarkedPost(newPost)

        assertEquals(1, bookMarkedPostDao.getAllBookMarkedPosts().first().size)
        assertEquals(newPost, bookMarkedPostDao.getBookMarkedFile(post.id))
    }

    @Test
    fun deleteRemovesCachedPost() = runTest {
        bookMarkedPostDao.insertBookMarkedPost(post)
        bookMarkedPostDao.deleteBookMarkedFile(post.id)

        assertEquals(0, bookMarkedPostDao.getAllBookMarkedPosts().first().size)
    }

    @Test
    fun getCachedFileReturnsExpectedPost() = runTest {
        bookMarkedPostDao.insertBookMarkedPost(post)

        assertEquals(post, bookMarkedPostDao.getBookMarkedFile(post.id))
    }

    @After
    fun closeDb() {
        dataBase.close()
    }
}

