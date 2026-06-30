package com.example.fitpath

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.fragment.app.viewModels
import com.example.fitpath.adapter.ExerciseAdapter
import com.example.fitpath.data.WorkoutData
import com.example.fitpath.databinding.FragmentWorkoutDetailBinding
import com.example.fitpath.logic.WorkoutAdjuster
import com.example.fitpath.model.Exercise
import com.example.fitpath.model.UserProgress
import com.example.fitpath.viewmodel.MainViewModel

class WorkoutDetailFragment : Fragment(R.layout.fragment_workout_detail) {

    private var _binding: FragmentWorkoutDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }
    private lateinit var adapter: ExerciseAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentWorkoutDetailBinding.bind(view)

        val dayId = arguments?.getInt("dayId") ?: 1
        binding.tvWorkoutTitle.text = "DAY $dayId"

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        setupRecyclerView(dayId)

        viewModel.userProgress.observe(viewLifecycleOwner) { progress ->
            updateExercises(dayId, progress)
        }
    }

    private fun setupRecyclerView(dayId: Int) {
        adapter = ExerciseAdapter(emptyList()) { exercise ->
            // Use current exercises list from adapter
            // We'll update this to be simpler
        }

        binding.rvExercises.apply {
            layoutManager = LinearLayoutManager(requireContext())
            this.adapter = this@WorkoutDetailFragment.adapter
        }
    }

    private fun updateExercises(dayId: Int, progress: UserProgress?) {
        val gender = progress?.gender ?: "Male"
        val focusArea = progress?.focusArea ?: "Full Body"
        val fitnessLevel = progress?.fitnessLevel ?: "Beginner"

        val baseExercises = WorkoutData.getExercisesForDay(dayId)
        val exercises = WorkoutAdjuster.adjustExercises(baseExercises, gender, focusArea, fitnessLevel)

        if (exercises.isEmpty()) {
            binding.tvWorkoutTitle.text = "REST DAY"
            binding.btnStartWorkout.visibility = View.GONE
        } else {
            binding.tvWorkoutTitle.text = "DAY $dayId"
            binding.btnStartWorkout.visibility = View.VISIBLE
        }

        adapter.updateData(exercises)

        // Update click listener with adjusted exercises
        binding.btnStartWorkout.setOnClickListener {
            if (exercises.isNotEmpty()) {
                val bundle = Bundle().apply {
                    putInt("dayId", dayId)
                    putInt("initialExerciseIndex", 0)
                }
                findNavController().navigate(R.id.action_workoutDetailFragment_to_exercisePlayerFragment, bundle)
            }
        }
        
        // Re-setup adapter with proper click listener for items
        adapter = ExerciseAdapter(exercises) { exercise ->
            val index = exercises.indexOf(exercise)
            val bundle = Bundle().apply {
                putInt("dayId", dayId)
                putInt("initialExerciseIndex", index)
            }
            findNavController().navigate(R.id.action_workoutDetailFragment_to_exercisePlayerFragment, bundle)
        }
        binding.rvExercises.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
