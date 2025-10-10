package ru.melolchik.coursesapp.di

import ru.melolchik.coursesapp.data.model.CourseDto
import ru.melolchik.coursesapp.domain.CourseItem

interface CoursesNetworkDataSource {

    suspend fun loadList() : List<CourseDto>
}