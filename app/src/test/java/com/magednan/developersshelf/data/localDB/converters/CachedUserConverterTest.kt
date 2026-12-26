package com.magednan.developersshelf.data.localDB.converters

import com.magednan.developersshelf.data.localDB.entities.CachedUser
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test


class CachedUserConverterTest {

    private val user= CachedUser(
        name = "Ada Lovelace",
        userName = "ada",
        profileImage = "https://example.com/ada.png")
    private val converter= CachedUserConverter()

    @Test
    fun`fromUser then toUser return same user`(){
        val jsonResult=converter.fromCachedUser(user)
        assertEquals(user,converter.toCachedUser(jsonResult))
    }

    @Test
    fun `fromUser with null return null`(){
        assertNull(converter.fromCachedUser(null))
    }

    @Test
    fun`toUser with json return user`(){
        val jsonUser= Json.encodeToString(user)
        assertEquals(user,converter.toCachedUser(jsonUser))
    }

    @Test
    fun `toUser with null return null`(){
        assertNull(converter.toCachedUser(null))
    }

    @Test
    fun `toUser ignores unknown keys`(){
        val stored = """{"name":"Ada Lovelace","userName":"ada","profileImage":"https://example.com/ada.png","extra":1}"""
        assertEquals(user,converter.toCachedUser(stored))
    }
}