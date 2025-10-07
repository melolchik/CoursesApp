package ru.melolchik.coursesapp.data.mapper

import android.text.TextUtils
import ru.melolchik.coursesapp.data.model.ContentDto
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.util.TimeUtil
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
                    price = item.price + " ₽",
                    rate = item.rate,
                    startDate = TimeUtil.convertFromStringByFormat(item.startDate, DATE_FORMAT) ?: Date(),
                    hasLike = item.hasLike,
                    publishDate = TimeUtil.convertFromStringByFormat(item.publishDate, DATE_FORMAT)
                        ?: Date(),
                )
            )
        }

        return result

    }


}