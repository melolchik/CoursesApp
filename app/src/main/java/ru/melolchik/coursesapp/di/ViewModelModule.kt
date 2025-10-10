package ru.melolchik.coursesapp.di

import androidx.lifecycle.ViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap
import ru.melolchik.coursesapp.presentation.login.LoginViewModel
import ru.melolchik.coursesapp.presentation.main.FavoriteViewModel
import ru.melolchik.coursesapp.presentation.main.HomeViewModel
import ru.melolchik.coursesapp.presentation.main.MainViewModel


@Module
interface ViewModelModule {

    @IntoMap
    @ViewModelKey(LoginViewModel::class)
    @Binds
    fun bindLoginViewModel(impl : LoginViewModel) : ViewModel

    @IntoMap
    @ViewModelKey(MainViewModel::class)
    @Binds
    fun bindMainViewModel(impl : MainViewModel) : ViewModel

    @IntoMap
    @ViewModelKey(HomeViewModel::class)
    @Binds
    fun bindHomeViewModel(impl : HomeViewModel) : ViewModel

    @IntoMap
    @ViewModelKey(FavoriteViewModel::class)
    @Binds
    fun bindFavoriteViewModel(impl : FavoriteViewModel) : ViewModel

}