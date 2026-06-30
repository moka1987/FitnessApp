package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.appcompat.app.AppCompatDelegate
import com.example.fitpath.viewmodel.MainViewModel
import com.example.fitpath.databinding.FragmentFrequencyBinding

import com.example.fitpath.notification.NotificationHelper

class FrequencyFragment : Fragment(R.layout.fragment_frequency) {

    private var _binding: FragmentFrequencyBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentFrequencyBinding.bind(view)

        setupSlider()

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        binding.btnNext.setOnClickListener {
            val frequency = binding.frequencySlider.value.toInt()
            viewModel.updateProgress { it.copy(workoutFrequency = frequency) }
            NotificationHelper.scheduleWorkouts(requireContext(), frequency)
            findNavController().navigate(R.id.action_frequencyFragment_to_levelFragment)
        }

        updateThemeButtonText()
    }

    private fun setupSlider() {
        binding.frequencySlider.addOnChangeListener { _, value, _ ->
            val frequency = value.toInt()
            binding.tvFrequencyNumber.text = frequency.toString()
            binding.tvFrequencyLabel.text = getString(R.string.times_per_week, frequency)
            
            // Dynamic description
            binding.tvFrequencyDescription.text = when (frequency) {
                1, 2 -> "I want to start slowly"
                3, 4 -> "I enjoy workout as a part of my lifestyle"
                5, 6 -> "I am very active and want to train hard"
                7 -> "I want to train every day!"
                else -> ""
            }
        }
    }

    private fun toggleTheme() {
        val mode = if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            AppCompatDelegate.MODE_NIGHT_NO
        } else {
            AppCompatDelegate.MODE_NIGHT_YES
        }
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    private fun updateThemeButtonText() {
        val isNightMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
        binding.tvThemeMode.text = if (isNightMode) "Dark Mode" else "Light Mode"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}