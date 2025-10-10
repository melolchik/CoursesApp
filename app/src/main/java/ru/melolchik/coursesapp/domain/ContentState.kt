package ru.melolchik.coursesapp.domain

sealed class ContentState() {
    object Loading : ContentState()
    class List(val list: kotlin.collections.List<CourseItem>) : ContentState()
    object Empty : ContentState()
    //class ErrorState(val message : String) : ContentState()
}