package com.yogiario.ngekorapps.ui.screens.map

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import android.Manifest
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.yogiario.ngekorapps.ui.viewmodel.FollowerMapViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FollowerMapScreen(
    convoyId: String,
    leaderId: String,
    viewModel: FollowerMapViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val leaderLocation by viewModel.leaderLocation.collectAsState()

    val defaultLocation = LatLng(-6.175392, 106.827153)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(defaultLocation, 15f)
    }

    var isMicPressed by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            Toast.makeText(context, "Izin mikrofon dibutuhkan untuk HT", Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.startTrackingLeader(convoyId, leaderId)
    }

    // Auto-pan camera to leader location when it updates
    LaunchedEffect(leaderLocation) {
        leaderLocation?.let { loc ->
            val position = LatLng(loc.latitude, loc.longitude)
            cameraPositionState.animate(
                update = CameraUpdateFactory.newLatLngZoom(position, 16f),
                durationMs = 1000
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Menyusul Leader") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        },
        floatingActionButton = {
            // Tombol HT (Push-to-Talk)
            FloatingActionButton(
                onClick = {}, // Dihandle oleh pointerInput
                modifier = Modifier
                    .size(72.dp)
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onPress = {
                                val hasPermission = androidx.core.content.ContextCompat.checkSelfPermission(
                                    context, Manifest.permission.RECORD_AUDIO
                                ) == android.content.pm.PackageManager.PERMISSION_GRANTED
                                
                                if (hasPermission) {
                                    isMicPressed = true
                                    viewModel.startWalkieTalkie {
                                        isMicPressed = false
                                        viewModel.stopWalkieTalkie()
                                    }
                                    tryAwaitRelease()
                                    if (isMicPressed) {
                                        isMicPressed = false
                                        viewModel.stopWalkieTalkie()
                                    }
                                } else {
                                    permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        )
                    },
                shape = CircleShape,
                containerColor = if (isMicPressed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            ) {
                Icon(Icons.Default.Mic, contentDescription = "HT", modifier = Modifier.size(36.dp))
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState
            ) {
                // Gambar Marker posisi Leader
                leaderLocation?.let { loc ->
                    val leaderLatLng = LatLng(loc.latitude, loc.longitude)
                    Marker(
                        state = MarkerState(position = leaderLatLng),
                        title = "Posisi Leader",
                        snippet = "Terakhir diupdate: ${loc.timestamp}"
                    )
                }
            }

            // Panel Informasi Jarak (Simulasi)
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(start = 16.dp, end = 88.dp, bottom = 16.dp)
                    .fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (leaderLocation != null) "Mengikuti pergerakan..." else "Mencari sinyal Leader...",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Jarak perkiraan: 2.5 KM",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
