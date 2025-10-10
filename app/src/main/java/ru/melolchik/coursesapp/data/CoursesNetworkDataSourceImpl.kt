package ru.melolchik.coursesapp.data

import ru.melolchik.coursesapp.data.mapper.CourseMapper
import ru.melolchik.coursesapp.data.model.CourseDto
import ru.melolchik.coursesapp.data.network.NetworkFactory
import ru.melolchik.coursesapp.di.ApplicationScope
import ru.melolchik.coursesapp.di.CoursesNetworkDataSource
import ru.melolchik.coursesapp.domain.CourseItem
import javax.inject.Inject

@ApplicationScope
class CoursesNetworkDataSourceImpl @Inject constructor(
    val apiFactory : NetworkFactory
):
    CoursesNetworkDataSource{
    override suspend fun loadList(): List<CourseDto> {
        return apiFactory.apiMethods.loadCourseList().items
    }
}