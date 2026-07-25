package com.yogiario.ngekorapps.ui.screens.privacy

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyScreen(
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kebijakan Privasi") },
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
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Kebijakan Privasi Ngekor App",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Terakhir diperbarui: Juli 2026",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))

            PolicySection(
                title = "1. Pengumpulan Data Lokasi",
                content = "Aplikasi Ngekor mengumpulkan data lokasi Anda untuk mengaktifkan fitur Perekaman Rute Konvoi dan Susul Teman secara real-time. Data lokasi ini akan terus dikumpulkan meskipun aplikasi berada di latar belakang agar teman konvoi Anda dapat melihat posisi Anda di peta."
            )

            PolicySection(
                title = "2. Penggunaan Mikrofon (Audio)",
                content = "Fitur Walkie-Talkie (HT) membutuhkan akses ke mikrofon. Aplikasi hanya merekam dan mengirimkan data suara ketika pengguna secara sadar menahan tombol HT (Push-to-Talk). Aplikasi tidak merekam audio secara terus-menerus atau sembunyi-sembunyi di latar belakang."
            )

            PolicySection(
                title = "3. Berbagi Data",
                content = "Data lokasi dan pesan suara Anda hanya dibagikan dengan teman-teman yang berada di dalam grup konvoi Anda saat itu. Kami tidak menjual data Anda kepada pihak ketiga."
            )

            PolicySection(
                title = "4. Penyimpanan dan Retensi Data",
                content = "Rute perjalanan disimpan secara sementara untuk keperluan navigasi dan analitik akhir perjalanan. Anda memiliki hak untuk menghapus akun dan seluruh data Anda melalui menu Pengaturan Profil di dalam aplikasi."
            )

            PolicySection(
                title = "5. Informasi Pengembang",
                content = "Jika Anda memiliki pertanyaan mengenai privasi Anda saat menggunakan aplikasi ini, silakan hubungi pengembang melalui email di: yogiario316@gmail.com."
            )

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun PolicySection(title: String, content: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = content,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
