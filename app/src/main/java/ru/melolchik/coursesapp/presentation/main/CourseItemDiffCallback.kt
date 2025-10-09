package ru.melolchik.coursesapp.presentation.main

import androidx.recyclerview.widget.DiffUtil
import ru.melolchik.coursesapp.domain.CourseItem

class CourseItemDiffCallback : DiffUtil.ItemCallback<CourseItem>() {
    override fun areItemsTheSame(oldItem: CourseItem, newItem: CourseItem): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: CourseItem, newItem: CourseItem): Boolean {
        return oldItem == newItem
    }
}