package ru.melolchik.coursesapp.domain

import androidx.lifecycle.LiveData

class GetCourseListUseCase(private val repository: CourseListRepository) {

    suspend fun getList() : List<CourseItem> = repository.getList()
}