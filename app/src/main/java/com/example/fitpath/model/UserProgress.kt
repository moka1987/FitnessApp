package com.example.fitpath.model

data class UserProgress(
    val id: String = "",
    val gender: String = "",
    val focusArea: String = "",
    val goal: String = "",
    val currentBodyShape: String = "",
    val birthYear: Int = 0,
    val height: Int = 0,
    val weight: Int = 0,
    val workoutFrequency: Int = 0,
    val fitnessLevel: String = "",
    val bmi: Float = 0f
)
