package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.appcompat.app.AppCompatDelegate
import com.example.fitpath.model.UserProgress
import com.example.fitpath.viewmodel.MainViewModel
import com.example.fitpath.databinding.FragmentBirthYearBinding
import java.util.Calendar

class BirthYearFragment : Fragment(R.layout.fragment_birth_year) {

    private var _binding: FragmentBirthYearBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentBirthYearBinding.bind(view)

        setupYearPicker()

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        binding.btnNext.setOnClickListener {
            viewModel.updateProgress { it.copy(birthYear = binding.yearPicker.value) }
            findNavController().navigate(R.id.action_birthYearFragment_to_heightFragment)
        }

        updateThemeButtonText()
    }

    private fun setupYearPicker() {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        binding.yearPicker.minValue = currentYear - 100
        binding.yearPicker.maxValue = currentYear - 10
        binding.yearPicker.value = 1995 // Default value from design
        
        // Wrap selector wheel
        binding.yearPicker.wrapSelectorWheel = false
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