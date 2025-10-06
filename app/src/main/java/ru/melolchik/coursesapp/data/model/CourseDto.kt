package ru.melolchik.coursesapp.data.model

import com.google.gson.annotations.SerializedName

/*
"id": 100,
      "title": "Java-разработчик с нуля",
      "text": "Освойте backend-разработку и программирование на Java, фреймворки Spring и Maven, работу с базами данных и API. Создайте свой собственный проект, собрав портфолио и став востребованным специалистом для любой IT компании.",
      "price": "999",
      "rate": "4.9",
      "startDate": "2024-05-22",
      "hasLike": false,
      "publishDate": "2024-02-02"
 */
data class CourseDto(
    @SerializedName("id") val id : Int,
    @SerializedName("title")  val title : String,
    @SerializedName("text")  val text : String,
    @SerializedName("price")  val price : String,
    @SerializedName("rate")  val rate : String,
    @SerializedName("startDate")  val startDate : String,
    @SerializedName("hasLike")  val hasLike : Boolean,
    @SerializedName("publishDate")  val publishDate : String)
