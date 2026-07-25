
Daftar Tugas (Task List): Ngekor App
Dokumen ini melacak progres pengerjaan aplikasi Ngekor berdasarkan Implementation Plan yang telah disetujui.

Fase 0: Persiapan & Inisialisasi
[x] Git & Repository: git init, set remote, dan beralih ke branch develop.
[x] Package Name: Memastikan package name di-set ke com.yogiario.ngekorapps.
[x] Dokumentasi: Membuat file walkthrough harian di Docs/walk_<tanggal></tanggal>_<waktu></waktu>.md.
[x] Splash Screen: Menambahkan androidx.core:core-splashscreen (standar Android 12+).
[x] UI/UX & Tema: Setup sistem Tema 3 Opsi (Auto Random, Gelap, Terang) dari warna template.
[x] Kepatuhan Privasi: Membuat UI Prominent Disclosure untuk Izin Lokasi dan Mikrofon.
[x] Kepatuhan Privasi: Membuat Layar Kebijakan Privasi Statis.
Fase 1: Layar Autentikasi & Profil
[x] Setup Arsitektur: Jetpack Compose, MVVM, Coroutines, Hilt.
[x] Setup Firebase Authentication.
[x] Membuat UI Layar Autentikasi (berdasarkan mockup authentication_ngekor).
[x] Membuat koleksi Firestore Users dan Friends.
[x] Membuat UI Profil & QR Code.
[x] Menambahkan fitur "Hapus Akun".
Fase 2: Layar Beranda (Dashboard) & Pertemanan
[x] Membuat UI Dashboard (berdasarkan mockup dashboard_ngekor).
[x] Menambahkan fungsionalitas Top Bar, List Konvoi, List Teman, dan aksi "Buat Rute Baru".
Fase 3: Core Location Engine, Fitur HT, & Layar Peta (Leader)
[x] Membuat UI Layar Peta Utama (Google Maps) (berdasarkan mockup leader_tracking_ngekor).
[x] Implementasi Foreground Service dengan FusedLocationProviderClient.
[x] Fitur HT (Push-to-Talk) dengan integrasi Firebase Storage.
Fase 4: Mode Offline & Local Storage
[x] Setup Room Database (RouteEntity).
[x] Setup WorkManager untuk deteksi online dan proses batch-upload ke Firestore.
Fase 5: Layar Navigasi Menyusul (Follower) & Real-Time Sync
[x] Membuat UI Layar Navigasi (berdasarkan mockup follower_guidance_ngekor).
[x] Implementasi sinkronisasi pergerakan Leader menggunakan SnapshotListener Firestore.
Fase 6: Analytics & Statistik Perjalanan
[x] Membuat UI Layar Ringkasan Perjalanan (berdasarkan mockup trip_summary_ngekor).
[x] Fitur Share Screenshot & Statistik ke media sosial.
Fase 7: Pembangunan On-Device AI
[x] Membuat Layar Pengaturan AI (AI Toggles) dengan UI Tooltip Bubble (ⓘ) untuk deskripsi.
[x] Implementasi algoritma Dead Reckoning (Estimasi posisi tanpa GPS).
[x] Implementasi Extended Kalman Filter (EKF) berbasis Sensor Fusion.
[x] Implementasi logika pendukung AI lainnya (MAPF, GA, Fuzzy Logic, DTW).
[x] AI #7: Voice Command Waypoint (Offline STT Vosk).
[x] AI #8: Anomaly & Crash Detection (SOS Otomatis).
[x] AI #9: Wind-Noise Cancellation (DSP / RNNoise).
