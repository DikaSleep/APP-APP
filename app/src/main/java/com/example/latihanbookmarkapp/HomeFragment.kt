package com.example.latihanbookmarkapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.latihanbookmarkapp.Service.ApiService
import com.example.latihanbookmarkapp.adapter.JobAdapter
import com.example.latihanbookmarkapp.`class`.JobItem
import com.example.latihanbookmarkapp.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject

class HomeFragment : Fragment (){
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!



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

        binding.rvJobs.layoutManager = LinearLayoutManager(requireContext())

        get()

    }

    private fun get(){
        lifecycleScope.launch {
            var result = ApiService.get("api/Job/jobs")

            if(result.succes){
                val json = JSONArray(result.body ?: "")

                val jobs = (0 until json.length()).map { i ->
                    val obj = json.getJSONObject(i)

                    JobItem(
                        id = obj.getInt("id"),
                        title = obj.getString("title"),
                        companyName = obj.getString("companyName"),
                        location = obj.getString("location"),
                        isSaved = obj.optBoolean("isSaved", false)
                    )
                }

                binding.rvJobs.adapter = JobAdapter(jobs) { jobs ->
                    saveBookmark(jobs.id)
                }


                }else{
                Toast.makeText(requireContext(), "Gagal", Toast.LENGTH_SHORT).show()
            }
            }
        }

    private fun saveBookmark(jobId: Int) {
        val json = JSONObject().apply {
            put("jobId", jobId)
        }
        lifecycleScope.launch {
            val result = ApiService.post(
                "api/Job/saveBook/$jobId/$userId",
                null
            )

            if (result.succes) {
                Toast.makeText(
                    requireContext(),
                    result.message,
                    Toast.LENGTH_SHORT
                ).show()

                get()

            } else {
                Toast.makeText(
                    requireContext(),
                    result.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
    }

