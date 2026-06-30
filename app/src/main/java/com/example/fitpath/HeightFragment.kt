package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.appcompat.app.AppCompatDelegate
import com.example.fitpath.viewmodel.MainViewModel
import com.example.fitpath.databinding.FragmentHeightBinding

class HeightFragment : Fragment(R.layout.fragment_height) {

    private var _binding: FragmentHeightBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }
    private var isMetric = true

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHeightBinding.bind(view)

        setupHeightPicker()
        setupUnitToggle()

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        binding.btnNext.setOnClickListener {
            val height = if (isMetric) binding.heightPicker.value else (binding.heightPicker.value * 30.48).toInt()
            viewModel.updateProgress { it.copy(height = height) }
            findNavController().navigate(R.id.action_heightFragment_to_weightFragment)
        }

        updateThemeButtonText()
    }

    private fun setupHeightPicker() {
        binding.heightPicker.minValue = 100
        binding.heightPicker.maxValue = 250
        binding.heightPicker.value = 175
        binding.heightPicker.wrapSelectorWheel = false

        binding.heightPicker.setOnValueChangedListener { _, _, newVal ->
            binding.tvHeightValue.text = newVal.toString()
        }
    }

    private fun setupUnitToggle() {
        binding.tvCm.setOnClickListener {
            if (!isMetric) {
                isMetric = true
                updateUnitUI()
            }
        }

        binding.tvFt.setOnClickListener {
            if (isMetric) {
                isMetric = false
                updateUnitUI()
            }
        }
    }

    private fun updateUnitUI() {
        val selectedColor = ContextCompat.getColor(requireContext(), R.color.white)
        val unselectedColor = ContextCompat.getColor(requireContext(), R.color.text_secondary)
        val selectedBg = ContextCompat.getDrawable(requireContext(), R.drawable.bg_unit_selected)

        if (isMetric) {
            binding.tvCm.background = selectedBg
            binding.tvCm.setTextColor(selectedColor)
            binding.tvFt.background = null
            binding.tvFt.setTextColor(unselectedColor)
            binding.tvUnitLabel.text = "cm"
            
            // Adjust picker for cm
            binding.heightPicker.minValue = 100
            binding.heightPicker.maxValue = 250
            binding.heightPicker.value = 175
            binding.tvHeightValue.text = "175"
        } else {
            binding.tvFt.background = selectedBg
            binding.tvFt.setTextColor(selectedColor)
            binding.tvCm.background = null
            binding.tvCm.setTextColor(unselectedColor)
            binding.tvUnitLabel.text = "ft"

            // Adjust picker for ft (approximate)
            binding.heightPicker.minValue = 3
            binding.heightPicker.maxValue = 8
            binding.heightPicker.value = 5
            binding.tvHeightValue.text = "5"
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