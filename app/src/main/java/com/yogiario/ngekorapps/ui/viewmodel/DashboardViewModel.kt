package com.yogiario.ngekorapps.ui.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor() : ViewModel() {
    
    private val _isOnline = MutableStateFlow(true)
    val isOnline: StateFlow<Boolean> = _isOnline

    // Mock data for convoys and friends
    private val _activeConvoys = MutableStateFlow<List<String>>(listOf("Konvoi Jakarta-Bandung", "JJS Puncak"))
    val activeConvoys: StateFlow<List<String>> = _activeConvoys

    private val _friendsList = MutableStateFlow<List<String>>(listOf("Budi", "Andi", "Citra"))
    val friendsList: StateFlow<List<String>> = _friendsList

    fun toggleOnlineStatus() {
        _isOnline.value = !_isOnline.value
    }
}
