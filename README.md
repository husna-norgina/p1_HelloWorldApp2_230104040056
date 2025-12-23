# 📱 Praktikum 1.2 — Environment Setup & Hello World 2

Praktikum ini membahas **pengembangan lanjutan aplikasi Android Hello World** dengan menambahkan **interaksi pengguna** menggunakan **Button** dan **event handling**. Aplikasi dikembangkan menggunakan **Android Studio**, **XML Layout**, dan **bahasa pemrograman Kotlin**. Praktikum ini bertujuan untuk memperkuat pemahaman mengenai **struktur dasar project Android**, **penghubungan UI dengan Activity**, serta **perubahan tampilan secara dinamis berdasarkan aksi pengguna**.

**Topik:** Environment Setup, XML Layout, Kotlin, Event Handling, Hello World Application

---

## 🧑‍🎓 Informasi Mahasiswa

| Informasi          | Data                                                            |
|--------------------|-----------------------------------------------------------------|
| Mata Kuliah        | Pemrograman Mobile                                              |
| Dosen Pengampu     | Muhayat, M.IT                                                   |
| Praktikum / Proyek | P1.2 – Environment Setup & Hello World 2                        |
| Nama Mahasiswa     | Husna Norgina                                                   |
| NIM                | 230104040056                                                    |
| Kelas              | TI23B                                                           |
| Repo GitHub        | https://github.com/husna-norgina/p1_HelloWorldApp2_230104040056 |
| Tanggal Praktikum  | 17-09-2025                                                      |  

---

## 🎯 Tujuan Praktikum

1. Mengonfigurasi **Android Studio** dan **Android SDK** sebagai lingkungan pengembangan aplikasi Android.
2. Membuat dan menjalankan aplikasi Android menggunakan **Android Emulator (AVD)** dan **perangkat fisik**.
3. Mengimplementasikan **Layout XML** sebagai antarmuka pengguna aplikasi.
4. Menghubungkan komponen UI dari XML ke **Activity Kotlin**.
5. Menerapkan **event handling** menggunakan **Button** untuk mengubah tampilan aplikasi secara dinamis.

---

## 🛠 Tools & Environment

* Android Studio (Narwhal)
* Android SDK
* Bahasa pemrograman Kotlin
* XML Layout
* Android Emulator (AVD)
* Perangkat Android (Real Device)
* Git & GitHub

---

## 🧱 Struktur Aplikasi

Aplikasi dikembangkan menggunakan struktur dasar Android dengan komponen utama sebagai berikut:

* **MainActivity** — Activity utama sebagai pengendali logika aplikasi
* **activity_main.xml** — File layout XML untuk tampilan antarmuka
* **TextView** — Komponen UI untuk menampilkan teks
* **Button** — Komponen UI untuk interaksi pengguna
* **LinearLayout** — Layout container untuk mengatur posisi komponen UI

---

## 🧩 Implementasi Aplikasi

### 🔹 Layout XML (`activity_main.xml`)

Aplikasi menggunakan **LinearLayout** dengan orientasi vertikal yang berisi **TextView** dan **Button**. TextView digunakan untuk menampilkan teks, sedangkan Button berfungsi sebagai pemicu perubahan teks ketika ditekan.

### 🔹 Activity (`MainActivity.kt`)

Activity berfungsi untuk menghubungkan tampilan antarmuka (XML) dengan logika aplikasi menggunakan metode `setContentView`, serta menangani **event klik tombol (onClickListener)** untuk mengubah isi teks secara dinamis.

---

## 📸 Screenshot Aplikasi

Berikut merupakan hasil tampilan aplikasi **HelloWorldApp2** setelah dijalankan pada perangkat Android:

**Gambar 1.** Tampilan awal aplikasi  
![HelloWorldApp2 Screenshot 1](evidence/230104040056_Husna%20Norgina_P1_Tugas%201.2_1.jpg)

**Gambar 2.** Tampilan setelah tombol ditekan  
![HelloWorldApp2 Screenshot 2](evidence/230104040056_Husna%20Norgina_P1_Tugas%201.2_2.jpg)

---

## 📄 Laporan Praktikum 1.2

[230104040056_Husna Norgina_P1.2.pdf](evidence/230104040056_Husna%20Norgina_P1.2.pdf)

> Semua screenshot dan laporan praktikum disimpan pada folder:  
> 📂 `./evidence/`

---

## 📊 Analisis Praktikum

* Android Studio berhasil dikonfigurasi dan digunakan dengan baik.
* Komponen UI berhasil dihubungkan dari XML ke Activity Kotlin.
* Event handling menggunakan Button berjalan sesuai dengan fungsinya.
* Teks pada TextView dapat berubah secara dinamis berdasarkan aksi pengguna.
* Aplikasi berhasil dijalankan pada emulator maupun perangkat fisik.

---

## ✅ Kesimpulan

Berdasarkan hasil **Praktikum 1.2**, dapat disimpulkan bahwa pengembangan aplikasi **HelloWorldApp2** berhasil dilakukan dengan menambahkan interaksi pengguna menggunakan **Button** dan **event handling**. Mahasiswa mampu memahami hubungan antara **XML Layout** dan **Activity Kotlin**, serta menerapkan logika sederhana untuk mengubah tampilan aplikasi secara dinamis. Praktikum ini menjadi kelanjutan penting dari Praktikum 1.1 sebagai dasar pengembangan aplikasi Android yang lebih interaktif.

---

## 📌 Catatan

* Aplikasi dikembangkan untuk keperluan pembelajaran.
* Implementasi aplikasi masih bersifat dasar dan sederhana.
* Praktikum ini menjadi bekal awal untuk materi Android lanjutan.

---

📝 *Disusun oleh Husna Norgina (230104040056) — Praktikum 1.2 Pemrograman Mobile*
