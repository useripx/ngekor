package com.yogiario.ngekorapps.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.yogiario.ngekorapps.data.repository.HtRepository
import com.yogiario.ngekorapps.utils.AudioPlayerHelper
import com.yogiario.ngekorapps.utils.AudioRecorderHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LeaderLocation(
    val latitude: Double,
    val longitude: Double,
    val timestamp: Long
)

@HiltViewModel
class FollowerMapViewModel @Inject constructor(
    application: Application,
    private val firestore: FirebaseFirestore,
    private val htRepository: HtRepository
) : AndroidViewModel(application) {

    private val _leaderLocation = MutableStateFlow<LeaderLocation?>(null)
    val leaderLocation: StateFlow<LeaderLocation?> = _leaderLocation

    private var snapshotListener: ListenerRegistration? = null

    private val audioRecorderHelper = AudioRecorderHelper(application)
    private val audioPlayerHelper = AudioPlayerHelper(application)

    // Hardcode for testing, ideally from Auth/Arguments
    private val convoyId = "test_convoy"
    private val myUserId = "follower_123"
    private val myUserName = "Follower"

    init {
        listenToWalkieTalkie()
    }

    fun startTrackingLeader(convoyId: String, leaderId: String) {
        val leaderRouteRef = firestore.collection("Convoys")
            .document(convoyId)
            .collection("Participants")
            .document(leaderId)

        snapshotListener = leaderRouteRef.addSnapshotListener { snapshot, e ->
            if (e != null) {
                return@addSnapshotListener
            }

            if (snapshot != null && snapshot.exists()) {
                val lat = snapshot.getDouble("latitude") ?: return@addSnapshotListener
                val lng = snapshot.getDouble("longitude") ?: return@addSnapshotListener
                val time = snapshot.getLong("timestamp") ?: System.currentTimeMillis()

                _leaderLocation.value = LeaderLocation(lat, lng, time)
            }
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
        snapshotListener?.remove()
        audioPlayerHelper.stopPlaying()
        audioRecorderHelper.stopRecording()
    }
}
