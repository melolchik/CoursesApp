package ru.melolchik.coursesapp.util

import android.text.TextUtils
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object TimeUtil {

    fun convertFromStringByFormat(date: String, format: String): Date? {
        if (TextUtils.isEmpty(date)) return null
        val formatter: SimpleDateFormat = SimpleDateFormat(format, Locale.ENGLISH)
        return try {
            formatter.parse(date)
        } catch (e: ParseException) {
            // throw new ParseException(e.getMessage() + "\n text: " + date, 0);
            null
        }
    }

    fun convertDate(date: Date?, format: String): String {
        if (date == null) return ""
        val formatter = SimpleDateFormat(format, Locale.getDefault())
        return formatter.format(date)
    }
}