package com.example.fitpath

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import android.view.inputmethod.InputMethodManager
import android.content.Context
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.fitpath.databinding.FragmentProfileGoalBinding
import com.example.fitpath.viewmodel.MainViewModel

class ProfileGoalFragment : Fragment(R.layout.fragment_profile_goal) {

    private var _binding: FragmentProfileGoalBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentProfileGoalBinding.bind(view)

        observeData()
        setupListeners()
    }

    private fun observeData() {
        viewModel.userProgress.observe(viewLifecycleOwner) { progress ->
            progress?.let {
                // Update only if not focused to avoid cursor jumps while typing
                if (!binding.etGender.isFocused) binding.etGender.setText(it.gender)
                if (!binding.etWeight.isFocused) binding.etWeight.setText(it.weight.toString())
                if (!binding.etBirthYear.isFocused) binding.etBirthYear.setText(it.birthYear.toString())
                if (!binding.etGoal.isFocused) binding.etGoal.setText(it.goal)
            }
        }
    }

    private fun setupListeners() {
        binding.btnEditGender.setOnClickListener { focusAndShowKeyboard(binding.etGender) }
        binding.btnEditWeight.setOnClickListener { focusAndShowKeyboard(binding.etWeight) }
        binding.btnEditBirthYear.setOnClickListener { focusAndShowKeyboard(binding.etBirthYear) }
        binding.btnEditGoal.setOnClickListener { focusAndShowKeyboard(binding.etGoal) }

        binding.btnSave.setOnClickListener {
            saveChanges()
        }

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun focusAndShowKeyboard(editText: EditText) {
        editText.requestFocus()
        editText.setSelection(editText.text.length)
        val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(editText, InputMethodManager.SHOW_IMPLICIT)
    }

    private fun saveChanges() {
        val gender = binding.etGender.text.toString()
        val weight = binding.etWeight.text.toString().toIntOrNull() ?: 0
        val birthYear = binding.etBirthYear.text.toString().toIntOrNull() ?: 0
        val goal = binding.etGoal.text.toString()

        viewModel.updateProgress { 
            it.copy(
                gender = gender,
                weight = weight,
                birthYear = birthYear,
                goal = goal
            )
        }

        val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.root.windowToken, 0)
        
        Toast.makeText(requireContext(), "Profile updated successfully!", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}