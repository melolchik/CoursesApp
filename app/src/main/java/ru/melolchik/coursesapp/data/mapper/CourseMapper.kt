package ru.melolchik.coursesapp.data.mapper

import jakarta.inject.Inject
import ru.melolchik.coursesapp.data.model.ContentDto
import ru.melolchik.coursesapp.data.model.CourseDto
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.util.TimeUtil
import java.util.Date


class CourseMapper @Inject constructor() {

    companion object {
        //"startDate": "2024-05-22",
        const val DATE_FORMAT = "yyyy-MM-dd"
    }

    fun mapContentDtoToCourseItemList(items : List<CourseDto>): List<CourseItem> {
        val result = mutableListOf<CourseItem>()

        for (item in items) {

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