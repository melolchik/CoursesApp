package ru.melolchik.coursesapp.domain

import androidx.lifecycle.LiveData

class GetCourseListUseCase(private val repository: CourseListRepository) {

    fun getList() : LiveData<List<CourseItem>> = repository.getList()
}