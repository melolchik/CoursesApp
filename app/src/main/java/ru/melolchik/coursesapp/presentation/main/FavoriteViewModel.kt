package ru.melolchik.coursesapp.presentation.main

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import ru.melolchik.coursesapp.domain.ChangeLikeUseCase
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.domain.ContentState
import ru.melolchik.coursesapp.domain.GetFavoriteCourseListUseCase
import javax.inject.Inject

class FavoriteViewModel @Inject constructor(
    private val getFavoriteCourseListUseCase: GetFavoriteCourseListUseCase,
    private val changeLikeUseCase: ChangeLikeUseCase) : ViewModel() {


    val state: Flow<ContentState> = getFavoriteCourseListUseCase.getList()
        //.filter { it.isNotEmpty() }
        .map {
            Log.d(TAG, "map ")
            if(it.isEmpty()){
                ContentState.Empty as ContentState
            }else {
                ContentState.List(it) as ContentState
            }}
        .onStart {
            emit(ContentState.Loading)
            Log.d(TAG, "onStart ")
        }
        .catch {
            Log.d(TAG, "catch $it")
        }
        .onEach {
            Log.d(TAG, "onEach")
        }
        .onCompletion {
            Log.d(TAG, "onCompletion $it")
        }

    fun changeLikeForItem(item : CourseItem, hasLike : Boolean)  {
        Log.d(TAG, "changeLikeForItem $item hasLike = $hasLike")
        changeLikeUseCase.changeLikeForItem(item,hasLike)
    }

    companion object{
        const val TAG = "FavoriteViewModel"
    }
}

