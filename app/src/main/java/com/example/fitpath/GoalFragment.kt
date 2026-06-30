package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.appcompat.app.AppCompatDelegate
import com.example.fitpath.viewmodel.MainViewModel
import com.example.fitpath.databinding.FragmentGoalBinding

class GoalFragment : Fragment(R.layout.fragment_goal) {

    private var _binding: FragmentGoalBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentGoalBinding.bind(view)

        binding.cardLoseWeight.setOnClickListener { selectGoal(Goal.LOSE_WEIGHT) }
        binding.cardBuildMuscle.setOnClickListener { selectGoal(Goal.BUILD_MUSCLE) }
        binding.cardKeepFit.setOnClickListener { selectGoal(Goal.KEEP_FIT) }

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        updateThemeButtonText()
    }

    private fun selectGoal(goal: Goal) {
        val accentColor = ContextCompat.getColor(requireContext(), R.color.accent_blue)
        val blackColor = ContextCompat.getColor(requireContext(), R.color.black)

        // Reset all
        binding.cardLoseWeight.strokeWidth = 0
        binding.ivCheckLoseWeight.visibility = View.GONE
        binding.tvLoseWeight.setTextColor(blackColor)

        binding.cardBuildMuscle.strokeWidth = 0
        binding.ivCheckBuildMuscle.visibility = View.GONE
        binding.tvBuildMuscle.setTextColor(blackColor)

        binding.cardKeepFit.strokeWidth = 0
        binding.ivCheckKeepFit.visibility = View.GONE
        binding.tvKeepFit.setTextColor(blackColor)

        // Set selected
        when (goal) {
            Goal.LOSE_WEIGHT -> {
                binding.cardLoseWeight.strokeWidth = dpToPx(2)
                binding.ivCheckLoseWeight.visibility = View.VISIBLE
                binding.tvLoseWeight.setTextColor(accentColor)
            }
            Goal.BUILD_MUSCLE -> {
                binding.cardBuildMuscle.strokeWidth = dpToPx(2)
                binding.ivCheckBuildMuscle.visibility = View.VISIBLE
                binding.tvBuildMuscle.setTextColor(accentColor)
            }
            Goal.KEEP_FIT -> {
                binding.cardKeepFit.strokeWidth = dpToPx(2)
                binding.ivCheckKeepFit.visibility = View.VISIBLE
                binding.tvKeepFit.setTextColor(accentColor)
            }
        }

        binding.btnNext.visibility = View.VISIBLE
        binding.btnNext.setOnClickListener {
            viewModel.updateProgress { it.copy(goal = goal.name) }
            findNavController().navigate(R.id.action_goalFragment_to_bodyShapeFragment)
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

    private fun dpToPx(dp: Int): Int {
        val density = resources.displayMetrics.density
        return (dp * density).toInt()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    enum class Goal {
        LOSE_WEIGHT, BUILD_MUSCLE, KEEP_FIT
    }
}