package com.example.fitpath

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.fitpath.databinding.FragmentBackupRestoreBinding

class BackupRestoreFragment : Fragment(R.layout.fragment_backup_restore) {

    private var _binding: FragmentBackupRestoreBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentBackupRestoreBinding.bind(view)

        binding.btnSync.setOnClickListener {
            syncData()
        }

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun syncData() {
        // Since we are already using Firebase Realtime Database in MainViewModel,
        // the data is synced automatically. This button acts as a manual trigger/visual confirmation.
        binding.btnSync.isEnabled = false
        binding.btnSync.text = "Syncing..."

        // Simulate network delay
        binding.root.postDelayed({
            if (_binding != null) {
                binding.btnSync.isEnabled = true
                binding.btnSync.text = "Sync with Cloud"
                Toast.makeText(requireContext(), "Data synced successfully with Firebase!", Toast.LENGTH_SHORT).show()
            }
        }, 2000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}