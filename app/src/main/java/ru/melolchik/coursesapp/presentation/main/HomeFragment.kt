package ru.melolchik.coursesapp.presentation.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import ru.melolchik.coursesapp.databinding.FragmentHomeBinding
import ru.melolchik.coursesapp.domain.HomeScreenState
import ru.melolchik.coursesapp.presentation.CoursesApplication
import ru.melolchik.coursesapp.presentation.ViewModelFactory
import javax.inject.Inject

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding: FragmentHomeBinding
        get() = _binding ?: throw RuntimeException("FragmentHomeBinding = null")

    @Inject
    lateinit var viewModelFactory : ViewModelFactory

    private val daggerComponent by lazy {
        (this.requireActivity().application as CoursesApplication).daggerComponent
    }
    private lateinit var coursesListAdapter: CourseListAdapter
    private val viewModel: HomeViewModel by lazy {
        ViewModelProvider(this, viewModelFactory)[HomeViewModel::class.java]
    }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)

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

    }

    private fun observeData() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED) {
                viewModel.state.collect {
                    when (it) {
                        is HomeScreenState.CourseList -> {
                            binding.coursesRecyclerView.visibility = View.VISIBLE
                            binding.progressBar.visibility = View.GONE
                            binding.emptyTextView.visibility = View.GONE
                            coursesListAdapter.submitList(it.list)
                        }

                        HomeScreenState.Empty -> {
                            binding.coursesRecyclerView.visibility = View.GONE
                            binding.progressBar.visibility = View.GONE
                            binding.emptyTextView.visibility = View.VISIBLE
                        }
                        HomeScreenState.Loading -> {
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