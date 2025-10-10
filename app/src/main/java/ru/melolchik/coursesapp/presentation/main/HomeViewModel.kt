package ru.melolchik.coursesapp.presentation.main

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import ru.melolchik.coursesapp.domain.GetCourseListUseCase
import ru.melolchik.coursesapp.domain.HomeScreenState
import javax.inject.Inject

class HomeViewModel @Inject constructor(
    private val getCourseListUseCase : GetCourseListUseCase) : ViewModel() {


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

