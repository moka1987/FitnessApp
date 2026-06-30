package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.appcompat.app.AppCompatDelegate
import com.example.fitpath.viewmodel.MainViewModel
import com.example.fitpath.databinding.FragmentBodyShapeBinding

class BodyShapeFragment : Fragment(R.layout.fragment_body_shape) {

    private var _binding: FragmentBodyShapeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentBodyShapeBinding.bind(view)

        binding.cardMedium.setOnClickListener { selectShape(Shape.MEDIUM) }
        binding.cardFlabby.setOnClickListener { selectShape(Shape.FLABBY) }
        binding.cardSkinny.setOnClickListener { selectShape(Shape.SKINNY) }
        binding.cardMuscular.setOnClickListener { selectShape(Shape.MUSCULAR) }

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        updateThemeButtonText()
    }

    private fun selectShape(shape: Shape) {
        val accentColor = ContextCompat.getColor(requireContext(), R.color.accent_blue)
        val blackColor = ContextCompat.getColor(requireContext(), R.color.black)

        // Reset all
        resetCards(blackColor)

        // Set selected
        when (shape) {
            Shape.MEDIUM -> {
                binding.cardMedium.strokeWidth = dpToPx(2)
                binding.ivCheckMedium.visibility = View.VISIBLE
                binding.tvMedium.setTextColor(accentColor)
            }
            Shape.FLABBY -> {
                binding.cardFlabby.strokeWidth = dpToPx(2)
                binding.ivCheckFlabby.visibility = View.VISIBLE
                binding.tvFlabby.setTextColor(accentColor)
            }
            Shape.SKINNY -> {
                binding.cardSkinny.strokeWidth = dpToPx(2)
                binding.ivCheckSkinny.visibility = View.VISIBLE
                binding.tvSkinny.setTextColor(accentColor)
            }
            Shape.MUSCULAR -> {
                binding.cardMuscular.strokeWidth = dpToPx(2)
                binding.ivCheckMuscular.visibility = View.VISIBLE
                binding.tvMuscular.setTextColor(accentColor)
            }
        }

        binding.btnNext.visibility = View.VISIBLE
        binding.btnNext.setOnClickListener {
            viewModel.updateProgress { it.copy(currentBodyShape = shape.name) }
            findNavController().navigate(R.id.action_bodyShapeFragment_to_birthYearFragment)
        }
    }

    private fun resetCards(color: Int) {
        binding.cardMedium.strokeWidth = 0
        binding.ivCheckMedium.visibility = View.GONE
        binding.tvMedium.setTextColor(color)

        binding.cardFlabby.strokeWidth = 0
        binding.ivCheckFlabby.visibility = View.GONE
        binding.tvFlabby.setTextColor(color)

        binding.cardSkinny.strokeWidth = 0
        binding.ivCheckSkinny.visibility = View.GONE
        binding.tvSkinny.setTextColor(color)

        binding.cardMuscular.strokeWidth = 0
        binding.ivCheckMuscular.visibility = View.GONE
        binding.tvMuscular.setTextColor(color)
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

    enum class Shape {
        MEDIUM, FLABBY, SKINNY, MUSCULAR
    }
}