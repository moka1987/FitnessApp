package com.example.fitpath.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.fitpath.data.OnboardingManager
import com.example.fitpath.model.UserProgress
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class MainViewModel(private val onboardingManager: OnboardingManager) : ViewModel() {

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val application = checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])
                return MainViewModel(OnboardingManager(application)) as T
            }
        }
    }

    private val database = FirebaseDatabase.getInstance().reference
    private val userId = "default_user" // For demo purposes, using a fixed ID. Use Firebase Auth UID in production.

    private val _userProgress = MutableLiveData<UserProgress?>(null)
    val userProgress: LiveData<UserProgress?> = _userProgress

    val isOnboardingCompleted: Flow<Boolean> = onboardingManager.isOnboardingCompleted
    val isDarkMode: Flow<Boolean?> = onboardingManager.isDarkMode

    init {
        fetchUserProgress()
    }

    fun setOnboardingCompleted(completed: Boolean) {
        viewModelScope.launch {
            onboardingManager.setOnboardingCompleted(completed)
        }
    }

    fun setDarkMode(isDark: Boolean) {
        viewModelScope.launch {
            onboardingManager.setDarkMode(isDark)
        }
    }

    private fun fetchUserProgress() {
        database.child("profiles").child(userId).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                _userProgress.value = snapshot.getValue(UserProgress::class.java)
            }

            override fun onCancelled(error: DatabaseError) {
                // Handle error
            }
        })
    }

    fun updateProgress(update: (UserProgress) -> UserProgress) {
        val current = _userProgress.value ?: UserProgress(id = userId)
        val updated = update(current)
        database.child("profiles").child(userId).setValue(updated)
    }
}
