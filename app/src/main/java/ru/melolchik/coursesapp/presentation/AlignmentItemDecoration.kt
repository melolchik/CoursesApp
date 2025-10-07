package ru.melolchik.coursesapp.presentation

import android.content.Context
import android.graphics.Rect
import android.util.Log
import android.view.View
import androidx.annotation.DimenRes
import androidx.recyclerview.widget.RecyclerView
import ru.melolchik.coursesapp.R


class AlignmentItemDecoration(val context : Context,
                              @DimenRes val horizontalPaddingDp : Int = R.dimen.course_list_padding,
                              @DimenRes val verticalPaddingDp : Int = R.dimen.course_list_padding) :
    RecyclerView.ItemDecoration() {
    private val horizontalPaddingInPixel = getDimensionPixelSize(horizontalPaddingDp);
    private val verticalPaddingInPixel = getDimensionPixelSize(verticalPaddingDp);

    fun getDimensionPixelSize(id: Int): Int {
        return context.resources.getDimensionPixelSize(id)
    }

    override fun getItemOffsets(
        outRect: Rect, view: View, parent: RecyclerView,
        state: RecyclerView.State
    ) {
        super.getItemOffsets(outRect, view, parent, state)
        val parentWidth = parent.width
        outRect.left = horizontalPaddingInPixel
        outRect.right = horizontalPaddingInPixel
        outRect.top = verticalPaddingInPixel
        outRect.bottom = 0

        //val position = parent.getChildAdapterPosition(view)
        val position =
            (view.layoutParams as RecyclerView.LayoutParams).viewAdapterPosition

        val count = parent.adapter?.itemCount ?: 0
        if(position == count - 1){
            outRect.bottom = verticalPaddingInPixel
        }

    }
}