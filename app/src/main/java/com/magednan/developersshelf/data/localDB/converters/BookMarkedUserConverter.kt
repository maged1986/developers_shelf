package com.magednan.developersshelf.data.localDB.converters

import androidx.room.TypeConverter
import com.magednan.developersshelf.data.localDB.entities.BookMarkedUser
import kotlinx.serialization.json.Json

class BookMarkedUserConverter {

    private val json= Json {
        ignoreUnknownKeys=true
    }

    @TypeConverter
    fun fromBookMarkedUser(value: BookMarkedUser?): String?=
        value?.let { json.encodeToString(it) }

    @TypeConverter
    fun toBookMarkedUser(value: String?): BookMarkedUser?=
        value?.let{ json.decodeFromString<BookMarkedUser>(it)}

}