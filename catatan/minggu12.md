# Catatan Minggu 12: REST API Basics

Salin berkas ini `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
Saya membuat REST API menggunakan Spring Boot untuk mengelola data aset. Saya mengimplementasikan endpoint untuk menambahkan, melihat seluruh, mencari berdasarkan kode, dan menghapus aset. Saya juga menghubungkan Controller dengan Service dan Repository serta menggunakan AsetFactory untuk membuat objek aset.
## Keputusan desain
ontroller hanya menangani permintaan HTTP, sedangkan proses pembuatan dan pengelolaan aset dilakukan oleh Service. Saya menggunakan AsetFactory agar pembuatan objek setiap jenis aset tetap mengikuti implementasi pada modul core. Saya juga menggunakan GlobalExceptionHandler untuk menangani kesalahan dan memberikan status HTTP yang sesuai.

## Kendala
mengalami kesulitan dalam menyesuaikan data dari AsetRequest dengan atribut yang dibutuhkan oleh AsetFactory. Saya mengatasinya dengan menggunakan percabangan berdasarkan jenis aset, yaitu RUANG, LAPTOP, dan ALAT_LAB. Saya juga mempelajari cara mengubah exception menjadi respons HTTP seperti 400, 404, dan 409. Setelah implementasi selesai, seluruh pengujian sampai Minggu 12 berhasil dijalankan.

## Penggunaan AI
- Alat yang dipakai: gptAI
- Bagian yang dibantu AI: AsetService.java, AsetController.java, dan GlobalExceptionHandler.java.
- Prompt utama":implementasikan AsetService untuk REST API Week 12 menggunakan AsetFactory dan AsetRepository."
"implementasikan AsetController sesuai kontrak endpoint POST, GET, dan DELETE."
"Bantu saya membuat GlobalExceptionHandler untuk menangani exception dan menghasilkan status HTTP yang sesuai
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
- Satu hal yang saya pahami lebih baik sekarang:
