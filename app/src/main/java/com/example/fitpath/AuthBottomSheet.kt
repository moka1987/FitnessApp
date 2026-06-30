package com.example.fitpath

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import com.example.fitpath.databinding.DialogAuthBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest

class AuthBottomSheet(private val onAuthSuccess: () -> Unit) : BottomSheetDialogFragment() {

    private var _binding: DialogAuthBinding? = null
    private val binding get() = _binding!!
    private val auth = FirebaseAuth.getInstance()
    private var isLoginMode = true

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAuthBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvSwitchAuth.setOnClickListener {
            isLoginMode = !isLoginMode
            updateUI()
        }

        binding.btnSubmit.setOnClickListener {
            handleAuth()
        }
    }

    private fun updateUI() {
        binding.tilName.isVisible = !isLoginMode
        binding.tilConfirmPassword.isVisible = !isLoginMode
        
        if (isLoginMode) {
            binding.tvAuthTitle.text = "Welcome Back"
            binding.btnSubmit.text = "Sign In"
            binding.tvSwitchAuth.text = "Don't have an account? Register"
        } else {
            binding.tvAuthTitle.text = "Create Account"
            binding.btnSubmit.text = "Register"
            binding.tvSwitchAuth.text = "Already have an account? Sign In"
        }
    }

    private fun handleAuth() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (email.isEmpty() || password.length < 6) {
            Toast.makeText(context, "Please enter valid credentials (min 6 chars)", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isLoginMode) {
            val name = binding.etName.text.toString().trim()
            val confirmPassword = binding.etConfirmPassword.text.toString().trim()
            
            if (name.isEmpty()) {
                Toast.makeText(context, "Please enter your name", Toast.LENGTH_SHORT).show()
                return
            }
            if (password != confirmPassword) {
                Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return
            }
        }

        binding.btnSubmit.isEnabled = false
        
        if (isLoginMode) {
            auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener {
                    onAuthSuccess()
                    dismiss()
                }
                .addOnFailureListener {
                    binding.btnSubmit.isEnabled = true
                    Toast.makeText(context, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
                }
        } else {
            auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener { result ->
                    val user = result.user
                    val profileUpdates = UserProfileChangeRequest.Builder()
                        .setDisplayName(binding.etName.text.toString().trim())
                        .build()
                    
                    user?.updateProfile(profileUpdates)?.addOnCompleteListener {
                        onAuthSuccess()
                        dismiss()
                    }
                }
                .addOnFailureListener {
                    binding.btnSubmit.isEnabled = true
                    Toast.makeText(context, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}