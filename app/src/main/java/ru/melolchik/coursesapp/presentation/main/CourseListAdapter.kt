package ru.melolchik.coursesapp.presentation.main

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import ru.melolchik.coursesapp.databinding.ItemholderCourseItemBinding
import ru.melolchik.coursesapp.domain.CourseItem
import ru.melolchik.coursesapp.util.TimeUtil

class CourseListAdapter : ListAdapter<CourseItem, CourseItemViewHolder>(CourseItemDiffCallback()) {

    var onCourseItemLikeChangeListener: ((CourseItem, Boolean) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseItemViewHolder {
        ///val layout = R.layout.itemholder_course_item
        val binding = ItemholderCourseItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false)
        return CourseItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CourseItemViewHolder, position: Int) {
        val binding = holder.binding
        val item = getItem(position)
        Log.d("MainFragment", "onBindViewHolder = $item")
        binding.imageCover.setImageResource(item.imageId)
        binding.titleTextView.text = item.title
        binding.descriptionTextView.text = item.description
        binding.rateTextView.text = item.rate

        val DATE_FORMAT = "dd MMMM yyyy"
        binding.dateTextView.text = TimeUtil.convertDate(item.startDate, DATE_FORMAT)
        binding.priceTextView.text = item.price
        binding.likedCheckBox.isChecked = item.hasLike
        binding.likedCheckBox.setOnCheckedChangeListener { button, value->
            Log.d("MainFragment ", "setOnCheckedChangeListener")
            onCourseItemLikeChangeListener?.invoke(item,value)

        }


    }
}