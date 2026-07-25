# Tutorial Setup Firebase (Bagian 1): Membuat Project Baru

Karena aplikasi Ngekor menggunakan **Firebase Authentication** dan **Firestore Database**, langkah pertama yang wajib dilakukan adalah membuat *project* di konsol Firebase. Ikuti panduan ini:

## Langkah 1: Buka Firebase Console
1. Buka browser Anda dan kunjungi halaman: [Firebase Console](https://console.firebase.google.com/).
2. Pastikan Anda sudah *login* menggunakan akun Google (email) yang ingin Anda jadikan *administrator* untuk aplikasi Ngekor.

## Langkah 2: Buat Project Baru
1. Di halaman utama Firebase Console, klik kotak besar bertuliskan **"Add project"** (atau "Buat project").
2. **Nama Project:** Masukkan nama `Ngekor App`. 
   *(Firebase akan membuatkan Project ID unik di bawahnya secara otomatis. Biarkan saja).*
3. Centang kotak persetujuan persyaratan layanan Firebase, lalu klik **Continue**.

## Langkah 3: Pengaturan Google Analytics
1. Firebase akan menanyakan apakah Anda ingin mengaktifkan Google Analytics. Mengingat kita mungkin membutuhkan analisis data nanti, biarkan pilihan ini dalam keadaan **Aktif** (*Enable Google Analytics for this project*).
2. Klik **Continue**.
3. Di layar berikutnya, Anda akan diminta memilih akun Analytics. Klik *dropdown* dan pilih **"Default Account for Firebase"**.
4. Klik **Create project**.

## Langkah 4: Tunggu Proses Selesai
1. Firebase akan membutuhkan waktu sekitar 10-20 detik untuk menyiapkan *project* Anda.
2. Saat indikator bulat sudah terisi penuh dan muncul tulisan *"Your new project is ready"*, klik **Continue**.
3. Anda akan diarahkan ke *dashboard* utama (halaman depan) *project* Firebase Anda.

---

> **Langkah Selanjutnya:**
> Di tutorial berikutnya (`firebase1.md`), kita akan mendaftarkan aplikasi Android Anda (`com.yogiario.ngekorapps`) ke dalam *project* Firebase ini dan mengunduh file kunci rahasianya (`google-services.json`).
