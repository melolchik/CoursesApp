package ru.melolchik.coursesapp.domain

sealed class HomeScreenState() {
    object Loading : HomeScreenState()
    class CourseList(val list: List<CourseItem>) : HomeScreenState()
    object Empty : HomeScreenState()
}