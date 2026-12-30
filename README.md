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


---

### 5. Pengembangan Fitur Jadwal Olahraga

**Tanggal:** 23 Desember 2026  
**Status:** Implementasi selesai

#### Aktivitas yang Dilakukan
- Mengembangkan fitur pengelolaan jadwal olahraga pada aplikasi Android menggunakan Kotlin dan Jetpack Compose.
- Membuat model data `ScheduleItem` dan `ScheduleRequest` untuk kebutuhan pertukaran data dengan backend.
- Mengintegrasikan endpoint REST API jadwal olahraga:
  - `GET /jadwal` — Menampilkan daftar jadwal.
  - `GET /jadwal/:id` — Mengambil detail jadwal.
  - `POST /jadwal` — Menambahkan jadwal.
  - `PUT /jadwal/:id` — Memperbarui jadwal.
  - `DELETE /jadwal/:id` — Menghapus jadwal.
- Membuat `ScheduleRepository.kt` sebagai penghubung antara aplikasi Android dan backend.
- Membuat `ScheduleViewModel.kt` untuk mengelola state, proses pemuatan data, serta operasi CRUD.
- Mengembangkan `ScheduleScreen.kt` untuk menampilkan dan mengelola jadwal olahraga.
- Menghubungkan fitur jadwal dengan Dashboard dan sistem navigasi aplikasi.

#### Hasil Pengembangan
Fitur Jadwal Olahraga telah diimplementasikan dengan dukungan operasi CRUD dan integrasi REST API. Pengelolaan data dilakukan melalui ViewModel dan Repository dengan autentikasi token JWT.

---

### 6. Pengembangan Fitur Target Olahraga

**Tanggal:** 23 Desember 2026  
**Status:** Implementasi selesai

#### Aktivitas yang Dilakukan
- Mengembangkan fitur Target Olahraga untuk membantu pengguna menetapkan dan mengelola sasaran aktivitas fisik.
- Menyesuaikan model data Android dengan struktur tabel `target_olahraga` pada database MySQL.
- Membuat `TargetModels.kt` yang terdiri dari:
  - `TargetItem`
  - `TargetRequest`
- Menambahkan endpoint Target Olahraga pada `ApiService.kt`:
  - `GET /target` — Menampilkan daftar target.
  - `GET /target/:id` — Mengambil detail target.
  - `POST /target` — Menambahkan target.
  - `PUT /target/:id` — Memperbarui target.
  - `DELETE /target/:id` — Menghapus target.
- Membuat `TargetRepository.kt` untuk menghubungkan aplikasi dengan backend menggunakan token autentikasi.
- Membuat `TargetViewModel.kt` untuk mengelola data, state, loading, dan pesan hasil operasi.
- Membuat `TargetScreen.kt` menggunakan Jetpack Compose dengan komponen:
  - Daftar target olahraga.
  - Form tambah dan edit target.
  - Detail target.
  - Konfirmasi penghapusan.
  - Informasi durasi, periode, tanggal, dan status target.
- Mengintegrasikan fitur Target Olahraga ke Dashboard melalui menu Target Olahraga.
- Memperbarui `NavGraph.kt` dengan penambahan route `TARGETS` dan `TargetViewModel`.

#### Hasil Pengembangan
Fitur Target Olahraga telah diimplementasikan dengan operasi CRUD yang terhubung ke REST API backend. Data target mencakup nama target, durasi dalam menit, periode, tanggal mulai, tanggal selesai, dan status.

Pengelolaan data target menggunakan autentikasi JWT sehingga target dapat dikelola berdasarkan akun pengguna yang sedang masuk.

**Catatan:** Perhitungan persentase progres target berdasarkan akumulasi aktivitas olahraga dalam periode target belum diimplementasikan dan menjadi pengembangan lanjutan.

---

### 7. Pembaruan Integrasi dan Struktur Aplikasi

**Tanggal:** 23 Desember 2026  
**Status:** Implementasi selesai

#### Aktivitas yang Dilakukan
- Memperbarui `ApiService.kt` untuk mengintegrasikan endpoint aktivitas, jadwal, dan target olahraga dalam satu interface.
- Memperbarui `HomeScreen.kt` untuk menghubungkan menu Target Olahraga dengan halaman fitur target.
- Memperbarui `NavGraph.kt` untuk mengelola navigasi antara Dashboard, Aktivitas Olahraga, Jadwal Olahraga, dan Target Olahraga.
- Menggunakan pola arsitektur MVVM dengan pemisahan tanggung jawab:
  - **Model:** Mengelola struktur data.
  - **Repository:** Mengelola komunikasi dengan REST API.
  - **ViewModel:** Mengelola state dan logika aplikasi.
  - **Screen:** Menampilkan antarmuka pengguna menggunakan Jetpack Compose.

#### Hasil Pengembangan
Struktur aplikasi FitTrack semakin terintegrasi dengan backend Express.js dan database MySQL. Fitur Aktivitas Olahraga, Jadwal Olahraga, dan Target Olahraga telah memiliki struktur implementasi Android yang terpisah dan terhubung melalui sistem navigasi aplikasi.

---

### 8. Pengembangan Fitur Statistik Olahraga
**Tanggal: 24 Desember 2026**

**Status: Build berhasil**

Aktivitas yang Dilakukan
- Mengembangkan fitur Statistik Olahraga untuk menampilkan ringkasan perkembangan aktivitas fisik pengguna.
- Membuat StatisticsRepository.kt untuk mengambil data aktivitas dan daftar olahraga melalui ApiService.kt.
- Menggunakan endpoint GET /aktivitas dan GET /olahraga sebagai sumber data statistik.
- Membuat StatisticsViewModel.kt untuk mengolah data aktivitas yang diterima dari backend.
- Mengimplementasikan perhitungan statistik yang meliputi:
  - Total aktivitas olahraga.
  - Total durasi olahraga.
  - Rata-rata durasi setiap aktivitas.
  - Pengelompokan aktivitas berdasarkan jenis olahraga.
  - Pengelompokan aktivitas berdasarkan intensitas.
- Membuat StatisticsScreen.kt menggunakan Jetpack Compose untuk menampilkan ringkasan statistik dan visualisasi sederhana berupa indikator progres.
- Menambahkan route STATISTICS pada NavGraph.kt.
- Menghubungkan menu Statistik pada HomeScreen.kt dengan halaman Statistik Olahraga.

**Hasil Pengembangan**
Fitur Statistik Olahraga berhasil diimplementasikan dan berhasil melalui proses Build. Data statistik dihitung dari data aktivitas olahraga yang diperoleh melalui REST API, sehingga ringkasan aktivitas dapat ditampilkan berdasarkan data pengguna.

### 9. Pengembangan Fitur Profil Pengguna
**Tanggal: 25 Desember 2026**

**Status: Implementasi kode**

Aktivitas yang Dilakukan
- Mengembangkan fitur Profil Pengguna untuk memungkinkan pengguna melihat dan mengelola informasi akun.
- Membuat ProfileModels.kt untuk menangani data pembaruan profil dan respons foto profil.
- Menambahkan endpoint profil pada ApiService.kt:
  - PUT /profile — Memperbarui nama dan email pengguna.
  - POST /profile/photo — Mengunggah foto profil.
  - DELETE /profile/photo — Menghapus foto profil.
- Menggunakan Retrofit dengan dukungan @Multipart dan MultipartBody.Part untuk proses unggah foto.
- Membuat ProfileRepository.kt untuk menghubungkan proses pengelolaan profil dengan backend menggunakan token autentikasi.
- Membuat ProfileViewModel.kt untuk mengelola data profil, state, proses pembaruan, serta unggah dan penghapusan foto.
- Mengembangkan ProfileScreen.kt menggunakan Jetpack Compose dengan komponen:
  - Informasi nama dan email pengguna.
  - Form edit profil.
  - Pemilihan foto profil dari galeri.
  - Tampilan foto profil.
  - Fitur unggah dan hapus foto profil.
- Mengintegrasikan halaman Profil Pengguna ke Dashboard dan menambahkan route PROFILE pada NavGraph.kt.
- Menyesuaikan proses unggah foto dengan field multipart foto sesuai konfigurasi backend.

**Hasil Pengembangan**
Struktur implementasi fitur Profil Pengguna telah dibuat dan dihubungkan dengan endpoint backend untuk pembaruan informasi akun serta pengelolaan foto profil. Pengujian fungsional dan verifikasi Build untuk fitur ini masih perlu dilakukan.

---

### 10. Penyempurnaan Dashboard User dan Integrasi Statistik

**Tanggal: 30 Desember 2026**

**Status: Implementasi selesai**

#### Aktivitas yang Dilakukan

- Menyempurnakan `HomeScreen.kt` sebagai halaman Dashboard User menggunakan Kotlin dan Jetpack Compose.
- Mengintegrasikan `ActivityViewModel` untuk mengambil dan mengolah data aktivitas olahraga pengguna.
- Mengintegrasikan `TargetViewModel` untuk mengambil data target olahraga pengguna.
- Mempertahankan desain antarmuka Dashboard User yang terdiri dari beberapa bagian utama:
  - Header FITTRACK dan akses menuju Profil Pengguna.
  - Sapaan pengguna dan informasi tanggal.
  - Kartu utama untuk memulai pencatatan aktivitas.
  - Daily Summary.
  - Your Progress.
  - Activity Statistics.
  - Weekly Progress.
  - Target Progress.
  - Explore FitTrack.
  - Recommended For You.
  - Tombol Logout.

#### Pengembangan Dashboard dan Perhitungan Data

1. **Daily Summary** — Menampilkan jumlah aktivitas, total durasi, dan rata-rata durasi olahraga yang dilakukan pada hari berjalan.

2. **Your Progress** — Menampilkan total seluruh aktivitas yang tercatat, akumulasi durasi olahraga, dan rata-rata durasi setiap aktivitas.

3. **Activity Statistics** — Menambahkan filter periode Harian, Mingguan, dan Bulanan untuk menampilkan jumlah aktivitas, total durasi, serta rata-rata durasi berdasarkan periode yang dipilih.

4. **Weekly Progress** — Menampilkan visualisasi durasi olahraga selama tujuh hari dalam satu minggu menggunakan grafik batang sederhana.

5. **Target Progress** — Mengintegrasikan data target dengan riwayat aktivitas untuk menghitung akumulasi durasi olahraga dalam rentang tanggal mulai dan tanggal selesai target. Persentase pencapaian ditampilkan melalui indikator progres.

6. **Recommended For You** — Mengembangkan rekomendasi olahraga berdasarkan frekuensi aktivitas yang pernah dilakukan pengguna. Olahraga dengan jumlah aktivitas lebih tinggi diprioritaskan dalam daftar rekomendasi.

#### Integrasi Navigasi

- Mengintegrasikan `TargetViewModel` ke dalam `HomeScreen.kt` melalui shared ViewModel pada `NavGraph.kt`.
- Memperbarui pemanggilan `HomeScreen` agar menerima `ActivityViewModel` dan `TargetViewModel`.
- Mempertahankan seluruh navigasi menuju halaman Aktivitas, Jadwal, Target, Statistik, Riwayat, dan Profil.
- Mempertahankan pemisahan Dashboard Admin dan Dashboard User berdasarkan role pengguna.
- Mempertahankan konfirmasi sebelum pengguna melakukan Logout.

#### Hasil Pengembangan

Dashboard User berhasil disempurnakan dengan integrasi data aktivitas dan target olahraga. Informasi perkembangan pengguna kini ditampilkan melalui ringkasan aktivitas harian, progres keseluruhan, statistik berdasarkan periode, visualisasi aktivitas mingguan, serta pencapaian target olahraga.

Fitur rekomendasi olahraga juga telah ditambahkan dengan memanfaatkan riwayat aktivitas pengguna. Seluruh komponen dashboard terhubung dengan struktur navigasi aplikasi FitTrack.

---

## 11. Penyelesaian Pengembangan Aplikasi

**Tanggal: 30 Desember 2026**

**Status: Tahap pengembangan fitur utama selesai**

#### Hasil Akhir Pengembangan

Setelah melalui tahapan analisis kebutuhan, perancangan database, pengembangan backend, implementasi antarmuka, dan integrasi REST API, aplikasi FitTrack telah memiliki fitur utama berikut:

**A. Fitur Admin**
- Autentikasi Admin.
- Dashboard Admin.
- Pengelolaan kategori olahraga.
- Pengelolaan data olahraga.
- Pengelolaan data pengguna.
- Profil Admin.

**B. Fitur User**
- Registrasi dan Login.
- Dashboard User.
- Pencatatan dan pengelolaan aktivitas olahraga.
- Pengelolaan jadwal olahraga.
- Pengelolaan target olahraga.
- Riwayat aktivitas olahraga.
- Statistik perkembangan olahraga.
- Profil Pengguna.
- Ringkasan aktivitas harian.
- Progres keseluruhan aktivitas.
- Statistik harian, mingguan, dan bulanan pada dashboard.
- Visualisasi progres aktivitas mingguan.
- Pemantauan pencapaian target olahraga.
- Rekomendasi olahraga berdasarkan riwayat aktivitas.

#### Arsitektur Aplikasi

Pengembangan aplikasi menggunakan arsitektur MVVM dengan pembagian tanggung jawab sebagai berikut:

- **Model:** Mendefinisikan struktur data yang digunakan aplikasi.
- **Repository:** Menangani komunikasi dan pertukaran data dengan REST API.
- **ViewModel:** Mengelola state aplikasi, proses pemuatan data, dan logika pengolahan data.
- **UI / Screen:** Menampilkan antarmuka menggunakan Jetpack Compose.
- **Navigation:** Mengatur perpindahan halaman menggunakan Navigation Compose.

#### Penutup

Aplikasi FitTrack dikembangkan sebagai aplikasi manajemen dan pemantauan aktivitas fisik serta olahraga harian berbasis Android. Pengembangan ini mengintegrasikan teknologi Kotlin, Jetpack Compose, MVVM, Retrofit, Node.js, Express.js, dan MySQL untuk menyediakan sistem pencatatan serta pemantauan aktivitas olahraga secara terstruktur.
