package ru.melolchik.coursesapp.domain

import com.google.gson.annotations.SerializedName
import ru.melolchik.coursesapp.R
import java.util.Date

/*
● id - идентификатор курса
● title - заголовок курса
● text - описание курса.
● price - цена курса
● rate - рейтинг курса
● startDate - дата начала курса
● hasLike - признак, добавлен ли курс в избранное
● publishDate - дата публикации курса
 */
public data class CourseItem(
    val id: Int = 0,
    val title : String = "Course Item Title",
    val description : String = "Course Item Description",
    val imageId : Int = R.drawable.image,
    val price : String,
    val rate : String,
    val startDate : Date,
    val hasLike : Boolean = false,
    val publishDate : Date)

