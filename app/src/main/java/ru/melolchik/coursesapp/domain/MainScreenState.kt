package ru.melolchik.coursesapp.domain

sealed class MainScreenState()

object HomeState : MainScreenState()
object FavoriteState : MainScreenState()
object ProfileState : MainScreenState()