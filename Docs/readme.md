## 📋 Implementation Plan: Ngekor App (Kotlin + MVVM)

### Fase 0: Prepare
- [ ] Gunakan `com.yogiario.ngekorapps` untuk nama package.
- [ ] Wajib ada splash screen. **[Batasan Play Store]:** Gunakan *library* resmi `androidx.core:core-splashscreen` agar mematuhi standar UI Android 12 ke atas. Jangan menggunakan *Activity* kustom terpisah karena tidak lagi direkomendasikan.
- [ ] Pop up izin gunakan library yang paling banyak digunakan di Playstore. **[Batasan Play Store]:** Untuk ekosistem Jetpack Compose, gunakan fungsi standar `rememberLauncherForActivityResult` atau *library* khusus Compose yang sangat populer seperti **Accompanist Permissions**.
- [ ] **[Wajib Play Store] Prominent Disclosure UI:** Sebelum aplikasi meminta izin lokasi melalui *pop-up* bawaan sistem Android, aplikasi *wajib* menampilkan layar/dialog buatan sendiri terlebih dahulu yang menjelaskan dengan transparan *kenapa* aplikasi Ngekor membutuhkan akses lokasi (terutama di latar belakang). **[Tambahan Draf Teks]:** *"Izin Lokasi di Latar Belakang. Aplikasi Ngekor mengumpulkan data lokasi Anda untuk mengaktifkan fitur Perekaman Rute Konvoi dan Susul Teman secara real-time. Data lokasi ini akan terus dikumpulkan dan dibagikan secara aman kepada teman di dalam grup Anda meskipun aplikasi sedang ditutup atau tidak digunakan di layar. [Tombol: Batal] [Tombol: Saya Mengerti]"*
- [ ] **[Wajib Play Store] Privacy Policy:** Siapkan satu tautan (URL) halaman Kebijakan Privasi yang dapat diakses publik. Google mewajibkan ini untuk semua aplikasi yang mengumpulkan data lokasi dan data *login*.
- [ ] Ada Folder Template kita gunakan tamplan/UInya itu bisa?
- [ ] Ada folder Docs itu adalah tempat dimana anda menyimpan Mardown pembuatan aplikasi Walkthrough aplikasi dengan format walk(tanggal dan waktu edit file).md misal walk_17_08_1945_08.00AM.md contoh [[walk_17_07_2017_09.44PM]]
- [ ] nah jangan lupa repo kita adalah `https://github.com/useripx/ngekor.git` kita upload kesitu dengan branch main sebagai utama dan develop adalah branch beta kita anda bisa push ke develpo jangan ke main ya

### Fase 1: Setup Fondasi & Sistem Pertemanan
Fokus pada inisialisasi *project* dan gerbang privasi agar rute tidak bocor ke sembarang orang.
- [ ] Inisialisasi *project* Android dengan Jetpack Compose & Kotlin Coroutines.
- [ ] Setup struktur folder MVVM (View, ViewModel, Repository, Model, Di/Hilt).
- [ ] Integrasi Firebase Authentication (Login/Register).
- [ ] Setup koleksi `Users` dan `Friends` di Firestore.
- [ ] Buat UI/UX untuk menambah teman (via ID/QR Code).
- [ ] **[Wajib Play Store] Fitur Hapus Akun:** Google Play mewajibkan seluruh aplikasi yang menyediakan fitur *login* atau pembuatan akun untuk memberikan tombol "Hapus Akun" atau "Hapus Data" di dalam aplikasi (biasanya diletakkan di menu Profil/Pengaturan).
- [ ] Berikan Tutorial Lengkap untuk saya setup Firebase.

### Fase 2: Core Location Engine & Optimalisasi Baterai
Fokus merekam koordinat di latar belakang tanpa dimatikan oleh sistem Android, sekaligus menjaga daya baterai (*Fitur #1*).
- [ ] Setup **Foreground Service** dengan notifikasi persisten agar aplikasi tetap hidup. **[Batasan Play Store]:** Wajib mendeklarasikan tipe *service* dengan atribut `foregroundServiceType="location"` di dalam file `AndroidManifest.xml`.
- [ ] Gunakan `FusedLocationProviderClient` untuk *tracking* koordinat.
- [ ] **[Fitur #1]** Implementasi *Efficient Battery Usage*: Atur *interval update* lokasi (misal: makin cepat laju kendaraan, makin sering ping GPS; kalau diam/macet, ping dikurangi).
- [ ] Simpan kordinat yang ditangkap ke dalam `StateFlow` di ViewModel.
- [ ] **[Wajib Play Store] Permintaan Izin Bertahap:** Meminta akses *Background Location* tidak boleh berbarengan. Aplikasi harus meminta izin *Foreground Location* (Saat aplikasi digunakan) terlebih dahulu. Jika sudah disetujui pengguna, barulah aplikasi boleh meminta akses lokasi di latar belakang.

### Fase 3: Mode Offline & Local Storage (*Fitur #3*)
Jaring pengaman saat rombongan melewati jalur pegunungan atau hutan yang *blank spot*.
- [ ] Setup **Room Database** (SQLite) dengan entitas `RouteEntity`.
- [ ] **[Fitur #3]** *No Internet Needed*: Tulis logika di Repository agar setiap titik GPS disimpan ke Room terlebih dahulu (perekaman rute hanya butuh GPS, bukan internet).
- [ ] Buat *WorkManager* untuk mendeteksi kembalinya koneksi internet.
- [ ] Jika internet *online*, jalankan proses *batch-upload* dari Room ke Firestore, lalu bersihkan data lokal.

### Fase 4: Rendering Peta & Interaksi Marker
Menampilkan data lokasi menjadi visual yang interaktif bagi *leader* dan anggota konvoi.
- [ ] **[Fitur #2]** *Multiple Map Options*: Setup pustaka peta yang modular sehingga *user* bisa *switch* antara Google Maps, Mapbox, atau tampilan *Satellite* via UI.
- [ ] Render data dari ViewModel menjadi garis *Polyline* di atas peta.
- [ ] **[Fitur #8]** *Waypoint Emojis*: Buat fitur di mana *Leader* bisa menekan tombol di peta untuk *drop marker* dengan emoji (misal: ⛽ untuk pom bensin, ⚠️ untuk jalan berlubang/razia, ☕ untuk tempat istirahat).

### Fase 5: Real-Time Sync & Fitur "Susul"
Inilah nyawa utama aplikasi Ngekor, di mana teman yang tertinggal bisa mengejar *Leader*.
- [ ] Buat *SnapshotListener* di Firestore agar aplikasi teman menerima *update* Polyline *Leader* secara *real-time*.
- [ ] Render garis Polyline *Leader* di peta teman dengan warna yang berbeda (misal: garis biru).
- [ ] **[Fitur #4]** *Route Guidance*: Integrasikan API Navigasi (seperti Mapbox Navigation SDK) agar rute garis yang dibuat *Leader* bisa diubah menjadi instruksi navigasi *turn-by-turn* (belok kiri/kanan) untuk teman yang menyusul.

### Fase 6: Analytics, AI, & Statistik (*Fitur #5*)
Polesan akhir untuk memberikan nilai tambah dan peringatan dini.
- [ ] Buat *utility function* (AI sederhana) untuk mendeteksi jika teman melenceng >50 meter dari garis Polyline *Leader*, dan bunyikan alarm.
- [ ] **[Fitur #5]** *Track Statistics*: Buat *dashboard* rekap di akhir perjalanan yang menghitung total jarak (km), kecepatan rata-rata, waktu tempuh, dan perubahan elevasi.
- [ ] Buat fitur *share screenshot* rute beserta statistiknya ke sosial media atau grup WhatsApp.