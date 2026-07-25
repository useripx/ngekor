## 🎨 UI/UX Implementation Plan: Ngekor App (Jetpack Compose)

### Fase 0. Pembuatan Logo Aplikasi
- [ ] Anda diwajibkan membuat Logo APlikasi Kita yang sesuai tema kita saya ada saran gimana kalau gamba bola dunia yang dibawahnya ada ekor ya logo mirip mozilla lah tapi versi kita, atau ada desain lain juga boleh, intinya harus selaras
- [ ] Pallet Warna gunakan `https://colorhunt.co/palette/2936814274d995ccddd0e7e6` alternatif  #293681 #4274D9#95CCDD #D0E7E6
- [ ] Wajib ada tombol pengganti tema gelap terang atau auto jadi warnya bisa berunah ketika aplikasi di jalankan


### Fase 1. Layar Autentikasi & Profil (Auth Screen)

Layar pertama saat aplikasi dibuka, fokus pada _login_ dan pengelolaan identitas.

- [ ] **Hero Section:** Logo "Ngekor" dan _tagline_ (misal: "Pantang Hilang di Jalan").
    
- [ ] **Input Fields:** _Text field_ untuk Email/No. HP dan Password.
    
- [ ] **Action Buttons:** Tombol `Masuk`, `Daftar Baru`, dan opsi `Login with Google`.
    
- [ ] **(Pop-up) QR Code Profil:** Komponen _dialog/modal_ untuk menampilkan QR Code unik _user_ agar mudah di-_scan_ teman saat ingin menambahkan kontak.
    

### Fase 2. Layar Beranda (Dashboard / Home Screen)

Pusat kontrol aplikasi tempat _user_ mengatur pertemanan dan memulai konvoi.

- [ ] **Top Bar:** Foto profil _user_ dan indikator status sinkronisasi awan (_Online/Offline_).
    
- [ ] **Section "Mulai Konvoi" (Leader):** Tombol aksi utama (besar dan mencolok) bertuliskan `Buat Rute Baru` atau `Mulai Merekam`.
    
- [ ] **Section "Susul Teman" (Follower):** _LazyColumn_ (List) yang menampilkan konvoi teman yang sedang aktif. Tiap _item_ berisi: Nama Leader, Lokasi Terakhir, dan tombol `Susul Sekarang`.
    
- [ ] **Section "Teman Saya":** Daftar teman.
    
- [ ] **Floating Action Button (FAB):** Tombol `+ Tambah Teman` (membuka kamera untuk _scan QR_ atau _input_ ID).
    

### Fase 3. Layar Peta Utama (Leader Tracking Screen)

Layar yang dilihat oleh Leader saat merekam perjalanan. UI harus bersih agar fokus ke jalan.

- [ ] **Full Screen Map:** Komponen peta utama yang memenuhi layar.
    
- [ ] **Layer Selector (FAB):** Tombol kecil melayang di sudut peta untuk memilih _Multiple Map Options_ (Default Mapbox, Satellite, Google).
    
- [ ] **Top Status Bar (Penting untuk Fitur #3):** Label indikator sinyal GPS dan teks kecil "Menyimpan ke Lokal (Offline)" atau "Live Syncing" jika ada internet.
    
- [ ] **Waypoint Emoji Bar:** Deretan tombol _icon_ di sisi layar (misal: ⛽, ⚠️, ☕, 📸) untuk melempar _marker_ secara cepat ke titik koordinat saat itu.
    
- [ ] **Bottom Sheet (Draggable):** Panel di bawah yang bisa ditarik ke atas berisi:
    
    - Teks _Live Speed_ (Kecepatan saat ini).
        
    - Jarak tempuh (km) dan durasi (jam/menit).
        
    - Tombol kontrol besar: `Pause`, `Resume`, dan `Selesaikan Perjalanan`.
        

### Fase 4. Layar Navigasi Menyusul (Guidance / Follower Screen)

Layar yang dilihat oleh teman yang tertinggal. Fokus pada visibilitas rute dan navigasi.

- [ ] **Full Screen Map:** Menampilkan peta, posisi saat ini (ikon motor/mobil), dan _Polyline_ (garis rute) milik Leader.
    
- [ ] **Top Guidance Card (Fitur #4):** Kartu navigasi bergaya _turn-by-turn_ di bagian atas layar (misal: ikon panah ↰ dengan teks "Belok kiri di perempatan depan").
    
- [ ] **Alert Banner (Overlay):** Muncul otomatis berwarna merah jika sistem mendeteksi _user_ keluar dari garis jalur Leader (Off-Route Warning).
    
- [ ] **Bottom Info Panel:**
    
    - Jarak dengan Leader (misal: "Leader 2 km di depan").
        
    - ETA (Estimasi Waktu Menyusul).
        
- [ ] **Camera Controls:** Tombol aksi melayang `Fokus ke Saya` dan `Lihat Posisi Leader`.
    

### Fase 5. Layar Ringkasan Perjalanan (Track Statistics Screen)

Layar laporan setelah Leader menekan tombol `Selesaikan Perjalanan` (_Fitur #5_).

- [ ] **Miniature Map View:** Kotak statis di bagian atas menampilkan gambaran utuh garis rute dari _Start_ sampai _Finish_.
    
- [ ] **Statistics Grid:** Tampilan bergaya kotak-kotak (_grid_) berisi:
    
    - 📏 Total Jarak
        
    - ⏱️ Waktu Tempuh
        
    - ⚡ Kecepatan Rata-rata & Maksimal
        
    - ⛰️ Perubahan Elevasi (Naik/Turun)
        
- [ ] **List Waypoint:** Daftar riwayat emoji yang dijatuhkan di jalan beserta nama lokasinya (opsional).
    
- [ ] **Action Buttons:**
    
    - `Simpan Riwayat`
        
    - `Share Screenshot & Statistik` (Membuka _intent_ bagikan ke aplikasi lain).