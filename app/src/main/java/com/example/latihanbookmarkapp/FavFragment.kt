
package com.example.latihanbookmarkapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.latihanbookmarkapp.Service.ApiService
import com.example.latihanbookmarkapp.adapter.SavedJobAdapter
import com.example.latihanbookmarkapp.`class`.SavedJobItem
import com.example.latihanbookmarkapp.databinding.FragmentFavBinding
import kotlinx.coroutines.launch
import org.json.JSONArray

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavBinding? = null
    private val binding get() = _binding!!

    // Untuk pengujian
    private val userId = 1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFavBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvFavorites.layoutManager =
            LinearLayoutManager(requireContext())

        getFavorites()
    }

    private fun getFavorites() {
        viewLifecycleOwner.lifecycleScope.launch {

            val result = ApiService.get(
                "api/Job/getFav/$userId"
            )

            if (!isAdded) return@launch

            if (result.succes) {

                val json = JSONArray(result.body ?: "[]")

                val favorites = (0 until json.length()).map { i ->
                    val obj = json.getJSONObject(i)

                    SavedJobItem(
                        id = obj.getInt("id"),
                        jobId = obj.getInt("jobId"),
                        title = obj.getString("title"),
                        companyName = obj.getString("companyName"),
                        location = obj.getString("location")
                    )
                }

                binding.tvEmpty.visibility =
                    if (favorites.isEmpty()) View.VISIBLE else View.GONE

                binding.rvFavorites.adapter = SavedJobAdapter(
                    favorites
                ) { job ->
                    deleteBookmark(job.id)
                }

            } else {
                Toast.makeText(
                    requireContext(),
                    result.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun deleteBookmark(savedJobId: Int) {
        viewLifecycleOwner.lifecycleScope.launch {

            val result = ApiService.delete(
                "api/Job/$savedJobId"
            )

            if (!isAdded) return@launch

            if (result.succes) {

                Toast.makeText(
                    requireContext(),
                    "Bookmark berhasil dihapus",
                    Toast.LENGTH_SHORT
                ).show()

                getFavorites()

            } else {

                Toast.makeText(
                    requireContext(),
                    result.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) {
            getFavorites()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
