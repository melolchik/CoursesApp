package ru.melolchik.coursesapp.data

import android.util.Log
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.melolchik.coursesapp.data.mapper.CourseMapper
import ru.melolchik.coursesapp.di.ApplicationScope
import ru.melolchik.coursesapp.di.CoursesNetworkDataSource
import ru.melolchik.coursesapp.domain.ContentState
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.domain.CourseListRepository
import javax.inject.Inject

@ApplicationScope
class CourseListRepositoryImpl @Inject constructor(
    val networkDataSource: CoursesNetworkDataSource,
    val mapper: CourseMapper,
//    val dispatcher: CoroutineDispatcher,
//    @ApplicationScope private val scope: CoroutineScope
) : CourseListRepository {

    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        {
            Log.d(TAG, "CoroutineExceptionHandler catch $throwable")
        }
    }
    val coroutineScope = CoroutineScope(Dispatchers.Default + exceptionHandler)
    private val contentState = MutableStateFlow<List<CourseItem>>(emptyList())

    init {
        coroutineScope.launch {
            withContext(Dispatchers.IO) {
                val list = networkDataSource.loadList()
                Log.d(TAG, "loading = ")
                val result = mapper.mapContentDtoToCourseItemList(list)
                contentState.emit(result)
            }
        }

    }

    override fun getList() = flow<List<CourseItem>> {
        contentState.collect {
            emit(value = it)
        }
    }

    override fun getFavoriteList() = flow<List<CourseItem>> {
        contentState.map { it.filter { item -> item.hasLike } }.collect {
            emit(value = it)
        }
        //return getList().map { it.filter { item ->  item.hasLike } }
    }


    override fun changeLikeForItem(item: CourseItem, hasLike: Boolean) {

        coroutineScope.launch {
            //withContext(Dispatchers.Main) {
            val list = contentState.value.toMutableList()
            list.replaceAll {
                if (it.id == item.id) {
                    it.copy(hasLike = hasLike)
                } else
                    it
            }
            Log.d(TAG, "new data emit")
            contentState.emit(list.toList())
            // }
        }
    }

    companion object {
        const val TAG = "CourseListRepositoryImpl"
    }

}