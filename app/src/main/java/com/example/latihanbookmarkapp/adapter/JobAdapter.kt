package com.example.latihanbookmarkapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.latihanbookmarkapp.`class`.JobItem
import com.example.latihanbookmarkapp.databinding.ItemJobBinding

class JobAdapter (
    private  var jobList: List<JobItem>,
    private val onBookClick: (JobItem) -> Unit
): RecyclerView.Adapter<JobAdapter.ViewHolder> (){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemJobBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        var job = jobList[position]
        holder.binding.tvTitle.text = job.title
        holder.binding.tvLocation.text = job.location
        holder.binding.tvCompany.text = job.companyName

        holder.binding.btnBookmark.text =
            if(job.isSaved) "Tersimpan" else "YAHAHAHA"

        holder.binding.btnBookmark.setOnClickListener {
            onBookClick(job)
        }
    }

    override fun getItemCount(): Int {
        return jobList.size
    }

    class ViewHolder(
        val binding: ItemJobBinding
    ): RecyclerView.ViewHolder(binding.root)
}