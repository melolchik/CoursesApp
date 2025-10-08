package ru.melolchik.coursesapp.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ru.melolchik.coursesapp.data.CourseListRepositoryImpl
import ru.melolchik.coursesapp.data.mapper.CourseMapper
import ru.melolchik.coursesapp.data.network.NetworkFactory
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.domain.GetCourseListUseCase

class HomeViewModel : ViewModel() {

    private val mapper = CourseMapper()
    private val repository = CourseListRepositoryImpl(NetworkFactory,mapper)
    private val getCourseListUseCase = GetCourseListUseCase(repository)

    private val _courseListLiveData  =  MutableLiveData<List<CourseItem>>()

    val courseListLiveData : LiveData<List<CourseItem>> = _courseListLiveData

    init {
        viewModelScope.launch {
            val list = getCourseListUseCase.getList()
            _courseListLiveData.postValue(list)
        }
    }
//    val courseList : LiveData<List<CourseItem>>
//        get() = getCourseListUseCase.getList()
}

