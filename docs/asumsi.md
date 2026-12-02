# Asumsi dan Keputusan Desain

Dokumen ini berisi keputusan desain yang diambil untuk menangani aturan bisnis yang masih ambigu pada proyek Aset-Pinjam.

## A-01: Batas waktu bentrok

- **Pertanyaan:** Peminjaman 09:00–11:00 dan 11:00–13:00 pada aset yang sama bentrok atau tidak?
- **Keputusan:** Tidak bentrok apabila waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya.
- **Alasan:** Kedua peminjaman tidak menggunakan aset pada waktu yang bersamaan.
- **Dampak ke kode:** `JadwalPeminjaman.bentrok()`, menggunakan interval setengah terbuka `[mulai, selesai)`.
- **Tes yang membuktikan:** `BatasBentrokTest.selesaiSamaDenganMulaiTidakBentrok()`.

## A-02: Perhitungan denda keterlambatan sebagian hari

- **Pertanyaan:** Bagaimana denda dihitung apabila peminjam terlambat 1 menit atau 25 jam?
- **Keputusan:** Setiap keterlambatan yang melebihi batas waktu pengembalian dihitung berdasarkan pembulatan ke atas dalam satuan hari. Keterlambatan 1 menit dihitung 1 hari, sedangkan 25 jam dihitung 2 hari.
- **Alasan:** Pembulatan ke atas memberikan aturan yang konsisten dan menghindari keterlambatan sebagian hari tidak dikenai denda.
- **Dampak ke kode:** Perlu dilakukan konversi durasi keterlambatan menjadi jumlah hari sebelum nilai diberikan ke `hitungDenda(int hariTerlambat)`. Method perhitungan denda saat ini menerima bilangan hari bulat.
- **Tes yang membuktikan:** Belum tersedia. Perlu ditambahkan tes untuk aturan pembulatan durasi.

## A-03: Peminjaman aset yang sama oleh peminjam yang sama

- **Pertanyaan:** Bolehkah satu peminjam meminjam aset yang sama dua kali pada hari yang sama?
- **Keputusan:** Boleh apabila rentang waktu kedua peminjaman tidak saling tumpang tindih.
- **Alasan:** Selama aset tidak digunakan oleh dua peminjaman pada waktu bersamaan, peminjaman berikutnya masih dapat dilakukan.
- **Dampak ke kode:** `JadwalPeminjaman.bentrok()` memeriksa kode aset dan rentang waktu, bukan melarang peminjam yang sama melakukan peminjaman berulang.
- **Tes yang membuktikan:** Perlu ditambahkan tes peminjaman berulang oleh peminjam yang sama dengan waktu berbeda.

## A-04: Kerusakan aset tanpa saksi

- **Pertanyaan:** Siapa menanggung biaya apabila kondisi aset saat dikembalikan lebih buruk dan tidak ada saksi?
- **Keputusan:** Biaya kerusakan tidak langsung dibebankan kepada peminjam apabila belum ada bukti yang cukup. Petugas melakukan pemeriksaan dan mencatat kondisi aset terlebih dahulu.
- **Alasan:** Pembebanan biaya harus berdasarkan hasil pemeriksaan, bukan dugaan.
- **Dampak ke kode:** Menjadi aturan operasional pemeriksaan pengembalian aset. Belum terdapat mekanisme pemeriksaan dan pembebanan biaya kerusakan khusus pada implementasi saat ini.
- **Tes yang membuktikan:** Belum tersedia karena fitur pemeriksaan kerusakan belum diimplementasikan.

## A-05: Aset rusak setelah peminjaman disetujui

- **Pertanyaan:** Apa yang terjadi pada pengajuan yang sudah disetujui apabila aset dinyatakan rusak sebelum serah terima?
- **Keputusan:** Aset tidak boleh diserahkan kepada peminjam apabila dinyatakan rusak berat. Petugas harus mencatat perubahan kondisi aset dan pengajuan perlu dibatalkan atau dijadwalkan ulang.
- **Alasan:** Keamanan dan kondisi aset harus dipastikan sebelum serah terima.
- **Dampak ke kode:** Berkaitan dengan validasi kondisi dan status aset sebelum serah terima. Pemeriksaan ini perlu diterapkan pada proses serah terima.
- **Tes yang membuktikan:** Belum tersedia karena validasi kondisi aset sebelum serah terima belum menjadi bagian dari implementasi yang diuji.

## A-06: Pembatalan mendadak

- **Pertanyaan:** Apakah pembatalan kurang dari satu jam sebelum waktu mulai dikenai sanksi? Bolehkah status DIAJUKAN langsung menjadi DIBATALKAN?
- **Keputusan:** Pembatalan tidak dikenai denda atau sanksi pada implementasi saat ini. Pengajuan dengan status DIAJUKAN tidak dapat langsung berubah menjadi DIBATALKAN karena perpindahan status tersebut tidak termasuk transisi yang diizinkan.
- **Alasan:** Sistem belum memiliki mekanisme perhitungan sanksi pembatalan. Perubahan status harus mengikuti alur yang sudah ditentukan.
- **Dampak ke kode:** `Peminjaman.ubahStatus()` dan `StatusTidakSahException`.
- **Tes yang membuktikan:** Perlu dipastikan melalui tes transisi status bahwa DIAJUKAN ke DIBATALKAN ditolak.

## A-07: Status peminjaman terhadap jadwal dan kuota

- **Pertanyaan:** Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih menempati jadwal? Apakah DIAJUKAN dihitung dalam kuota?
- **Keputusan:** Status DITOLAK, DIBATALKAN, dan DIKEMBALIKAN tidak lagi menempati jadwal. Status DIAJUKAN tidak dihitung dalam kuota laptop. Kuota hanya menghitung peminjaman laptop dengan status DISETUJUI atau DIPINJAM.
- **Alasan:** Jadwal hanya perlu ditempati peminjaman yang masih aktif. Kuota dihitung berdasarkan peminjaman laptop yang sudah disetujui atau sedang dipinjam.
- **Dampak ke kode:** `JadwalPeminjaman.bentrok()` dan `JadwalPeminjaman.ajukan()`.
- **Tes yang membuktikan:** Perlu ditambahkan atau dipastikan tes untuk status terminal dan perhitungan kuota laptop.

## Asumsi lain

### Minggu 5 - Rumus denda progresif

Denda progresif dihitung berdasarkan denda flat ditambah kenaikan sebesar 1/30 dari denda flat untuk setiap hari keterlambatan.

Rumus:

Denda progresif = Denda flat + (Denda flat × hari terlambat / 30)

Ketentuan:
- Keterlambatan negatif akan melempar IllegalArgumentException.
Keterlambatan nol menghasilkan denda Rp0.
Denda progresif tidak lebih murah daripada denda flat.
Denda meningkat seiring bertambahnya hari keterlambatan.
Pada hari ke-30, denda menjadi dua kali denda flat.
- Denda progresif tidak lebih murah daripada denda flat.
- Denda meningkat seiring bertambahnya hari keterlambatan.
- Pada hari ke-30, denda menjadi dua kali denda flat.

### Minggu 5 - Aturan denda

1. `DendaFlat` menggunakan hasil perhitungan `aset.hitungDenda(hariTerlambat)` secara langsung.
2. `DendaProgresif` menggunakan denda dasar aset ditambah tambahan sebesar denda dasar dikalikan jumlah hari keterlambatan dibagi 30.
3. Keterlambatan negatif ditolak dengan IllegalArgumentException, sedangkan keterlambatan nol menghasilkan denda nol.
4. Denda progresif tidak lebih murah daripada denda flat.

bukti pengujian:
- DendaAturanTest.dendaFlatMenolakHariNegatif()
- DendaAturanTest.dendaProgresifMenolakHariNegatif()
- DendaAturanTest.dendaFlatNolHariMenghasilkanNol()
- DendaAturanTest.dendaProgresifNolHariMenghasilkanNol()

### Minggu 7 - Jadwal peminjaman

1. Bentrok diperiksa berdasarkan kode aset dan rentang waktu peminjaman.
2. Interval waktu menggunakan bentuk setengah terbuka `[mulai, selesai)`.
3. Daftar peminjaman diurutkan berdasarkan waktu mulai dari yang paling awal.
4. Peminjaman dikelompokkan berdasarkan kode aset menggunakan struktur `Map`.
5. Penghapusan dilakukan berdasarkan ID peminjaman. Method mengembalikan `true` jika data berhasil dihapus dan `false` jika tidak ditemukan.

### Minggu 10 - Design Pattern

1. `AsetFactory` digunakan sebagai satu pintu pembuatan objek aset berdasarkan jenisnya.
2. `LayananDenda` menggunakan pola Strategy dengan menerima `AturanDenda` melalui konstruktor.
3. Strategi denda tidak boleh bernilai `null`.
4. Strategi perhitungan denda dapat diganti tanpa perlu mengubah kelas `LayananDenda`.
