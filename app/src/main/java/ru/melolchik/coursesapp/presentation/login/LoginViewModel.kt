package ru.melolchik.coursesapp.presentation.login

import android.app.Activity
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_SINGLE_TOP
import android.net.Uri
import android.text.TextUtils
import android.util.Log
import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import javax.inject.Inject


class LoginViewModel @Inject constructor() : ViewModel() {

    private val _dataValidationState = MutableLiveData<Boolean>(false)

    val dataValidationState: LiveData<Boolean>
        get() = _dataValidationState

    private val _shouldOpenMainScreen = MutableLiveData<Unit>()


    val shouldOpenMainScreen: LiveData<Unit>
        get() = _shouldOpenMainScreen

    var email: String = ""
        set(value) {
            field = value
            checkData()
        }
    var password: String = ""
        set(value) {
            field = value
            checkData()
        }

    fun clickOnLoginButton(activity: Activity) {
        _shouldOpenMainScreen.value = Unit
    }

    fun openVkLink(activity: Activity) {

        val link = "https://vk.com/"
        openLink(activity, link)
    }

    fun openOkLink(activity: Activity) {
        val link = "https://ok.ru/"
        openLink(activity, link)
    }

    private fun checkData() {
        Log.d("LoginViewModel", "email = $email pass = $password")
        _dataValidationState.value = (isEmailValid() && isPasswordValid())
    }

    private fun isEmailValid(): Boolean {
        if (email.isEmpty()) return false

        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun isPasswordValid(): Boolean {
        return !password.isEmpty()
    }

    private fun openLink(activity: Activity, url: String) {

        if (TextUtils.isEmpty(url)) return
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        intent.flags = FLAG_ACTIVITY_SINGLE_TOP
        activity.startActivity(intent)

    }
}