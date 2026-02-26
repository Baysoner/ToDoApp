package com.example.todoapp.presenter.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.data.entity.TaskEntity
import com.example.todoapp.data.entity.TaskStatus
import com.example.todoapp.databinding.ItemTaskBinding

class TaskAdapter(
    private val onEditClick: (TaskEntity) -> Unit,
    private val onNextStatusClick: (TaskEntity) -> Unit,
    private val onDeleteClick: (TaskEntity) -> Unit
) : ListAdapter<TaskEntity, TaskAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding, onEditClick, onNextStatusClick, onDeleteClick)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(
        private val binding: ItemTaskBinding,
        private val onEditClick: (TaskEntity) -> Unit,
        private val onNextStatusClick: (TaskEntity) -> Unit,
        private val onDeleteClick: (TaskEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(task: TaskEntity) {
            binding.taskTitle.text = task.title
            binding.taskDescription.text = task.description.ifBlank { null }
            binding.taskDescription.visibility =
                if (task.description.isNotBlank()) android.view.View.VISIBLE else android.view.View.GONE
            binding.statusText.text = statusText(task.status)
            binding.btnEdit.setOnClickListener { onEditClick(task) }
            binding.btnNextStatus.setOnClickListener { onNextStatusClick(task) }
            binding.btnDelete.setOnClickListener { onDeleteClick(task) }
        }

        private fun statusText(status: TaskStatus): String = when (status) {
            TaskStatus.TODO -> binding.root.context.getString(com.example.todoapp.R.string.status_todo)
            TaskStatus.IN_PROGRESS -> binding.root.context.getString(com.example.todoapp.R.string.status_in_progress)
            TaskStatus.DONE -> binding.root.context.getString(com.example.todoapp.R.string.status_done)
        }
    }

    private class DiffCallback : DiffUtil.ItemCallback<TaskEntity>() {
        override fun areItemsTheSame(old: TaskEntity, new: TaskEntity): Boolean = old.id == new.id
        override fun areContentsTheSame(old: TaskEntity, new: TaskEntity): Boolean = old == new
    }
}
