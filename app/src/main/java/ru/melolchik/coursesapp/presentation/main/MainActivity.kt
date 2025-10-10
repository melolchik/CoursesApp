package ru.melolchik.coursesapp.presentation.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import ru.melolchik.coursesapp.R
import ru.melolchik.coursesapp.databinding.ActivityMainBinding
import ru.melolchik.coursesapp.domain.FavoriteState
import ru.melolchik.coursesapp.domain.HomeState
import ru.melolchik.coursesapp.domain.ProfileState
import ru.melolchik.coursesapp.presentation.CoursesApplication
import ru.melolchik.coursesapp.presentation.ViewModelFactory
import javax.inject.Inject

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    @Inject
    lateinit var viewModelFactory : ViewModelFactory
    private val daggerComponent by lazy {
        (application as CoursesApplication).daggerComponent
    }


    private val viewModel: MainViewModel by lazy {
        ViewModelProvider(this,viewModelFactory)[MainViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(this.layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        daggerComponent.inject(this)
        initBottomNavMenu()
        viewModel.state.observe(this) { screenState ->
            when(screenState){
                FavoriteState -> launchFragment(FavoriteFragment())
                HomeState -> launchFragment(HomeFragment())
                ProfileState -> launchFragment(ProfileFragment())
            }

        }

    }

    fun initBottomNavMenu() {
        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            val menuItemId = item.itemId
            when (menuItemId) {
                R.id.menu_item_home -> viewModel.changeState(HomeState)
                R.id.menu_item_favorite -> viewModel.changeState(FavoriteState)
                R.id.menu_item_profile -> viewModel.changeState(ProfileState)
                else -> {}
            }
            true
        }

    }

    private fun launchFragment(fragment: Fragment) {

        //remove fragment
        supportFragmentManager.popBackStack()
        supportFragmentManager.beginTransaction()
            .replace(R.id.content_container, fragment)
            //.addToBackStack(null)
            .commit()
    }
}