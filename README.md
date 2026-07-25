# 🌍 Ngekor App: "Pantang Hilang di Jalan"

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/kotlin-%237F52FF.svg?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=android&logoColor=white)
![Firebase](https://img.shields.io/badge/firebase-%23039BE5.svg?style=for-the-badge&logo=firebase)
![Google Maps](https://img.shields.io/badge/Google%20Maps-4285F4?style=for-the-badge&logo=googlemaps&logoColor=white)
![Room Database](https://img.shields.io/badge/Room%20SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white)

**Ngekor App** adalah aplikasi pelacakan konvoi *real-time* berbasis Android yang dirancang khusus bagi *riders*, komunitas *touring*, dan pelancong. Dengan Ngekor, seorang "Leader" dapat merekam rutenya, dan para anggota ("Followers") dapat menyusul menggunakan fitur navigasi panduan arah, bahkan di area yang minim sinyal internet.

---

## ✨ Fitur Utama

- **Real-Time Leader Tracking**: Menampilkan *Live Polyline* rute Leader di peta teman secara seketika (*real-time*).
- **Offline Mode (No Blank Spots)**: Menggunakan WorkManager dan Room Database. Aplikasi tetap merekam titik koordinat GPS secara lokal ketika kehilangan sinyal internet (misal: di pegunungan), dan akan melakukan sinkronisasi otomatis (*batch-upload*) ke Firestore saat internet kembali menyala.
- **On-Device Route AI**: 
  - *Kalman Filter* untuk menghaluskan tangkapan sinyal GPS yang tidak rapi (bergerigi).
  - *Dynamic Time Warping (DTW)* untuk memberikan persentase skor akurasi rute yang disusul.
  - Deteksi otomatis *Off-Route* (melenceng >50m) berbasis jarak *Haversine*.
- **Waypoint Emojis**: Leader dapat menjatuhkan *marker* emoji (⛽ Bensin, ⚠️ Bahaya, ☕ Istirahat) di titik tertentu pada peta, yang langsung muncul di layar pengikut.
- **Trip Analytics**: Rekap akhir konvoi lengkap (jarak tempuh, kecepatan rata-rata, waktu, dan elevasi) yang siap dibagikan (Share) ke media sosial.
- **Smart Battery Usage**: Pengambilan lokasi pintar (*FusedLocationProviderClient*), semakin pelan kendaraan melaju, *ping* GPS dikurangi untuk menghemat baterai.

## 🛠 Spesifikasi & Teknologi

Aplikasi ini dibangun menggunakan arsitektur modern Android (MVVM) dan prinsip *Clean Architecture* (meskipun belum terpisah per-*module*).

- **Bahasa Pemrograman:** Kotlin
- **UI Framework:** Jetpack Compose (Modern Declarative UI)
- **Arsitektur:** MVVM (Model - View - ViewModel)
- **Asynchrony:** Kotlin Coroutines & Flow (`StateFlow`, `SharedFlow`)
- **Dependency Injection:** Dagger-Hilt
- **Peta & Lokasi:** Google Maps SDK & Google Play Services Location
- **Backend & Autentikasi:** Firebase Authentication & Firestore (NoSQL)
- **Penyimpanan Lokal:** Room Database (SQLite)
- **Background Processing:** Foreground Services & Android WorkManager

## 🎨 Sistem Tema & Palet

Ngekor App menggunakan sistem tema unik yang tidak hanya terpaku pada *Dark/Light Mode*. Terdapat fitur penggantian tema dengan 3 opsi:
1. **Auto (Default):** Tema otomatis yang menggunakan variasi warna *random* dari palet resmi secara bergantian setiap kali aplikasi memuat komponen.
2. **Terang (Light)**
3. **Gelap (Dark)**

*Official Color Palette:*
- `#293681` (Deep Navy)
- `#4274D9` (Royal Blue)
- `#95CCDD` (Soft Cyan)
- `#D0E7E6` (Misty Mint)

## 📖 Dokumentasi (Docs)

Seluruh dokumentasi teknis, mulai dari Rencana Implementasi (Implementation Plan), Tutorial Firebase, hingga *Walkthrough* penulisan kode harian (disusun berdasarkan tanggal) dapat ditemukan di dalam folder `/Docs`.

---
*Dikembangkan dengan ❤️ untuk para petualang jalanan. Pantang hilang di jalan!*
