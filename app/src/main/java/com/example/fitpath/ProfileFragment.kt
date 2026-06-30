package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.core.view.isVisible
import androidx.navigation.fragment.findNavController
import com.example.fitpath.databinding.FragmentProfileBinding
import com.google.firebase.auth.FirebaseAuth

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val auth = FirebaseAuth.getInstance()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentProfileBinding.bind(view)

        updateAuthStateUI()
        setupClickListeners()
    }

    private fun updateAuthStateUI() {
        val user = auth.currentUser
        val isLoggedIn = user != null

        binding.authCard.isVisible = !isLoggedIn
        
        // Show User Header if logged in
        binding.userHeader.isVisible = isLoggedIn
        if (isLoggedIn) {
            binding.tvUserName.text = user.displayName ?: "Guest User"
        }
    }

    private fun setupClickListeners() {
        binding.btnSignIn.setOnClickListener {
            AuthBottomSheet {
                updateAuthStateUI()
            }.show(childFragmentManager, "AuthBottomSheet")
        }

        binding.btnSettings.setOnClickListener {
            findNavController().navigate(R.id.action_profileFragment_to_settingsFragment)
        }

        binding.btnProfileGoal.setOnClickListener {
            findNavController().navigate(R.id.action_profileFragment_to_profileGoalFragment)
        }

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}