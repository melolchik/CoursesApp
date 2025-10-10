package ru.melolchik.coursesapp.di

import dagger.Module
import dagger.Provides
import ru.melolchik.coursesapp.data.CourseListRepositoryImpl
import ru.melolchik.coursesapp.domain.CourseListRepository

@Module
class DomainModule {

    @Provides
    fun getCourseListRepository(impl : CourseListRepositoryImpl) : CourseListRepository{
        return impl
    }
}