package ru.melolchik.coursesapp.data.mapper

import android.text.TextUtils
import ru.melolchik.coursesapp.data.model.ContentDto
import ru.melolchik.coursesapp.domain.CourseItem
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class CourseMapper {

    companion object {
        //"startDate": "2024-05-22",
        const val DATE_FORMAT = "yyyy-MM-dd"
    }

    fun mapContentDtoToCourseItemList(dtoContent: ContentDto): List<CourseItem> {
        val result = mutableListOf<CourseItem>()

        for (item in dtoContent.items) {

            result.add(
                CourseItem(
                    id = item.id,
                    title = item.title,
                    description = item.text,
                    price = item.price,
                    rate = item.rate,
                    startDate = convertFromStringByFormat(item.startDate, DATE_FORMAT) ?: Date(),
                    hasLike = item.hasLike,
                    publishDate = convertFromStringByFormat(item.publishDate, DATE_FORMAT)
                        ?: Date(),
                )
            )
        }

        return result

    }

    private fun convertFromStringByFormat(date: String, format: String): Date? {
        if (TextUtils.isEmpty(date)) return null
        val formatter: SimpleDateFormat = SimpleDateFormat(format, Locale.ENGLISH)
        return try {
            formatter.parse(date)
        } catch (e: ParseException) {
            // throw new ParseException(e.getMessage() + "\n text: " + date, 0);
            null
        }
    }
}