# Tutorial Setup Firebase (Bagian 2): Mendaftarkan Aplikasi & Mengunduh google-services.json

Melanjutkan dari `firebase0.md`, kini *project* Firebase Anda sudah siap. Langkah selanjutnya adalah menghubungkan proyek tersebut dengan aplikasi Android kita (`NgekorApp`). Ikuti langkah-langkah berikut secara teliti:

## Langkah 1: Tambahkan Aplikasi Android ke Project Firebase
1. Di halaman *dashboard* Firebase Console yang sedang terbuka, carilah ikon robot Android kecil (berada di bawah teks "Get started by adding Firebase to your app"). Klik ikon **Android** tersebut.
2. Anda akan dibawa ke halaman "Add Firebase to your Android app". 
3. **Android package name**: Isi dengan tepat `com.yogiario.ngekorapps`. (Ini sangat penting dan harus sama persis).
4. **App nickname** (opsional): Boleh diisi dengan `Ngekor Android`.
5. **Debug signing certificate SHA-1** (opsional): Kosongkan saja untuk saat ini, kita bisa menambahkannya nanti saat butuh integrasi Login Google.
6. Klik tombol **Register app**.

## Langkah 2: Unduh File Konfigurasi
1. Setelah aplikasi terdaftar, Firebase akan men- *generate* sebuah file konfigurasi bernama `google-services.json`.
2. Klik tombol besar bertuliskan **Download google-services.json**. File ini akan tersimpan di komputer Anda (biasanya di folder *Downloads*).
3. **Penting:** Pastikan nama filenya benar-benar `google-services.json` (jangan sampai menjadi `google-services (1).json` atau sejenisnya).
4. Setelah berhasil diunduh, klik **Next**.

## Langkah 3: Pindahkan File ke Dalam Android Studio
1. Buka File Explorer / Finder di komputer Anda, lalu cari file `google-services.json` yang baru saja diunduh.
2. *Copy* (Salin) file tersebut.
3. Beralih ke **Android Studio**. Pada panel navigasi di sebelah kiri, ubah tampilan dari mode "Android" ke mode "Project" agar struktur foldernya lebih terlihat jelas.
4. Buka hierarki folder `NgekorApps` -> `app`.
5. *Paste* (Tempel) file `google-services.json` tepat di dalam folder `app/` tersebut.

## Langkah 4: Aktifkan Plugin Firebase di Gradle
Karena saya sudah mempersiapkan *library* Firebase sebelumnya, Anda hanya perlu menyalakan *plugin*-nya yang sempat saya matikan.
1. Di Android Studio, buka file `app/build.gradle.kts`.
2. Cari blok `plugins { ... }` di bagian paling atas.
3. Temukan baris berikut:
   ```kotlin
   // alias(libs.plugins.google.services)
   ```
4. Hapus tanda garis miring `//` sehingga barisnya menjadi aktif:
   ```kotlin
   alias(libs.plugins.google.services)
   ```
5. Klik **Sync Now** (ikon gajah) di kanan atas Android Studio untuk menyinkronkan ulang Gradle.

---

> **Langkah Selanjutnya:**
> Jika Sinkronisasi berhasil tanpa *error*, itu tandanya Firebase telah sukses terhubung! Di tutorial berikutnya (`firebase2.md`), kita akan mengaktifkan modul **Authentication**, **Firestore Database**, dan **Storage** dari Firebase Console agar siap digunakan oleh aplikasi kita.
