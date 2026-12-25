package com.magednan.developersshelf.data.localDB.converters

import androidx.room.TypeConverter
import com.magednan.developersshelf.data.localDB.entities.CachedUser
import kotlinx.serialization.json.Json

class CachedUserConverter {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    @TypeConverter
    fun fromCachedUser(value: CachedUser?):String?=
        value?.let { json.encodeToString(it) }

    @TypeConverter
    fun toCachedUser(value: String?): CachedUser?=
        value?.let{json.decodeFromString<CachedUser>(value)}

}