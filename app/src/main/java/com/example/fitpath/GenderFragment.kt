package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.viewModels
import com.example.fitpath.model.UserProgress
import com.example.fitpath.viewmodel.MainViewModel
import com.example.fitpath.databinding.FragmentGenderBinding

class GenderFragment : Fragment(R.layout.fragment_gender) {

    private var _binding: FragmentGenderBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentGenderBinding.bind(view)

        binding.cardMale.setOnClickListener {
            updateSelection(isMale = true)
        }

        binding.cardFemale.setOnClickListener {
            updateSelection(isMale = false)
        }

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        updateThemeButtonText()
    }

    private fun updateThemeButtonText() {
        val isNightMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
        binding.tvThemeMode.text = if (isNightMode) "Dark Mode" else "Light Mode"
    }

    private fun toggleTheme() {
        val mode = if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            AppCompatDelegate.MODE_NIGHT_NO
        } else {
            AppCompatDelegate.MODE_NIGHT_YES
        }
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    private fun updateSelection(isMale: Boolean) {
        val accentColor = ContextCompat.getColor(requireContext(), R.color.accent_blue)
        val blackColor = ContextCompat.getColor(requireContext(), R.color.black)

        // Update Male Card
        binding.cardMale.strokeWidth = if (isMale) dpToPx(2) else 0
        binding.ivCheckMale.visibility = if (isMale) View.VISIBLE else View.GONE
        binding.tvMale.setTextColor(if (isMale) accentColor else blackColor)

        // Update Female Card
        binding.cardFemale.strokeWidth = if (!isMale) dpToPx(2) else 0
        binding.ivCheckFemale.visibility = if (!isMale) View.VISIBLE else View.GONE
        binding.tvFemale.setTextColor(if (!isMale) accentColor else blackColor)

        // Show Next Button
        binding.btnNext.visibility = View.VISIBLE

        binding.btnNext.setOnClickListener {
            viewModel.updateProgress { it.copy(gender = if (isMale) "Male" else "Female") }
            val action = GenderFragmentDirections.actionGenderFragmentToFocusAreaFragment(isMale)
            findNavController().navigate(action)
        }
    }

    private fun dpToPx(dp: Int): Int {
        val density = resources.displayMetrics.density
        return (dp * density).toInt()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
