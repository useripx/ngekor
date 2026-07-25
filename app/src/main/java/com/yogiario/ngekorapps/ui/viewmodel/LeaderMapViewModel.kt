package com.yogiario.ngekorapps.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.yogiario.ngekorapps.data.repository.HtRepository
import com.yogiario.ngekorapps.utils.AudioPlayerHelper
import com.yogiario.ngekorapps.utils.AudioRecorderHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LeaderMapViewModel @Inject constructor(
    application: Application,
    private val htRepository: HtRepository
) : AndroidViewModel(application) {

    private val _isRecording = MutableStateFlow(false)
    val isRecording: StateFlow<Boolean> = _isRecording

    private val audioRecorderHelper = AudioRecorderHelper(application)
    private val audioPlayerHelper = AudioPlayerHelper(application)
    
    // Hardcode for testing, ideally from Auth/Arguments
    private val convoyId = "test_convoy"
    private val myUserId = "leader_123"
    private val myUserName = "Leader"

    init {
        listenToWalkieTalkie()
    }

    fun toggleRecording() {
        _isRecording.value = !_isRecording.value
        if (_isRecording.value) {
            // TODO: Start Foreground Service for Location Tracking
        } else {
            // TODO: Stop Foreground Service
        }
    }

    fun startWalkieTalkie(onMaxDurationReached: () -> Unit) {
        audioPlayerHelper.stopPlaying() // Stop playing if currently receiving
        audioRecorderHelper.startRecording {
            onMaxDurationReached()
        }
    }

    fun stopWalkieTalkie() {
        val audioFile = audioRecorderHelper.stopRecording()
        if (audioFile != null && audioFile.exists()) {
            viewModelScope.launch {
                val success = htRepository.sendHtMessage(convoyId, myUserId, myUserName, audioFile)
                if (success) {
                    audioFile.delete() // Clean up
                }
            }
        }
    }

    private fun listenToWalkieTalkie() {
        viewModelScope.launch {
            htRepository.listenForHtMessages(convoyId).collect { message ->
                if (message.senderId != myUserId) {
                    // Play message from others
                    audioPlayerHelper.playBase64Audio(message.audioBase64)
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioPlayerHelper.stopPlaying()
        audioRecorderHelper.stopRecording()
    }
}
