package ru.melolchik.coursesapp.data

import ru.melolchik.coursesapp.data.mapper.CourseMapper
import ru.melolchik.coursesapp.data.network.NetworkFactory
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.domain.CourseListRepository

class CourseListRepositoryImpl(
    val apiFactory : NetworkFactory,
    val mapper: CourseMapper
) : CourseListRepository {


    override suspend fun getList(): List<CourseItem> {
        val contentDto  = apiFactory.apiMethods.loadCourseList()
        return mapper.mapContentDtoToCourseItemList(contentDto)
    }
}