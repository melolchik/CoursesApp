package ru.melolchik.coursesapp.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.domain.CourseListRepository

class CourseListRepositoryImpl : CourseListRepository {

    private val _courseListLiveData = MutableLiveData<List<CourseItem>>()
    private val courseListLiveData : LiveData<List<CourseItem>> = _courseListLiveData

    init {
        val list = mutableListOf<CourseItem>().apply {
            repeat(20){
                add(CourseItem(it))
            }
        }
        _courseListLiveData.value = list
    }
    override fun getList(): LiveData<List<CourseItem>> {
        return courseListLiveData
    }
}