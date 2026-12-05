# Catatan Minggu 10: Design Pattern dan Testing
Salin berkas ini `catatan/minggu-NN.md` (NN dua digit, misalnya `minggu-07.md`).

## Yang saya kerjakan
Design Pattern pada proyek Aset-Pinjam, yaitu Factory Pattern dan Strategy Pattern. Saya membuat kelas AsetFactory untuk mempermudah proses pembuatan objek Ruang, Laptop, dan AlatLab. Saya juga memperbaiki kelas LayananDenda agar menggunakan interface AturanDenda melalui konstruktor. Selain itu, saya menambahkan pengujian pada jadwal peminjaman dan aturan perhitungan denda.

## Keputusan desain
Saya menggunakan Factory Pattern agar proses pembuatan objek aset terpusat di kelas AsetFactory, sehingga pembuatan berbagai jenis aset menjadi lebih terstruktur. Saya menggunakan Strategy Pattern pada LayananDenda agar aturan perhitungan denda dapat diganti melalui interface AturanDenda tanpa mengubah kelas layanan. Saya juga memutuskan bahwa keterlambatan negatif harus menghasilkan IllegalArgumentException, sedangkan keterlambatan nol menghasilkan denda sebesar 0. Keputusan ini disesuaikan dengan aturan bisnis dan implementasi pada proyek.

## Kendala
kendala dalam menyesuaikan package dan import saat mengimplementasikan Factory Pattern. Saya mengatasinya dengan memeriksa kembali struktur package dan lokasi kelas.
kesalahan sintaks pada JadwalPeminjamanTest.java karena terdapat karakter tambahan pada deklarasi variabel. Saya memperbaikinya agar pengujian dapat dijalankan.
dan Saya menemukan ketidaksesuaian penanganan jumlah hari keterlambatan negatif pada aturan denda. Saya memperbaiki DendaFlat dan DendaProgresif agar menolak nilai hari negatif menggunakan IllegalArgumentException.

## Penggunaan AI
- Alat yang dipakai: chatGPT
- Bagian yang dibantu AI: AsetFactory, LayananDenda, DendaFlat, DendaProgresif, JadwalPeminjamanTest, dan DendaAturanTest
- Prompt utama: implementasikan Strategy Pattern pada kelas LayananDenda menggunakan interface AturanDenda.
implementasikan Factory Pattern pada kelas AsetFactory sesuai struktur proyek Aset-Pinjam.
perbaiki aturan denda agar keterlambatan negatif menghasilkan IllegalArgumentException dan keterlambatan nol menghasilkan denda 0.
- Yang saya ubah atau tolak dari saran AI, dan alasannya:menyesuaikan kode yang diberikan dengan struktur package, nama kelas, dan aturan bisnis yang sudah ada pada proyek. Saya juga memperbaiki kesalahan sintaks pada file pengujian agar dapat dijalankan.
- Satu hal yang saya pahami lebih baik sekarang:Factory Pattern digunakan untuk memusatkan proses pembuatan objek, sedangkan Strategy Pattern memungkinkan aturan atau algoritma yang digunakan dapat diganti tanpa harus mengubah kelas utama yang menggunakannya
