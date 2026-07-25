# Dokumentasi Kendala dan Pemecahan Masalah (Troubleshooting)

Dokumen ini berisi daftar potensi *error* (kendala) yang mungkin terjadi selama pengembangan dan saat aplikasi Ngekor berjalan, beserta langkah solusinya.

## 1. Firebase Initialization Error (Aplikasi Crash Saat Dibuka)
**Gejala:** 
Aplikasi langsung *force close* saat pertama kali dijalankan dengan pesan *error* terkait `Default FirebaseApp is not initialized`.
**Penyebab:**
File konfigurasi Firebase (`google-services.json`) belum dimasukkan ke dalam modul `app/`. Plugin Google Services tidak dapat menginisialisasi Firebase di dalam `NgekorApp`.
**Solusi:**
- Buat proyek di Firebase Console.
- Daftarkan *package name* `com.yogiario.ngekorapps`.
- Unduh `google-services.json` dan letakkan di dalam folder `app/`.
- Hapus tanda komentar pada `alias(libs.plugins.google.services)` di file `app/build.gradle.kts`.

## 2. Peta Blank atau Google Maps Crash
**Gejala:**
Layar peta (`LeaderMapScreen` atau `FollowerMapScreen`) hanya menampilkan layar abu-abu, atau *crash* dengan *exception* `API_KEY_INVALID`.
**Penyebab:**
Pustaka `maps-compose` membutuhkan API Key Google Maps yang valid yang harus disematkan di dalam `AndroidManifest.xml`.
**Solusi:**
- Dapatkan API Key dari Google Cloud Console (aktifkan Maps SDK for Android).
- Tambahkan baris berikut di dalam tag `<application>` pada `AndroidManifest.xml`:
  ```xml
  <meta-data
      android:name="com.google.android.geo.API_KEY"
      android:value="API_KEY_ANDA_DI_SINI" />
  ```

## 3. Foreground Service Dihentikan Paksa (Location Tracking Berhenti)
**Gejala:**
Posisi rute *Leader* berhenti diperbarui ke Firestore setelah aplikasi di-*minimize* (layar mati).
**Penyebab:**
Sistem operasi Android menghentikan (*kill*) `LocationTrackingService` karena manajemen daya baterai yang ketat, atau pengguna belum memberikan izin *Allow all the time* untuk lokasi.
**Solusi:**
- Pastikan UI *Prominent Disclosure* yang telah kita buat (Fase 0) berhasil mengarahkan pengguna untuk memilih izin **"Allow all the time"** (Bolehkan Sepanjang Waktu).
- Minta pengguna untuk mematikan "Battery Optimization" untuk aplikasi Ngekor di pengaturan ponsel mereka.

## 4. Baterai Cepat Habis / HP Cepat Panas (Thermal Throttling)
**Gejala:**
*User* melaporkan HP menjadi sangat panas dan baterai cepat terkuras saat mengaktifkan seluruh fitur AI di layar *Settings*.
**Penyebab:**
Menjalankan algoritma matematika yang kompleks seperti *Extended Kalman Filter (EKF)*, *Fuzzy Logic*, dan *Dead Reckoning* secara stimultan membebani CPU ponsel secara terus menerus (*on-device komputasi*).
**Solusi:**
- Arahkan pengguna melalui *Tooltip Bubble (i)* di `AiSettingsScreen` untuk hanya menyalakan algoritma yang benar-benar dibutuhkan (misalnya, hanya nyalakan *Dead Reckoning* jika sadar akan melewati hutan/gunung tanpa sinyal).
- Terapkan batas *interval* (*throttle*) perhitungan pada `AiEngine.kt` agar tidak melakukan komputasi di setiap milidetik, melainkan per 3-5 detik.

## 5. Sinkronisasi Data Offline (Room ke Firestore) Gagal
**Gejala:**
Rute pengguna saat *offline* tidak pernah terkirim ke Firestore walaupun sinyal sudah kembali bagus (4G/5G).
**Penyebab:**
`SyncWorker` (WorkManager) gagal berjalan. Ini bisa terjadi karena dependensi Hilt-Work belum terhubung sempurna di `Application`, atau antrean *Worker* dibatalkan sistem.
**Solusi:**
- Pastikan konfigurasi `HiltWorkerFactory` di kelas `NgekorApp` telah berjalan tanpa *error* Injeksi.
- Periksa log koneksi internet; karena WorkManager kita konfigurasi untuk hanya berjalan jika `NetworkType.CONNECTED`.

## 6. Build Error (Kapt / Hilt)
**Gejala:**
Gagal melakukan kompilasi (*Build Failed*) di Android Studio dengan *error message* yang sangat panjang dan sulit dibaca (biasanya menunjuk ke `Dagger` atau `Kapt`).
**Penyebab:**
Kesalahan dalam *Dependency Injection* (misalnya lupa memberikan anotasi `@Inject`, atau lupa `@InstallIn` pada modul).
**Solusi:**
- Lakukan *Clean Project* -> *Rebuild Project*.
- Periksa semua *class* `ViewModel` apakah sudah memiliki `@HiltViewModel` dan parameter konstruktornya memiliki `@Inject`.
