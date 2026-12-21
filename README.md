# FitTrack

### Aplikasi Manajemen dan Pemantauan Aktivitas Fisik serta Olahraga Harian Berbasis Android

## Deskripsi Project

**FitTrack** merupakan aplikasi mobile berbasis Android yang dirancang untuk membantu pengguna mencatat dan memantau aktivitas olahraga sehari-hari.

Aplikasi ini menyediakan fitur pengelolaan jadwal, target, serta riwayat olahraga berdasarkan jenis, tanggal, durasi, dan intensitas. Data aktivitas disimpan dalam database dan ditampilkan dalam bentuk riwayat serta statistik perkembangan untuk membantu pengguna membangun kebiasaan olahraga yang lebih teratur.

Aplikasi ini dikembangkan menggunakan **Kotlin dan Jetpack Compose** sebagai project akhir mata kuliah Pengembangan Aplikasi Mobile (PAM) 2026.

## Informasi Project

| **Keterangan** | **Informasi** |
|---|---|
| Nama Project | FitTrack |
| Tema | Kesehatan |
| Lingkup | Aktivitas Fisik dan Olahraga Harian |
| Platform | Android |
| Bahasa Pemrograman | Kotlin |
| UI Framework | Jetpack Compose |
| Arsitektur | MVVM |
| Backend | Node.js & Express.js |
| Database | MySQL |

## Identitas Mahasiswa

| **Keterangan** | **Informasi** |
|---|---|
| Nama | Salwa Anjaini Futri Endsani |
| NIM | 20240140139 |
| Mata Kuliah | Pengembangan Aplikasi Mobile (PAM) |

## Teknologi yang Digunakan

- **Kotlin** — Bahasa pemrograman aplikasi Android.
- **Jetpack Compose** — Pengembangan antarmuka aplikasi.
- **MVVM** — Arsitektur pemisahan tampilan dan logika aplikasi.
- **Navigation Compose** — Navigasi antarlayar aplikasi.
- **Retrofit** — Komunikasi HTTP antara aplikasi Android dan backend.
- **Gson** — Konversi data JSON ke objek Kotlin.
- **Kotlin Coroutines** — Penanganan proses asynchronous.
- **Node.js & Express.js** — Pengembangan backend REST API.
- **MySQL** — Penyimpanan data relasional.
- **JWT (JSON Web Token)** — Autentikasi pengguna.
- **Local File Storage** — Penyimpanan dan pembacaan file lokal.

## Fitur Utama yang Direncanakan

### Admin

- Mengelola kategori olahraga.
- Mengelola data olahraga.
- Melihat dan mengelola data pengguna.

### User

- Melakukan registrasi dan login.
- Melihat kategori dan daftar olahraga.
- Menambahkan, mengubah, menghapus, dan mencari aktivitas olahraga.
- Mengelola jadwal olahraga.
- Menentukan dan mengelola target olahraga.
- Melihat riwayat aktivitas olahraga.
- Melihat statistik perkembangan olahraga.
- Mengelola profil pengguna.

Seluruh fitur dikembangkan secara bertahap berdasarkan kebutuhan yang telah ditentukan dalam dokumen SRS.

## Progress Pengembangan

### 1. Penyusunan Software Requirements Specification (SRS)

**Periode: 14 Desember 2026**

**Status: Completed**

Pada tahap ini dilakukan analisis kebutuhan dan penyusunan dokumen **Software Requirements Specification (SRS)** sebagai dasar perancangan dan pengembangan aplikasi FitTrack.

Kegiatan yang dilakukan:

1. **Identifikasi Konsep Aplikasi** — Menentukan tujuan, ruang lingkup, dan fungsi utama aplikasi FitTrack.
2. **Identifikasi Pengguna** — Menentukan dua jenis pengguna, yaitu Admin dan User, beserta hak akses masing-masing.
3. **Analisis Kebutuhan Fungsional** — Mengidentifikasi fitur autentikasi, dashboard, pengelolaan kategori, olahraga, aktivitas, jadwal, target, riwayat, statistik, dan profil.
4. **Analisis Kebutuhan Nonfungsional** — Menentukan kebutuhan performa, keamanan, keandalan, dan kemudahan penggunaan aplikasi.
5. **Perancangan Teknologi** — Menentukan Kotlin, Jetpack Compose, MVVM, REST API, MySQL, dan JWT.
6. **Perancangan Entitas Data** — Mengidentifikasi enam entitas utama, yaitu `users`, `kategori_olahraga`, `olahraga`, `aktivitas_olahraga`, `jadwal_olahraga`, dan `target_olahraga`.
7. **Penyusunan Dokumen SRS** — Menyusun spesifikasi kebutuhan sistem sebagai pedoman implementasi aplikasi.

**Hasil:** Dokumen Software Requirements Specification (SRS) FitTrack selesai disusun dan digunakan sebagai acuan pengembangan.

### 2. Perancangan Database dan Pengembangan Backend REST API

**Periode: 15–16 Desember 2026**

**Status: Completed**

Tahap ini berfokus pada pembangunan backend menggunakan **Node.js, Express.js, dan MySQL** untuk menyediakan layanan REST API yang akan digunakan oleh aplikasi Android.

Kegiatan yang dilakukan:

1. **Inisialisasi Backend** — Membuat struktur project backend menggunakan Node.js dan Express.js.
2. **Konfigurasi Database MySQL** — Membuat dan menghubungkan database `fittrack_db` dengan backend.
3. **Health Check API** — Membuat endpoint `/health` untuk memeriksa status server dan koneksi database.
4. **Implementasi Autentikasi** — Mengembangkan endpoint registrasi, login, dan pemeriksaan identitas pengguna melalui `/auth/register`, `/auth/login`, dan `/auth/me`.
5. **Implementasi JWT** — Menggunakan JSON Web Token sebagai mekanisme autentikasi pengguna.
6. **Category Management** — Mengembangkan operasi Create, Read, Update, Delete, dan Search (CRUDS) untuk kategori olahraga.
7. **Role-Based Authorization** — Menerapkan dan menguji pembatasan akses berdasarkan role Admin pada pengelolaan kategori.
8. **Sport Management** — Mengembangkan operasi CRUDS untuk pengelolaan data olahraga.
9. **Pengujian REST API** — Melakukan pengujian endpoint menggunakan Postman untuk memastikan proses komunikasi dan pengelolaan data berjalan dengan baik.

**Hasil:** Backend berhasil terhubung dengan database MySQL. Endpoint health check, autentikasi, pengelolaan kategori, dan pengelolaan data olahraga telah dikembangkan serta diuji.

### 3. Inisialisasi Android dan Integrasi dengan Backend

**Periode: 17 Desember 2026**

**Status: Completed**

Tahap ini berfokus pada pembangunan fondasi aplikasi Android menggunakan Kotlin dan Jetpack Compose, serta menghubungkannya dengan backend REST API yang telah dikembangkan.

Kegiatan yang dilakukan:

Inisialisasi Project Android — Membuat project FitTrack menggunakan Android Studio dengan package com.example.fittrack.

Konfigurasi Gradle — Menambahkan dependensi Retrofit, Gson, OkHttp, Navigation Compose, ViewModel Compose, dan Kotlin Coroutines.

Konfigurasi Internet — Menambahkan permission Internet dan konfigurasi koneksi HTTP untuk kebutuhan pengembangan lokal.

Pembuatan Model Data — Membuat ApiResponse.kt dan AuthModels.kt untuk menangani struktur respons API serta data autentikasi pengguna.

Konfigurasi API Service — Membuat ApiService.kt untuk mendefinisikan endpoint health check, registrasi, login, dan pengambilan profil pengguna.

Konfigurasi Retrofit — Membuat RetrofitClient.kt sebagai penghubung aplikasi Android dengan backend REST API.

Pembuatan Auth Repository — Membuat AuthRepository.kt untuk menangani komunikasi autentikasi, pengambilan profil, dan pengelolaan sesi pengguna.

Pembuatan Auth ViewModel — Membuat AuthViewModel.kt untuk mengelola state autentikasi dan validasi input.

Integrasi Android dengan Backend — Menghubungkan aplikasi Android dengan server backend melalui alamat 10.0.2.2:3000 pada Android Emulator.

Pengujian Koneksi API — Memastikan aplikasi Android berhasil menerima respons health check dari backend.

Hasil: Aplikasi Android berhasil dijalankan pada emulator dan terhubung dengan backend. Informasi status server ditampilkan sebagai online dan database sebagai connected. Fondasi komunikasi API serta pengelolaan autentikasi berhasil disiapkan.

### 4. Pengembangan UI Autentikasi dan Navigasi Aplikasi

**Periode: 18 Desember 2026**

**Status: Completed**

Tahap ini berfokus pada pembangunan antarmuka autentikasi dan navigasi awal aplikasi menggunakan Jetpack Compose dan Navigation Compose.

Kegiatan yang dilakukan:

Pembuatan Struktur Package UI — Menyusun package ui.screens, ui.navigation, dan ui.components untuk memisahkan komponen antarmuka aplikasi.

Implementasi Login Screen — Membuat halaman login dengan input email dan password.

Implementasi Register Screen — Membuat halaman registrasi dengan input nama, email, password, dan konfirmasi password.

Validasi Form Registrasi — Menambahkan pemeriksaan kolom wajib, format email, panjang password, dan kesesuaian konfirmasi password.

Implementasi Splash Screen — Membuat halaman pembuka aplikasi sebelum pengguna diarahkan ke halaman berikutnya.

Implementasi Home Screen — Membuat halaman Dashboard sementara sebagai tujuan navigasi setelah autentikasi berhasil.

Implementasi Navigation Graph — Menghubungkan alur navigasi Splash Screen, Login, Register, dan Dashboard.

Integrasi MainActivity — Menghubungkan Navigation Graph dengan MainActivity.kt sebagai titik awal aplikasi.

Hasil: Antarmuka Login dan Register berhasil dibuat, validasi formulir registrasi ditambahkan, serta navigasi awal aplikasi berhasil dijalankan pada Android Emulator hingga pengguna dapat mencapai Dashboard sementara.
