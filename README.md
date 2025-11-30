# Fullsun Forest - Modern UI Authentication App

**Fullsun Forest** adalah aplikasi Android modern yang dikembangkan sebagai studi kasus untuk Praktikum 7 pada mata kuliah Pemrograman Mobile. Proyek ini mendemonstrasikan penerapan prinsip-prinsip Desain UI Modern menggunakan **Jetpack Compose** dan **Material Design 3**.

Fokus utama aplikasi ini adalah membangun antarmuka autentikasi yang bersih, intuitif, dan responsif, yang tidak hanya fungsional tetapi juga memberikan pengalaman pengguna (UX) yang berkualitas tinggi.

> "Modern Authentication. Modern UI."

---

## 🚀 Fitur Utama

Aplikasi ini mencakup alur autentikasi dan pengaturan keamanan yang umum ditemukan di aplikasi modern:

*   **🔐 Alur Autentikasi Lengkap:**
    *   Layar **Login** dengan validasi.
    *   Layar **Registrasi Akun** dengan validasi input.
    *   Mekanisme **Logout** yang aman.
*   **👆 Login Biometrik:** Integrasi dengan sensor sidik jari untuk proses login yang cepat dan aman.
*   **🎨 Tema Dinamis (Dark/Light Mode):** Dukungan penuh untuk mode Terang dan Gelap yang dapat diubah oleh pengguna melalui layar pengaturan.
*   **🏠 Dasbor Pengguna (Home Screen):** Halaman utama yang personal dengan sapaan, ringkasan skor keamanan, dan navigasi cepat.
*   **⚙️ Halaman Pengaturan (Settings):** Kontrol untuk mengubah tema, mengaktifkan/menonaktifkan biometrik, dan mengelola akun.
*   **🛡️ Detail Keamanan (Security Details):** Layar informatif yang menampilkan status keamanan akun dan memberikan rekomendasi perbaikan.
*   **🏗️ Navigasi Modern:** Menggunakan **Navigation Compose** untuk alur navigasi antar layar yang terstruktur, rapi, dan minim risiko.
*   **✨ UI Modern & Responsif:** Dibangun sepenuhnya dengan Jetpack Compose dan mengikuti pedoman Material Design 3 (warna dinamis, bentuk *rounded*, tipografi bersih, dan elevasi halus).

---

## 🛠️ Teknologi & Dependensi

Proyek ini dibangun menggunakan arsitektur modern Android dan pustaka-pustaka berikut:

*   **Bahasa:** [Kotlin](https://kotlinlang.org/)
*   **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (UI, Material3, Foundation, Animation)
*   **Navigasi:** [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
*   **Arsitektur:** MVVM (Model-View-ViewModel)
*   **Manajemen State:** [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel) & StateFlow
*   **Keamanan:** [AndroidX Biometric](https://developer.android.com/training/sign-in/biometric-auth)
*   **Penyimpanan Lokal:** [DataStore Preferences](https://developer.android.com/topic/libraries/architecture/datastore) (untuk menyimpan preferensi tema)
*   **Icons:** Material Icons Extended
*   **Animasi:** [Lottie for Compose](https://github.com/airbnb/lottie/blob/master/android-compose.md) (opsional, jika digunakan)

---

## 🎯 Tujuan Pembelajaran (Capstone Praktikum 7)

Proyek ini berfungsi sebagai *capstone* untuk topik "Menerapkan Desain UI Modern", dengan tujuan:

1.  **Menerapkan Material Design 3** secara konkret pada komponen UI.
2.  **Membangun UI yang konsisten**, bersih, dan mudah digunakan.
3.  **Mengintegrasikan alur autentikasi** (login, register) dengan UI yang modern.
4.  **Menerapkan dark/light mode** menggunakan sistem tema Compose.
5.  **Menghubungkan desain UI dengan fitur keamanan** seperti login biometrik.
6.  Memahami bahwa **UI modern adalah kombinasi antara estetika, teknologi, dan UX yang solid**.

---

---

## 🏁 Cara Menjalankan Proyek
1.  **Clone repositori ini:**
2.  Buka proyek menggunakan Android Studio versi terbaru (disarankan versi Iguana atau lebih baru).
3.  Sinkronkan Gradle: Biarkan Android Studio mengunduh semua dependensi yang diperlukan.
4.  Jalankan aplikasi pada emulator atau perangkat fisik Android.◦Pastikan perangkat/emulator memiliki API level yang sesuai (rekomendasi API 26+).◦Untuk menguji fitur biometrik, gunakan emulator yang mendukung simulasi sidik jari atau perangkat fisik dengan sensor.
