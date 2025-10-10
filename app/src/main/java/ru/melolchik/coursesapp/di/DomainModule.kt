package ru.melolchik.coursesapp.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import ru.melolchik.coursesapp.data.CourseListRepositoryImpl
import ru.melolchik.coursesapp.data.CoursesNetworkDataSourceImpl
import ru.melolchik.coursesapp.domain.CourseListRepository


@Module
interface DomainModule {

    @ApplicationScope
    @Binds
    fun getCourseListRepository(impl : CourseListRepositoryImpl) : CourseListRepository

    @ApplicationScope
    @Binds
    fun getCoursesNetworkDataSource(impl : CoursesNetworkDataSourceImpl) : CoursesNetworkDataSource
}