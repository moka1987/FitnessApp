package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.appcompat.app.AppCompatDelegate
import com.example.fitpath.viewmodel.MainViewModel
import com.example.fitpath.databinding.FragmentLevelBinding

class LevelFragment : Fragment(R.layout.fragment_level) {

    private var _binding: FragmentLevelBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentLevelBinding.bind(view)

        binding.cardBeginner.setOnClickListener { selectLevel(Level.BEGINNER) }
        binding.cardIntermediate.setOnClickListener { selectLevel(Level.INTERMEDIATE) }
        binding.cardAdvanced.setOnClickListener { selectLevel(Level.ADVANCED) }

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnNext.setOnClickListener {
            viewModel.setOnboardingCompleted(true)
            findNavController().navigate(R.id.action_levelFragment_to_homeFragment)
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        updateThemeButtonText()
    }

    private fun selectLevel(level: Level) {
        val accentColor = ContextCompat.getColor(requireContext(), R.color.accent_blue)
        val blackColor = ContextCompat.getColor(requireContext(), R.color.black)

        // Reset all
        resetCards(blackColor)

        // Set selected
        when (level) {
            Level.BEGINNER -> {
                binding.cardBeginner.strokeWidth = dpToPx(2)
                binding.ivCheckBeginner.visibility = View.VISIBLE
                binding.tvBeginnerTitle.setTextColor(accentColor)
                binding.ivIconBeginner.setColorFilter(accentColor)
            }
            Level.INTERMEDIATE -> {
                binding.cardIntermediate.strokeWidth = dpToPx(2)
                binding.ivCheckIntermediate.visibility = View.VISIBLE
                binding.tvIntermediateTitle.setTextColor(accentColor)
                binding.ivIconIntermediate.setColorFilter(accentColor)
            }
            Level.ADVANCED -> {
                binding.cardAdvanced.strokeWidth = dpToPx(2)
                binding.ivCheckAdvanced.visibility = View.VISIBLE
                binding.tvAdvancedTitle.setTextColor(accentColor)
                binding.ivIconAdvanced.setColorFilter(accentColor)
            }
        }

        binding.btnNext.visibility = View.VISIBLE
        binding.btnNext.setOnClickListener {
            viewModel.updateProgress { it.copy(fitnessLevel = level.name) }
            viewModel.setOnboardingCompleted(true)
            findNavController().navigate(R.id.action_levelFragment_to_homeFragment)
        }
    }

    private fun resetCards(color: Int) {
        binding.cardBeginner.strokeWidth = 0
        binding.ivCheckBeginner.visibility = View.GONE
        binding.tvBeginnerTitle.setTextColor(color)
        binding.ivIconBeginner.setColorFilter(color)

        binding.cardIntermediate.strokeWidth = 0
        binding.ivCheckIntermediate.visibility = View.GONE
        binding.tvIntermediateTitle.setTextColor(color)
        binding.ivIconIntermediate.setColorFilter(color)

        binding.cardAdvanced.strokeWidth = 0
        binding.ivCheckAdvanced.visibility = View.GONE
        binding.tvAdvancedTitle.setTextColor(color)
        binding.ivIconAdvanced.setColorFilter(color)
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

    private fun dpToPx(dp: Int): Int {
        val density = resources.displayMetrics.density
        return (dp * density).toInt()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    enum class Level {
        BEGINNER, INTERMEDIATE, ADVANCED
    }
}