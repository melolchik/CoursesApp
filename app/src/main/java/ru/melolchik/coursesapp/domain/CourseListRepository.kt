package ru.melolchik.coursesapp.domain

import kotlinx.coroutines.flow.Flow
public interface CourseListRepository {
    fun getList() : Flow<List<CourseItem>>
}