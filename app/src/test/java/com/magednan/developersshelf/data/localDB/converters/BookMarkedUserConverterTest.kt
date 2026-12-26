package com.magednan.developersshelf.data.localDB.converters

import com.magednan.developersshelf.data.localDB.entities.BookMarkedUser
import com.magednan.developersshelf.data.localDB.entities.CachedUser
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test


class BookMarkedUserConverterTest {
    private val user= BookMarkedUser(
        name = "Ada Lovelace",
        userName = "ada",
        profileImage = "https://example.com/ada.png"
    )
    private val converter= BookMarkedUserConverter()

    @Test
    fun`fromUser then toUser return same user`(){
        val jsonResult=converter.fromBookMarkedUser(user)
        assertEquals(user,converter.toBookMarkedUser(jsonResult))
    }

    @Test
    fun `fromUser with null return null`(){
        assertNull(converter.fromBookMarkedUser(null))
    }

    @Test
    fun`toUser with json return user`(){
        val jsonUser= Json.encodeToString(user)
        assertEquals(user,converter.toBookMarkedUser(jsonUser))
    }

    @Test
    fun `toUser with null return null`(){
        assertNull(converter.toBookMarkedUser(null))
    }

    @Test
    fun `toUser ignores unknown keys`(){
        val stored = """{"name":"Ada Lovelace","userName":"ada","profileImage":"https://example.com/ada.png","extra":1}"""
        assertEquals(user,converter.toBookMarkedUser(stored))
    }

}