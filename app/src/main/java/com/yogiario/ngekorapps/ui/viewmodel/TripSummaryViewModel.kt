package com.yogiario.ngekorapps.ui.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

data class TripStats(
    val distanceKm: Double,
    val durationMin: Int,
    val maxSpeedKmh: Double,
    val friendsJoined: Int
)

@HiltViewModel
class TripSummaryViewModel @Inject constructor() : ViewModel() {

    private val _tripStats = MutableStateFlow<TripStats?>(null)
    val tripStats: StateFlow<TripStats?> = _tripStats

    fun loadTripStats(convoyId: String) {
        // Simulasi load data statistik perjalanan dari lokal / Firestore
        _tripStats.value = TripStats(
            distanceKm = 45.2,
            durationMin = 120,
            maxSpeedKmh = 80.5,
            friendsJoined = 4
        )
    }

    fun shareScreenshotAndStats() {
        // TODO: Implement Intent.ACTION_SEND for sharing to social media
    }
}
