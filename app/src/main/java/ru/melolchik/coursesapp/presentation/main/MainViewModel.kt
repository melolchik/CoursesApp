package ru.melolchik.coursesapp.presentation.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import ru.melolchik.coursesapp.domain.HomeState
import ru.melolchik.coursesapp.domain.MainScreenState
import javax.inject.Inject

class MainViewModel @Inject constructor() : ViewModel() {

    private val _state : MutableLiveData<MainScreenState> = MutableLiveData(HomeState)

    val state : LiveData<MainScreenState> = _state

    fun changeState(state: MainScreenState){
        _state.value = state
    }
}