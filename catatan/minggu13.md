# Catatan Minggu 13: Validasi API, Generics, Lambda

Salin berkas ini `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
mengembangkan API dengan menambahkan validasi input pada penanganan kesalahan penggunaan GlobalExceptionHandler. saya juga membuat class HasilHalaman menggunakan konsep generics. selain itu, saya menerapakn API pada laporan controler untuk menghitung aset berdasarkan jenisnya

## Keputusan desain
menggunakan anotasi Jakarta Validation seperti @NotBlank, @NotNull, dan @AssertTrue untuk memvalidasi data yang diterima API. Saya menggunakan GlobalExceptionHandler agar penanganan kesalahan terpusat dan respons error memiliki format yang konsisten. Class HasilHalaman menggunakan Generics agar dapat digunakan untuk berbagai tipe data. Untuk laporan jumlah aset, menggunakan Stream API dengan Collectors.groupingBy dan Collectors.counting() agar proses pengelompokan data lebih sederhana.

## Kendala
 file HasilHalamanTest.java sempat diletakkan di folder src/main/java sehingga menyebabkan error karena library JUnit tidak tersedia pada bagian tersebut. Saya mengatasinya dengan memindahkan file pengujian ke folder src/test/java. Saya juga mengalami kesalahan pada AsetController yang kemudian diperbaiki.
## Penggunaan AI
- Alat yang dipakai: chatgpt
- Bagian yang dibantu AI:  AsetController, AsetRequest, GlobalExceptionHandler, LaporanController, dan HasilHalaman.
- Prompt utama: Bantu periksa AsetController agar validasi dan respons API berjalan dengan benar."
memperbaiki error pada project Java Spring Boot berdasarkan pesan error yang saya kirim."
- Yang saya ubah atau tolak dari saran AI, dan alasannya:Saya mengikuti saran perbaikan setelah memeriksa kembali lokasi file dan kode program. Saya tidak langsung mengubah seluruh kode agar perubahan tetap sesuai dengan struktur project yang sudah dibuat pada minggu sebelumnya.
- Satu hal yang saya pahami lebih baik sekarang:file program utama dan file pengujian harus ditempatkan pada direktori yang berbeda. Saya juga lebih memahami penggunaan validasi Spring Boot, Generics, dan Stream API dalam pengembangan REST API.