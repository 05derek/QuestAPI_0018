# QuestAPI_0018 - Aplikasi Data Siswa (Local REST API CRUD)

Aplikasi Android berbasis Jetpack Compose yang terhubung dengan backend PHP & MySQL lokal (`umyTI`) menggunakan Retrofit, Kotlinx Serialization, dan OkHttp.

## Fitur Utama
- **Read (Home)**: Menampilkan daftar data siswa dari MySQL (`bacateman.php`).
- **Create (Tambah Siswa)**: Menambahkan data siswa baru ke MySQL (`insertTM.php`).
- **Detail Siswa**: Menampilkan rincian satu data siswa berdasarkan ID (`baca1teman.php`).
- **Update (Edit Siswa)**: Mengubah data siswa yang sudah ada (`editTM.php`).
- **Delete (Hapus Siswa)**: Menghapus data siswa dengan dialog konfirmasi (`deleteTM.php`).

## Konfigurasi Backend (`C:\xampp\htdocs\umyTI`)
Pastikan Apache & MySQL pada XAMPP berjalan dengan database `tiumy` dan tabel `teman` (`id`, `nama`, `alamat`, `telfon`). Base URL emulator di `ContainerApp.kt` menggunakan `http://10.0.2.2/umyTI/`.

## Screenshot Operasi CRUD

> Silakan masukkan screenshot hasil pengujian di emulator pada bagian di bawah ini sebelum dikumpulkan:

### 1. Halaman Home (Read Data)
<!-- ![Halaman Home](screenshots/home.png) -->

### 2. Halaman Tambah Data (Create)
<!-- ![Tambah Data](screenshots/create.png) -->

### 3. Halaman Detail Siswa (Read Detail)
<!-- ![Detail Siswa](screenshots/detail.png) -->

### 4. Halaman Edit Siswa (Update)
<!-- ![Edit Siswa](screenshots/edit.png) -->

### 5. Konfirmasi & Hasil Hapus Siswa (Delete)
<!-- ![Hapus Siswa](screenshots/delete.png) -->

### 6. Database MySQL (`phpMyAdmin`)
<!-- ![Database MySQL](screenshots/mysql.png) -->
