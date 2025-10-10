package ru.melolchik.coursesapp.di

import android.app.Application
import dagger.BindsInstance
import dagger.Component
import ru.melolchik.coursesapp.data.network.NetworkFactory
import ru.melolchik.coursesapp.presentation.login.LoginActivity
import ru.melolchik.coursesapp.presentation.main.FavoriteFragment
import ru.melolchik.coursesapp.presentation.main.HomeFragment
import ru.melolchik.coursesapp.presentation.main.MainActivity

@ApplicationScope
@Component(modules = [DataModule::class, DomainModule::class, ViewModelModule::class])
interface ApplicationComponent {

    fun inject( activity: LoginActivity)

    fun inject( activity: MainActivity)

    fun inject( fragment: HomeFragment)

    fun inject( fragment: FavoriteFragment)

    @Component.Factory
    interface Factory {
        fun create(
            @BindsInstance
            application: Application,

            @BindsInstance
            networkFactory : NetworkFactory
        ): ApplicationComponent
    }
}