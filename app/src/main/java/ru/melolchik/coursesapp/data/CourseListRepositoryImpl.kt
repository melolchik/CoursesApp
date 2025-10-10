package ru.melolchik.coursesapp.data

import kotlinx.coroutines.flow.flow
import ru.melolchik.coursesapp.data.mapper.CourseMapper
import ru.melolchik.coursesapp.data.network.NetworkFactory
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.domain.CourseListRepository
import javax.inject.Inject

class CourseListRepositoryImpl @Inject constructor(
    val apiFactory : NetworkFactory,
    val mapper: CourseMapper
) : CourseListRepository {


    override fun getList() = flow<List<CourseItem>> {
        val contentDto  = apiFactory.apiMethods.loadCourseList()
        emit(mapper.mapContentDtoToCourseItemList(contentDto))
    }
}