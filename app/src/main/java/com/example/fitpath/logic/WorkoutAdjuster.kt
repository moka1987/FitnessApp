package com.example.fitpath.logic

import com.example.fitpath.model.Exercise
import kotlin.math.roundToInt

object WorkoutAdjuster {

    fun adjustExercises(
        exercises: List<Exercise>,
        gender: String,
        focusArea: String,
        fitnessLevel: String
    ): List<Exercise> {
        return exercises.map { exercise ->
            var multiplier = 1.0

            // 1. Gender Adjustment
            if (gender.lowercase() == "female") {
                multiplier *= 0.7
            }

            // 2. Fitness Level Adjustment
            multiplier *= when (fitnessLevel.lowercase()) {
                "beginner" -> 1.0
                "intermediate" -> 1.5
                "advanced" -> 2.0
                else -> 1.0
            }

            // 3. Focus Area Adjustment
            // Categories: Upper Body (Arm, Shoulder, Chest), ABS, Legs, Full Body
            val category = getExerciseCategory(exercise.name)
            if (focusArea.lowercase() != "full body" && isExerciseInCategory(category, focusArea)) {
                multiplier *= 1.3
            }

            val adjustedDuration = adjustDurationString(exercise.duration, multiplier)
            exercise.copy(duration = adjustedDuration)
        }
    }

    private fun getExerciseCategory(name: String): String {
        val n = name.lowercase()
        return when {
            n.contains("push-up") || n.contains("tricep") || n.contains("shoulder") || n.contains("arm") || n.contains("chest") -> "Upper Body"
            n.contains("abs") || n.contains("crunches") || n.contains("plank") || n.contains("flutter") || n.contains("heel touch") || n.contains("bird dog") -> "ABS"
            n.contains("squat") || n.contains("lunges") || n.contains("leg") || n.contains("calf") || n.contains("donkey") || n.contains("glute") || n.contains("wall sit") -> "Legs"
            else -> "General"
        }
    }

    private fun isExerciseInCategory(category: String, focusArea: String): Boolean {
        val area = focusArea.lowercase()
        return when (category) {
            "Upper Body" -> area.contains("arm") || area.contains("shoulder") || area.contains("chest")
            "ABS" -> area.contains("abs")
            "Legs" -> area.contains("leg")
            else -> false
        }
    }

    private fun adjustDurationString(duration: String, multiplier: Double): String {
        val isTime = duration.contains("sec")
        val isTimes = duration.contains("times")
        
        val numericPart = duration.filter { it.isDigit() }.toDoubleOrNull() ?: return duration
        val adjustedValue = (numericPart * multiplier).roundToInt()
        
        return when {
            isTime -> "$adjustedValue sec"
            isTimes -> "$adjustedValue times"
            else -> duration
        }
    }
}
