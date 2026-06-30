package com.example.fitpath.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserPreferences(private val context: Context) {

    companion object {
        val KEY_GENDER = stringPreferencesKey("gender")
        val KEY_FOCUS_AREA = stringPreferencesKey("focus_area")
        val KEY_FITNESS_LEVEL = stringPreferencesKey("fitness_level")
        val KEY_WORKOUT_FREQUENCY = intPreferencesKey("workout_frequency")
        val KEY_COMPLETED_DAYS = stringPreferencesKey("completed_days")
    }

    suspend fun saveCompletedDay(dayId: Int) {
        context.dataStore.edit { preferences ->
            val current = preferences[KEY_COMPLETED_DAYS] ?: ""
            val daysSet = current.split(",").filter { it.isNotEmpty() }.toMutableSet()
            daysSet.add(dayId.toString())
            preferences[KEY_COMPLETED_DAYS] = daysSet.joinToString(",")
        }
    }

    val completedDaysFlow: Flow<Set<Int>> = context.dataStore.data.map { preferences ->
        preferences[KEY_COMPLETED_DAYS]?.split(",")?.filter { it.isNotEmpty() }?.map { it.toInt() }?.toSet() ?: emptySet()
    }

    suspend fun saveGender(gender: String) {
        context.dataStore.edit { it[KEY_GENDER] = gender }
    }

    suspend fun saveFocusArea(area: String) {
        context.dataStore.edit { it[KEY_FOCUS_AREA] = area }
    }

    suspend fun saveFitnessLevel(level: String) {
        context.dataStore.edit { it[KEY_FITNESS_LEVEL] = level }
    }

    suspend fun saveWorkoutFrequency(frequency: Int) {
        context.dataStore.edit { it[KEY_WORKOUT_FREQUENCY] = frequency }
    }

    val genderFlow: Flow<String?> = context.dataStore.data.map { it[KEY_GENDER] }
    val focusAreaFlow: Flow<String?> = context.dataStore.data.map { it[KEY_FOCUS_AREA] }
    val fitnessLevelFlow: Flow<String?> = context.dataStore.data.map { it[KEY_FITNESS_LEVEL] }
    val workoutFrequencyFlow: Flow<Int?> = context.dataStore.data.map { it[KEY_WORKOUT_FREQUENCY] }
}
