package ru.melolchik.coursesapp.domain

import androidx.lifecycle.LiveData

interface CourseListRepository {
    fun getList() : LiveData<List<CourseItem>>
}