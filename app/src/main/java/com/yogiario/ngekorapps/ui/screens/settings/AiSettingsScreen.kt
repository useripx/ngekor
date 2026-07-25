package com.yogiario.ngekorapps.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiSettingsScreen(
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pengaturan AI Lokal") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Peringatan: Mengaktifkan seluruh komputasi AI secara bersamaan dapat menyebabkan HP cepat panas (thermal throttling) dan menguras baterai. Nyalakan sebutuhnya saja.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            AiToggleItem(
                title = "Dead Reckoning",
                description = "Estimasi posisi secara mandiri saat koneksi GPS terputus menggunakan sensor HP."
            )
            AiToggleItem(
                title = "Extended Kalman Filter (EKF)",
                description = "Sensor fusion untuk menghaluskan data GPS yang lompat-lompat dan mengurangi noise."
            )
            AiToggleItem(
                title = "Fuzzy Logic Smart Alerts",
                description = "Memberikan peringatan pintar (misal: 'Kurangi Kecepatan') berdasarkan jarak, cuaca, dan kepadatan jalan."
            )
            AiToggleItem(
                title = "Multi-Agent Path Finding",
                description = "Mengatur rute agar rombongan konvoi tidak terpecah di persimpangan jalan."
            )
            AiToggleItem(
                title = "Genetic Algorithm (GA)",
                description = "Menemukan titik temu (intercept) tercepat bagi peserta yang tertinggal."
            )
            AiToggleItem(
                title = "Dynamic Time Warping",
                description = "Membandingkan deviasi rute sebenarnya dengan rute rencana secara real-time."
            )
        }
    }
}

@Composable
fun AiToggleItem(title: String, description: String) {
    var isEnabled by remember { mutableStateOf(false) }
    var showTooltip by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                IconButton(onClick = { showTooltip = !showTooltip }) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Info $title",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Switch(checked = isEnabled, onCheckedChange = { isEnabled = it })
        }
        if (showTooltip) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp, bottom = 8.dp)
            ) {
                Text(
                    text = description,
                    modifier = Modifier.padding(8.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Divider()
    }
}
