package com.yourname.ktortest.data.local

import androidx.room.TypeConverter

class DatabaseConverter {

    private val separator = ","

    @TypeConverter
    fun convertListToString(list: List<String>): String {
        if (list.isEmpty()) return ""
        return list.joinToString(separator)
    }

    @TypeConverter
    fun convertStringToList(string: String): List<String> {
        if(string.isBlank()) return emptyList()
        return string.split(separator)
    }
}