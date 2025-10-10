package ru.melolchik.coursesapp.presentation.main

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import ru.melolchik.coursesapp.databinding.FragmentFavoriteBinding
import ru.melolchik.coursesapp.domain.ContentState
import ru.melolchik.coursesapp.presentation.CoursesApplication
import ru.melolchik.coursesapp.presentation.ViewModelFactory
import ru.melolchik.coursesapp.presentation.main.HomeViewModel.Companion.TAG
import javax.inject.Inject

class FavoriteFragment: Fragment() {

    private var _binding : FragmentFavoriteBinding? = null
    private val binding : FragmentFavoriteBinding
        get() = _binding ?: throw RuntimeException("FragmentFavoriteBinding = null")

    @Inject
    lateinit var viewModelFactory : ViewModelFactory

    private val daggerComponent by lazy {
        (this.requireActivity().application as CoursesApplication).daggerComponent
    }

    private lateinit var coursesListAdapter: CourseListAdapter

    private val viewModel: FavoriteViewModel by lazy {
        ViewModelProvider(this, viewModelFactory)[FavoriteViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFavoriteBinding.inflate(inflater,container,false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        daggerComponent.inject(this)
        setupRecyclerView()
        observeData()
    }

    private fun setupRecyclerView() {
        val recyclerView = binding.coursesRecyclerView
        with(recyclerView) {
            coursesListAdapter = CourseListAdapter()
            adapter = coursesListAdapter
            addItemDecoration(AlignmentItemDecoration(context = this.context))
        }
        coursesListAdapter.onCourseItemLikeChangeListener = { item, value ->
            Log.d(TAG, "changeLikeForItem $item hasLike = $value")
            viewModel.changeLikeForItem(item,value)
        }

    }

    private fun observeData() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED) {
                viewModel.state.collect {
                    when (it) {
                        is ContentState.List -> {
                            binding.coursesRecyclerView.visibility = View.VISIBLE
                            binding.progressBar.visibility = View.GONE
                            binding.emptyTextView.visibility = View.GONE
                            coursesListAdapter.submitList(it.list)
                        }

                        ContentState.Empty -> {
                            binding.coursesRecyclerView.visibility = View.GONE
                            binding.progressBar.visibility = View.GONE
                            binding.emptyTextView.visibility = View.VISIBLE
                        }
                        ContentState.Loading -> {
                            binding.coursesRecyclerView.visibility = View.GONE
                            binding.progressBar.visibility = View.VISIBLE
                            binding.emptyTextView.visibility = View.GONE
                        }
                    }
                }
            }
        }
    }
}