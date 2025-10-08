package ru.melolchik.coursesapp.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import ru.melolchik.coursesapp.data.CourseListRepositoryImpl
import ru.melolchik.coursesapp.data.mapper.CourseMapper
import ru.melolchik.coursesapp.data.network.NetworkFactory
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.domain.GetCourseListUseCase
import ru.melolchik.coursesapp.domain.HomeScreenState

class HomeViewModel : ViewModel() {

    private val mapper = CourseMapper()
    private val repository = CourseListRepositoryImpl(NetworkFactory,mapper)
    private val getCourseListUseCase = GetCourseListUseCase(repository)

//    private val _courseListLiveData  =  MutableLiveData<List<CourseItem>>()
//
//    val courseListLiveData : LiveData<List<CourseItem>> = _courseListLiveData
//
//    init {
//        viewModelScope.launch {
//            val list = getCourseListUseCase.getList()
//            _courseListLiveData.postValue(list)
//        }
//    }
//    val courseList : LiveData<List<CourseItem>>
//        get() = getCourseListUseCase.getList()

    val state: Flow<HomeScreenState> = getCourseListUseCase.getList()
        //.filter { it.isNotEmpty() }
        .map {
            if(it.isEmpty()){
                HomeScreenState.Empty as HomeScreenState
            }else {
                HomeScreenState.CourseList(it) as HomeScreenState
            }}
        .onStart {
            emit(HomeScreenState.Loading)
            Log.d("HomeViewModel", "onStart ")
        }
        .catch {
            Log.d("HomeViewModel", "catch $it")
        }
        .onEach {
            Log.d("HomeViewModel", "onEach")
        }
        .onCompletion {
            Log.d("HomeViewModel", "onCompletion $it")
        }
}

