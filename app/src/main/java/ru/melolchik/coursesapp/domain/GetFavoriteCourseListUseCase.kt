package ru.melolchik.coursesapp.domain

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteCourseListUseCase @Inject constructor(private val repository: CourseListRepository) {

    fun getList() : Flow<List<CourseItem>> = repository.getFavoriteList()
}