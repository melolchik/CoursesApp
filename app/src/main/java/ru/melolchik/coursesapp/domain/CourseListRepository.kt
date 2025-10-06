package ru.melolchik.coursesapp.domain

import androidx.lifecycle.LiveData

public interface CourseListRepository {
    suspend fun getList() : List<CourseItem>
}