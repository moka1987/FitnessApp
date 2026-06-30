package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.appcompat.app.AppCompatDelegate
import com.example.fitpath.model.UserProgress
import com.example.fitpath.databinding.FragmentWeightBinding
import com.example.fitpath.viewmodel.MainViewModel
import kotlin.math.pow

class WeightFragment : Fragment(R.layout.fragment_weight) {

    private var _binding: FragmentWeightBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }
    
    private var isMetric = true
    private var currentWeightKg = 74.0
    private var userHeightCm = 175.0 

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentWeightBinding.bind(view)

        setupWeightPicker()
        setupUnitToggle()
        updateBmi()

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        binding.btnNext.setOnClickListener {
            saveAndNavigate()
        }

        updateThemeButtonText()
    }

    private fun saveAndNavigate() {
        if (findNavController().currentDestination?.id != R.id.weightFragment) return
        
        binding.btnNext.isEnabled = false
        val bmi = (currentWeightKg / (userHeightCm / 100.0).pow(2)).toFloat()
        
        // Update Room using ViewModel incrementally
        viewModel.updateProgress { 
            it.copy(
                weight = currentWeightKg.toInt(),
                bmi = bmi
            )
        }

        // Play Lottie celebration if BMI is healthy
        if (bmi in 18.5..25.0) {
            // binding.lottieCelebration.visibility = View.VISIBLE
            // binding.lottieCelebration.playAnimation()
            
            // Navigate after delay
            view?.postDelayed({
                if (isAdded && findNavController().currentDestination?.id == R.id.weightFragment) {
                    findNavController().navigate(R.id.action_weightFragment_to_frequencyFragment)
                }
            }, 2000)
        } else {
            findNavController().navigate(R.id.action_weightFragment_to_frequencyFragment)
        }
    }

    private fun setupWeightPicker() {
        binding.weightPicker.minValue = 30
        binding.weightPicker.maxValue = 200
        binding.weightPicker.value = 74
        binding.weightPicker.wrapSelectorWheel = false

        binding.weightPicker.setOnValueChangedListener { _, _, newVal ->
            currentWeightKg = if (isMetric) newVal.toDouble() else newVal / 2.20462
            binding.tvWeightValue.text = String.format("%.1f", if (isMetric) newVal.toDouble() else newVal.toDouble())
            updateBmi()
        }
    }

    private fun setupUnitToggle() {
        binding.tvKg.setOnClickListener {
            if (!isMetric) {
                isMetric = true
                updateUnitUI()
            }
        }

        binding.tvLbs.setOnClickListener {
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
            binding.tvKg.background = selectedBg
            binding.tvKg.setTextColor(selectedColor)
            binding.tvLbs.background = null
            binding.tvLbs.setTextColor(unselectedColor)
            binding.tvUnitLabel.text = "kg"
            
            val weightInKg = (binding.weightPicker.value / 2.20462).toInt()
            binding.weightPicker.minValue = 30
            binding.weightPicker.maxValue = 200
            binding.weightPicker.value = weightInKg
            binding.tvWeightValue.text = String.format("%.1f", weightInKg.toDouble())
        } else {
            binding.tvLbs.background = selectedBg
            binding.tvLbs.setTextColor(selectedColor)
            binding.tvKg.background = null
            binding.tvKg.setTextColor(unselectedColor)
            binding.tvUnitLabel.text = "lbs"

            val weightInLbs = (binding.weightPicker.value * 2.20462).toInt()
            binding.weightPicker.minValue = 66
            binding.weightPicker.maxValue = 440
            binding.weightPicker.value = weightInLbs
            binding.tvWeightValue.text = String.format("%.1f", weightInLbs.toDouble())
        }
    }

    private fun updateBmi() {
        val heightInMeters = userHeightCm / 100.0
        val bmi = currentWeightKg / heightInMeters.pow(2)
        binding.tvBmiValue.text = String.format("%.1f", bmi)
        
        when {
            bmi < 18.5 -> {
                binding.tvBmiInfo.text = "Underweight. Eat more!"
                binding.tvBmiValue.setTextColor(ContextCompat.getColor(requireContext(), R.color.bmi_underweight))
            }
            bmi < 25 -> {
                binding.tvBmiInfo.text = getString(R.string.bmi_great_figure)
                binding.tvBmiValue.setTextColor(ContextCompat.getColor(requireContext(), R.color.bmi_healthy))
            }
            else -> {
                binding.tvBmiInfo.text = "Overweight. Let's work hard!"
                binding.tvBmiValue.setTextColor(ContextCompat.getColor(requireContext(), R.color.bmi_overweight))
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
