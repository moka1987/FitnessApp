package com.example.fitpath

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.fragment.app.Fragment
import com.example.fitpath.databinding.FragmentTimerBinding

class TimerFragment : Fragment(R.layout.fragment_timer) {

    private var _binding: FragmentTimerBinding? = null
    private val binding get() = _binding!!

    private var seconds = 0
    private var running = false
    private val handler = Handler(Looper.getMainLooper())

    private val runnable = object : Runnable {
        override fun run() {
            if (running) {
                seconds++
                updateTimeDisplay()
            }
            handler.postDelayed(this, 1000)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentTimerBinding.bind(view)

        binding.btnStartStop.setOnClickListener {
            if (running) {
                stopTimer()
            } else {
                startTimer()
            }
        }

        binding.btnReset.setOnClickListener {
            resetTimer()
        }

        handler.post(runnable)
    }

    private fun startTimer() {
        running = true
        binding.btnStartStop.text = "STOP"
    }

    private fun stopTimer() {
        running = false
        binding.btnStartStop.text = "START"
    }

    private fun resetTimer() {
        running = false
        seconds = 0
        updateTimeDisplay()
        binding.btnStartStop.text = "START"
    }

    private fun updateTimeDisplay() {
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val secs = seconds % 60
        binding.tvTimeDisplay.text = String.format("%02d:%02d:%02d", hours, minutes, secs)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(runnable)
        _binding = null
    }
}
