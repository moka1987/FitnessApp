package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.fitpath.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnStartWeek1.setOnClickListener {
            val bundle = Bundle().apply {
                putInt("dayId", 1)
            }
            findNavController().navigate(R.id.action_homeFragment_to_workoutDetailFragment, bundle)
        }
        
        // Additional logic for progress and task interaction can be added here
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}