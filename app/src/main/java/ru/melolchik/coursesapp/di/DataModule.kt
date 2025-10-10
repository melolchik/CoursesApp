package ru.melolchik.coursesapp.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import ru.melolchik.coursesapp.data.CourseListRepositoryImpl
import ru.melolchik.coursesapp.data.network.NetworkFactory
import ru.melolchik.coursesapp.domain.CourseListRepository
import javax.inject.Singleton

@Module
interface DataModule {


    //@Binds
   // fun getNetworkFactory(impl : NetworkFactory) : NetworkFactory


}