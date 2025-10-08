package ru.melolchik.coursesapp.presentation

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.navigation.NavigationBarView
import com.google.android.material.navigation.NavigationBarView.*
import ru.melolchik.coursesapp.R
import ru.melolchik.coursesapp.databinding.ActivityMainBinding
import ru.melolchik.coursesapp.domain.FavoriteState
import ru.melolchik.coursesapp.domain.HomeState
import ru.melolchik.coursesapp.domain.ProfileState

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var viewModel: MainViewModel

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

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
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