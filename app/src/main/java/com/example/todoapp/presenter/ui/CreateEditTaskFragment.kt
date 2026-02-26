package com.example.todoapp.presenter.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.todoapp.R
import com.example.todoapp.data.entity.TaskStatus
import com.example.todoapp.databinding.FragmentCreateEditTaskBinding
import com.example.todoapp.di.appComponent
import com.example.todoapp.presenter.viewmodel.CreateEditTaskViewModel
import dev.androidbroadcast.vbpd.viewBinding

class CreateEditTaskFragment : Fragment(R.layout.fragment_create_edit_task) {

    private val binding: FragmentCreateEditTaskBinding by viewBinding(FragmentCreateEditTaskBinding::bind)

    private val viewModel: CreateEditTaskViewModel by viewModels {
        requireContext().appComponent().viewModelFactory()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val taskId = (arguments?.getInt("taskId", -1) ?: -1).toLong()
        val isEdit = taskId > 0L
        if (isEdit) {
            binding.titleText.text = getString(R.string.edit_task_title)
            binding.btnDelete.visibility = View.VISIBLE
            viewModel.loadTask(taskId)
            binding.btnDelete.setOnClickListener { viewModel.deleteTask(taskId) }
        } else {
            binding.btnDelete.visibility = View.GONE
            binding.radioTodo.isChecked = true
        }
        viewModel.task.observe(viewLifecycleOwner) { task ->
            task?.let {
                binding.etTitle.setText(it.title)
                binding.etDescription.setText(it.description)
                when (it.status) {
                    TaskStatus.TODO -> binding.radioTodo.isChecked = true
                    TaskStatus.IN_PROGRESS -> binding.radioInProgress.isChecked = true
                    TaskStatus.DONE -> binding.radioDone.isChecked = true
                }
            }
        }
        viewModel.saveResult.observe(viewLifecycleOwner) { result ->
            if (result == null) return@observe
            when (result) {
                is CreateEditTaskViewModel.SaveResult.Success,
                is CreateEditTaskViewModel.SaveResult.Deleted -> {
                    viewModel.clearSaveResult()
                    val navController = (activity?.supportFragmentManager?.findFragmentById(R.id.nav_host_fragment) as? NavHostFragment)?.navController
                    viewLifecycleOwner.lifecycleScope.launch {
                        delay(200)
                        navController?.popBackStack()
                    }
                }
                is CreateEditTaskViewModel.SaveResult.Error -> {
                    viewModel.clearSaveResult()
                }
            }
        }
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text?.toString()?.trim() ?: ""
            val description = binding.etDescription.text?.toString()?.trim() ?: ""
            val status = when (binding.radioStatus.checkedRadioButtonId) {
                R.id.radio_todo -> TaskStatus.TODO
                R.id.radio_in_progress -> TaskStatus.IN_PROGRESS
                else -> TaskStatus.DONE
            }
            if (isEdit && taskId > 0L) {
                viewModel.updateTask(taskId, title, description, status)
            } else {
                viewModel.createTask(title, description)
            }
        }
    }
}
