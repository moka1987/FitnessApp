package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import androidx.appcompat.app.AppCompatDelegate
import com.example.fitpath.viewmodel.MainViewModel
import com.example.fitpath.databinding.FragmentFocusAreaBinding

class FocusAreaFragment : Fragment(R.layout.fragment_focus_area) {

    private var _binding: FragmentFocusAreaBinding? = null
    private val binding get() = _binding!!
    private val args: FocusAreaFragmentArgs by navArgs()
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }
    private val selectedAreas = mutableSetOf<Int>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentFocusAreaBinding.bind(view)

        setupSelection()

        // Set character image based on gender selection
        if (args.isMale) {
            binding.ivCharacter.setImageResource(R.drawable.trainerm)
        } else {
            binding.ivCharacter.setImageResource(R.drawable.trainerf)
        }

        binding.btnBack.setOnClickListener {
            activity?.onBackPressed()
        }

        binding.btnNext.setOnClickListener {
            val areasString = selectedAreas.joinToString(",") { id ->
                when(id) {
                    binding.cardArm.id -> "Arms"
                    binding.cardShoulder.id -> "Shoulders"
                    binding.cardChest.id -> "Chest"
                    binding.cardAbs.id -> "Abs"
                    binding.cardLeg.id -> "Legs"
                    binding.cardFullBody.id -> "Full Body"
                    else -> ""
                }
            }
            viewModel.updateProgress { it.copy(focusArea = areasString) }
            findNavController().navigate(R.id.action_focusAreaFragment_to_goalFragment)
        }

        binding.btnThemeToggle.setOnClickListener {
            toggleTheme()
        }

        updateThemeButtonText()
        updateNextButtonState()
    }

    private fun setupSelection() {
        val cards = listOf(
            Triple(binding.cardArm, binding.ivCheckArm, binding.tvArm),
            Triple(binding.cardShoulder, binding.ivCheckShoulder, binding.tvShoulder),
            Triple(binding.cardChest, binding.ivCheckChest, binding.tvChest),
            Triple(binding.cardAbs, binding.ivCheckAbs, binding.tvAbs),
            Triple(binding.cardLeg, binding.ivCheckLeg, binding.tvLeg),
            Triple(binding.cardFullBody, binding.ivCheckFullBody, binding.tvFullBody)
        )

        cards.forEach { (card, check, text) ->
            card.setOnClickListener {
                val cardId = card.id
                if (selectedAreas.contains(cardId)) {
                    selectedAreas.remove(cardId)
                    updateCardState(card, check, text, false)
                } else {
                    selectedAreas.add(cardId)
                    updateCardState(card, check, text, true)
                }
                updateNextButtonState()
            }
        }
    }

    private fun updateCardState(
        card: com.google.android.material.card.MaterialCardView,
        check: View,
        textView: android.widget.TextView,
        isSelected: Boolean
    ) {
        card.strokeWidth = if (isSelected) dpToPx(2) else 0
        check.visibility = if (isSelected) View.VISIBLE else View.GONE
        
        val textColor = if (isSelected) {
            androidx.core.content.ContextCompat.getColor(requireContext(), R.color.accent_blue)
        } else {
            androidx.core.content.ContextCompat.getColor(requireContext(), R.color.black)
        }
        
        textView.setTextColor(textColor)
    }

    private fun updateNextButtonState() {
        val hasSelection = selectedAreas.isNotEmpty()
        binding.btnNext.visibility = if (hasSelection) View.VISIBLE else View.GONE
    }

    private fun dpToPx(dp: Int): Int {
        val density = resources.displayMetrics.density
        return (dp * density).toInt()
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
