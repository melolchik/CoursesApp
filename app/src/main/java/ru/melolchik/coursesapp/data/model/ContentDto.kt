package ru.melolchik.coursesapp.data.model

import com.google.gson.annotations.SerializedName

data class ContentDto(
    @SerializedName("courses") val items : List<CourseDto>
)
