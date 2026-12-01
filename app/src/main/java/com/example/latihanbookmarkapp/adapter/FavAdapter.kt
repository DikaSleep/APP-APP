package com.example.latihanbookmarkapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.latihanbookmarkapp.`class`.SavedJobItem
import com.example.latihanbookmarkapp.databinding.ItemJobBinding

class SavedJobAdapter(
    private val jobs: List<SavedJobItem>,
    private val onDeleteClick: (SavedJobItem) -> Unit
) : RecyclerView.Adapter<SavedJobAdapter.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = ItemJobBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val job = jobs[position]

        holder.binding.tvTitle.text = job.title
        holder.binding.tvCompany.text = job.companyName
        holder.binding.tvLocation.text = job.location

        holder.binding.btnBookmark.text = "Hapus"

        holder.binding.btnBookmark.setOnClickListener {
            onDeleteClick(job)
        }
    }

    override fun getItemCount(): Int = jobs.size

    class ViewHolder(
        val binding: ItemJobBinding
    ) : RecyclerView.ViewHolder(binding.root)
}
