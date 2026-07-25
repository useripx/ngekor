# Tutorial Setup Firebase (Bagian 3): Mengaktifkan Layanan (Auth, Firestore, Storage)

Setelah aplikasi Anda sukses terhubung dengan Firebase (via `google-services.json`), langkah terakhir yang paling krusial adalah menyalakan (mengaktifkan) layanan-layanan yang akan digunakan oleh fitur *Ngekor*. 

Kembali ke halaman *dashboard* Firebase Console, dan ikuti langkah di bawah ini:

## 1. Firebase Authentication (Untuk Fitur Login)
1. Di panel menu sebelah kiri, klik menu **Build**, lalu pilih **Authentication**.
2. Klik tombol **Get started**.
3. Pilih *tab* **Sign-in method**.
4. Di bagian *Native providers*, klik **Email/Password**.
5. Nyalakan (*Enable*) *toggle* pertama "Email/Password", lalu klik **Save**.
6. (Opsional) Jika Anda ingin menyalakan *Login with Google* nantinya, Anda bisa klik **Add new provider** lalu pilih Google. (Anda akan dimintai dukungan email Anda dan SHA-1 dari Android Studio).

## 2. Cloud Firestore (Untuk Database Posisi Real-time & Data Teman)
1. Di panel menu sebelah kiri, klik **Build**, lalu pilih **Firestore Database**.
2. Klik tombol **Create database**.
3. Anda akan diminta memilih lokasi *server*. Pilih lokasi terdekat dengan Indonesia (misalnya `asia-southeast1` atau `asia-southeast2` (Jakarta)). Klik **Next**.
4. Pilih opsi **Start in test mode** (Mode pengujian), yang akan memperbolehkan aplikasi membaca dan menulis data tanpa batasan keamanan ketat selama 30 hari ke depan. Hal ini mempermudah kita dalam proses *development*.
5. Klik **Enable**.
6. Tunggu beberapa detik hingga tabel *database* kosong Anda terbuka. 

## 3. Firebase Storage (Untuk Penyimpanan Suara Walkie-Talkie / HT)
1. Di panel menu sebelah kiri, klik **Build**, lalu pilih **Storage**.
2. Klik tombol **Get started**.
3. Sekali lagi, pilih **Start in test mode** (Mode pengujian) untuk mempermudah akses unggahan, lalu klik **Next**.
4. Lokasi *server* biasanya akan otomatis mengikuti lokasi Firestore yang dipilih sebelumnya. Klik **Done**.
5. Tunggu proses pembuatan tempat penyimpanan ( *bucket* ) selesai.

---

> **🎉 Selesai!**
> Selamat, Anda telah berhasil menyelesaikan seluruh konfigurasi *backend* Firebase untuk Ngekor! Sekarang, *Authentication*, *Database*, dan *Storage* sudah menyala. Aplikasi Ngekor yang sudah saya bangun di *Android Studio* sebelumnya (Fase 1 - 7) kini siap berjalan dengan normal dan terhubung penuh ke *cloud*. Anda sudah dapat mulai mencoba me- *running* aplikasi ke perangkat (HP Android) Anda!
