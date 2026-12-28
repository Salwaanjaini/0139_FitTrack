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


### 10. Pengembangan Dashboard Admin dan Dashboard User
**Tanggal: 28 Desember 2026**

**Status: Pengembangan antarmuka dan penyesuaian hak akses**

Aktivitas yang Dilakukan
- Mengembangkan konsep tampilan Dashboard Admin dan Dashboard User menggunakan Jetpack Compose.
- Memisahkan kebutuhan dashboard berdasarkan role:
  - Admin: mengelola kategori olahraga, data olahraga, dan data pengguna.
  - User: mengelola aktivitas, jadwal, target, riwayat, statistik, dan profil pribadi.
- Menyusun tampilan Dashboard Admin yang memuat ringkasan sistem serta menu pengelolaan kategori olahraga, data olahraga, dan pengguna.
- Menyusun tampilan Dashboard User yang memuat ringkasan aktivitas dan durasi olahraga serta menu pencatatan aktivitas, jadwal, target, statistik, riwayat, dan profil.
- Memperjelas perbedaan antara halaman Profil Admin dan Kelola Pengguna:
  - Profil Admin menampilkan informasi akun admin yang sedang login.
  - Kelola Pengguna direncanakan menampilkan daftar seluruh akun yang terdaftar, termasuk nama, email, dan role pengguna.
- Meninjau kebutuhan pengelolaan akun dari sisi admin agar data pengguna diambil dari database, bukan hanya menampilkan akun admin yang sedang login.
Evaluasi Data Dashboard User
- Menemukan bahwa ringkasan aktivitas dan durasi pada Dashboard User masih menampilkan angka meskipun akun yang baru dibuat belum memiliki aktivitas.
- Mengidentifikasi perlunya memastikan data aktivitas yang digunakan untuk menghitung ringkasan berasal dari akun yang sedang login.
- Menetapkan perilaku yang diharapkan: akun baru tanpa catatan aktivitas menampilkan total aktivitas 0 dan durasi 0 menit.
- Perhitungan ringkasan harus menggunakan data aktivitas milik pengguna terkait dan tidak mencampurkan data antar akun.
Penyesuaian Konfigurasi Gradle
- Meninjau konfigurasi settings.gradle.kts, build.gradle.kts, app/build.gradle.kts, libs.versions.toml, dan gradle-wrapper.properties.
- Merapikan deklarasi dependency melalui Version Catalog agar pemanggilan alias dependency lebih konsisten.
- Melakukan pemeriksaan terhadap konfigurasi Compose, Navigation Compose, Kotlin, Android Gradle Plugin, dan Java compatibility.
- Proses Gradle Sync mengalami kegagalan karena koneksi timeout ketika mengunduh distribusi Gradle 9.3.1 dari services.gradle.org.
Hasil dan Catatan Pengembangan
Pemisahan kebutuhan Dashboard Admin dan Dashboard User serta rancangan pengelolaan pengguna telah diperjelas. Evaluasi juga menemukan bahwa ringkasan aktivitas pada Dashboard User perlu dipastikan menggunakan data berdasarkan akun yang sedang login.
