package ru.melolchik.coursesapp.domain

import kotlinx.coroutines.flow.Flow

class GetCourseListUseCase(private val repository: CourseListRepository) {

    fun getList() : Flow<List<CourseItem>> = repository.getList()
}