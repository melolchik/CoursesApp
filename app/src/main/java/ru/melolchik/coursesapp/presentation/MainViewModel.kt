package ru.melolchik.coursesapp.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import ru.melolchik.coursesapp.data.CourseListRepositoryImpl
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.domain.CourseListRepository
import ru.melolchik.coursesapp.domain.GetCourseListUseCase

class MainViewModel : ViewModel() {

    private val repository = CourseListRepositoryImpl()
    private val getCourseListUseCase = GetCourseListUseCase(repository)

    val courseList : LiveData<List<CourseItem>>
        get() = getCourseListUseCase.getList()
}

