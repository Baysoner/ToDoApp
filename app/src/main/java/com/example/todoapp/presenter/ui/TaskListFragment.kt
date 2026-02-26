package com.example.todoapp.presenter.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.R
import com.example.todoapp.di.appComponent
import com.example.todoapp.presenter.viewmodel.TaskListViewModel
import dev.androidbroadcast.vbpd.viewBinding
import com.example.todoapp.databinding.FragmentTaskListBinding

class TaskListFragment : Fragment(R.layout.fragment_task_list) {

    private val binding: FragmentTaskListBinding by viewBinding(FragmentTaskListBinding::bind)

    private val viewModel: TaskListViewModel by viewModels {
        requireContext().appComponent().viewModelFactory()
    }

    private val adapter = TaskAdapter(
        onEditClick = { task -> navigateToEdit(task.id) },
        onNextStatusClick = { task -> viewModel.changeStatus(task) },
        onDeleteClick = { task -> viewModel.deleteTask(task) }
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerTasks.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerTasks.adapter = adapter
        binding.btnAdd.setOnClickListener {
            findNavController().navigate(
                R.id.action_task_list_to_create_edit,
                android.os.Bundle().apply { putInt("taskId", -1) }
            )
        }
        viewModel.tasks.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list ?: emptyList())
        }
    }

    private fun navigateToEdit(taskId: Long) {
        findNavController().navigate(
            R.id.action_task_list_to_create_edit,
            android.os.Bundle().apply { putInt("taskId", taskId.toInt()) }
        )
    }
}
