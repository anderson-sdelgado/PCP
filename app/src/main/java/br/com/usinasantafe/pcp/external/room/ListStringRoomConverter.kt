package br.com.usinasantafe.pcp.external.room

import androidx.room.TypeConverter
import org.json.JSONArray

class ListStringRoomConverter {

    @TypeConverter
    fun fromListString(value: List<String>): String =
        JSONArray().apply {
            value.forEach(::put)
        }.toString()

    @TypeConverter
    fun toListString(value: String): List<String> {
        val jsonArray = JSONArray(value)
        return List(jsonArray.length()) { index ->
            jsonArray.getString(index)
        }
    }
}
