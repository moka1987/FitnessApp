package com.example.fitpath

import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.fitpath.data.WorkoutData
import com.example.fitpath.databinding.FragmentExercisePlayerBinding
import com.example.fitpath.model.Exercise
import com.example.fitpath.viewmodel.ProgressViewModel

class ExercisePlayerFragment : Fragment(R.layout.fragment_exercise_player) {

    private var _binding: FragmentExercisePlayerBinding? = null
    private val binding get() = _binding!!

    private val progressViewModel: ProgressViewModel by viewModels {
        ProgressViewModel.Factory(requireActivity().application)
    }

    private var countDownTimer: CountDownTimer? = null
    private var isTimerRunning = false
    private var isResting = false

    private var currentDayId: Int = 1
    private var currentExerciseIndex: Int = 0
    private var exercises: List<Exercise> = emptyList()

    private var totalSeconds = 0
    private val totalTimerHandler = Handler(Looper.getMainLooper())
    private val totalTimerRunnable = object : Runnable {
        override fun run() {
            totalSeconds++
            val minutes = totalSeconds / 60
            val seconds = totalSeconds % 60
            binding.tvTotalTime.text = String.format("%02d:%02d", minutes, seconds)
            totalTimerHandler.postDelayed(this, 1000)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentExercisePlayerBinding.bind(view)

        currentDayId = arguments?.getInt("dayId") ?: 1
        currentExerciseIndex = arguments?.getInt("initialExerciseIndex") ?: 0
        exercises = WorkoutData.getExercisesForDay(currentDayId)

        if (exercises.isEmpty()) {
            findNavController().popBackStack()
            return
        }

        updateUI()
        totalTimerHandler.post(totalTimerRunnable)

        binding.btnClose.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnAction.setOnClickListener {
            handleAction()
        }
    }

    private fun updateUI() {
        val exercise = exercises[currentExerciseIndex]
        isResting = false
        
        binding.tvHeaderTitle.text = "Exercises ${currentExerciseIndex + 1}/${exercises.size}"
        binding.tvExerciseCounter.text = "Exercise ${currentExerciseIndex + 1}/${exercises.size}"
        binding.tvExerciseName.text = exercise.name
        binding.ivExerciseLarge.setImageResource(exercise.imageResId)
        binding.ivExerciseLarge.visibility = View.VISIBLE

        val isTimeBased = exercise.duration.contains("sec")
        val numericValue = exercise.duration.filter { it.isDigit() }.toLongOrNull() ?: 0

        if (isTimeBased) {
            binding.tvReadyToGo.text = "TIME"
            binding.tvMainValue.text = numericValue.toString()
            binding.btnAction.text = "Start!"
        } else {
            binding.tvReadyToGo.text = "REPS"
            binding.tvMainValue.text = numericValue.toString()
            binding.btnAction.text = "Done"
        }
    }

    private fun handleAction() {
        if (isResting) {
            startNextExercise()
            return
        }

        val exercise = exercises[currentExerciseIndex]
        val isTimeBased = exercise.duration.contains("sec")
        val numericValue = exercise.duration.filter { it.isDigit() }.toLongOrNull() ?: 0

        if (isTimeBased) {
            if (!isTimerRunning) {
                startExerciseTimer(numericValue)
            } else {
                stopTimer()
                onExerciseFinished()
            }
        } else {
            onExerciseFinished()
        }
    }

    private fun onExerciseFinished() {
        if (currentExerciseIndex < exercises.size - 1) {
            startRestTimer()
        } else {
            // Workout complete
            progressViewModel.markDayAsCompleted(currentDayId)
            findNavController().popBackStack()
        }
    }

    private fun startRestTimer() {
        isResting = true
        isTimerRunning = true
        binding.tvReadyToGo.text = "REST"
        binding.tvExerciseName.text = "Next: ${exercises[currentExerciseIndex + 1].name}"
        binding.ivExerciseLarge.visibility = View.INVISIBLE
        binding.btnAction.text = "Skip"
        
        countDownTimer = object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                binding.tvMainValue.text = seconds.toString()
                binding.tvHeaderTimer.text = String.format("Rest: %02d", seconds)
            }

            override fun onFinish() {
                isTimerRunning = false
                binding.tvMainValue.text = "0"
                binding.btnAction.text = "Next"
            }
        }.start()
    }

    private fun startNextExercise() {
        stopTimer()
        currentExerciseIndex++
        updateUI()
    }

    private fun startExerciseTimer(seconds: Long) {
        isTimerRunning = true
        binding.btnAction.text = "Skip"
        countDownTimer = object : CountDownTimer(seconds * 1000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val sec = millisUntilFinished / 1000
                binding.tvMainValue.text = sec.toString()
                binding.tvHeaderTimer.text = String.format("00:%02d", sec)
            }

            override fun onFinish() {
                isTimerRunning = false
                onExerciseFinished()
            }
        }.start()
    }

    private fun stopTimer() {
        countDownTimer?.cancel()
        isTimerRunning = false
    }

    override fun onDestroyView() {
        super.onDestroyView()
        stopTimer()
        totalTimerHandler.removeCallbacks(totalTimerRunnable)
        _binding = null
    }
}
