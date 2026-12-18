# Catatan Minggu 11: DAO dan JDBC

Salin berkas ini `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
Saya mengimplementasikan JdbcAsetDAO dan JdbcPeminjamanDAO untuk menghubungkan aplikasi Aset-Pinjam dengan database PostgreSQL. Saya menggunakan JDBC untuk menyimpan, mencari, memperbarui, dan menghapus data aset serta mengelola data peminjaman.

## Keputusan desain
Memisahkan operasi database ke dalam kelas DAO agar pengelolaan data tidak bercampur dengan logika bisnis.

Menggunakan PreparedStatement untuk menjalankan query SQL dengan parameter.

Menggunakan try-with-resources agar koneksi dan statement ditutup secara otomatis.

Membungkus SQLException menggunakan DataAksesException.

Menggunakan AsetFactory untuk membuat objek aset berdasarkan data yang dibaca dari database.

## Kendala
 implementasi JdbcAsetDAO masih berupa kode TODO sehingga pengujian DAO belum berhasil. Saya mengatasi kendala tersebut dengan melengkapi implementasi JDBC dan memastikan database PostgreSQL berjalan.
## Penggunaan AI
- Alat yang dipakai: (GPTAI)
- Bagian yang dibantu AI: Implementasi dan pemeriksaan kelas JdbcAsetDAO serta JdbcPeminjamanDAO.
- Prompt utama: implementasikan JdbcAsetDAO sesuai ketentuan tugas minggu 11."
                "Periksa implementasi JDBC agar menggunakan PreparedStatement, try-with-resources, dan DataAksesException."
- Yang saya ubah atau tolak dari saran AI, dan alasannya:menyesuaikan implementasi yang diberikan dengan struktur kelas, interface DAO, dan ketentuan proyek agar sesuai dengan kode yang sudah ada.
- Satu hal yang saya pahami lebih baik sekarang:DAO bertugas memisahkan akses database dari logika bisnis, sedangkan JDBC digunakan untuk menghubungkan aplikasi Java dengan database.
