package ru.melolchik.coursesapp.domain

import javax.inject.Inject

class ChangeLikeUseCase @Inject constructor(private val repository: CourseListRepository) {

    fun changeLikeForItem(item : CourseItem, hasLike : Boolean) = repository.changeLikeForItem(item,hasLike)
}