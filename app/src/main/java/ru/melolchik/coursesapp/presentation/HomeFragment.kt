package ru.melolchik.coursesapp.presentation

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import ru.melolchik.coursesapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding : FragmentHomeBinding? = null
    private val binding : FragmentHomeBinding
        get() = _binding ?: throw RuntimeException("FragmentHomeBinding = null")

    private lateinit var coursesListAdapter: CourseListAdapter
    private lateinit var viewModel: HomeViewModel


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater,container,false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        setupRecyclerView()
        viewModel.courseListLiveData.observe(viewLifecycleOwner){
            Log.d("MainFragment", "Observe item list = $it")
            coursesListAdapter.submitList(it)
        }
    }

    private fun setupRecyclerView() {
        val recyclerView = binding.coursesRecyclerView
        with(recyclerView) {
            coursesListAdapter = CourseListAdapter()
            adapter = coursesListAdapter
            addItemDecoration(AlignmentItemDecoration(context = this.context))
//
//            val list = mutableListOf<CourseItem>().apply {
//                repeat(20){
//                    add(CourseItem(it))
//                }
//            }
//            coursesListAdapter.submitList(list.toList())
        }

    }
}