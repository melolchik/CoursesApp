package ru.melolchik.coursesapp.presentation

import android.app.Application
import kotlinx.coroutines.launch
import ru.melolchik.coursesapp.data.network.NetworkFactory
import ru.melolchik.coursesapp.di.DaggerApplicationComponent

class CoursesApplication : Application() {

    val daggerComponent by lazy {
        DaggerApplicationComponent.factory()
            .create(this, NetworkFactory)
    }

}