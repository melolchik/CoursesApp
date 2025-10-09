package ru.melolchik.coursesapp.presentation.login

import android.text.InputFilter
import android.text.Spanned
import android.util.Patterns
import java.util.regex.Pattern


class EmailFormatInputFilter() : InputFilter {

    private val pattern: Pattern = Patterns.EMAIL_ADDRESS


    override fun filter(
        source: CharSequence?,
        start: Int,
        end: Int,
        dest: Spanned,
        dstart: Int,
        dend: Int
    ): CharSequence? {

        val input =
            dest.subSequence(0, dstart).toString() + source + dest.subSequence(dend, dest.length)

        if (isRightFormat(input)) {
            return null
        }

        return ""
    }

    private fun isRightFormat(input: String): Boolean {

        val matcher = pattern.matcher(input)
        if (!matcher.matches()) {
            // It does not match partially too
            if (!matcher.hitEnd()) {
                return false
            }
        }

        return true
    }
}