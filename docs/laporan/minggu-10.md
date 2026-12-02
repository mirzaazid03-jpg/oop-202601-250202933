# Laporan Minggu 10 – Design Pattern (Factory dan Strategy)

## 1. Tujuan dan Ruang Lingkup

mempelajari dan menerapkan dua design pattern pada proyek Aset-Pinjam, yaitu Factory Pattern dan Strategy Pattern.

Factory Pattern diterapkan melalui kelas `AsetFactory` untuk membuat objek aset berdasarkan jenisnya, seperti Ruang, Laptop, dan AlatLab. Strategy Pattern diterapkan melalui interface `AturanDenda` dan kelas `LayananDenda`, sehingga aturan perhitungan denda dapat diganti tanpa mengubah kelas layanan.


## 2. Desain

Beberapa kelas utama yang digunakan:

1. **AsetFactory**  
   Bertugas membuat objek aset berdasarkan jenis aset dan atribut yang diberikan. Jika jenis atau atribut tidak sesuai, proses pembuatan objek akan ditolak.

2. **AturanDenda**  
   Merupakan interface yang menjadi kontrak untuk strategi perhitungan denda.

3. **LayananDenda**  
   Menggunakan pola Strategy dengan menerima objek `AturanDenda` melalui konstruktor. Dengan demikian, strategi perhitungan denda dapat diganti tanpa mengubah kelas `LayananDenda`.

4. **DendaFlat dan DendaProgresif**  
   Merupakan implementasi strategi perhitungan denda dengan rumus yang berbeda.

Desain tersebut dipilih agar pembuatan objek aset lebih terpusat dan perhitungan denda lebih fleksibel serta mudah dikembangkan.

## 3. Hasil

Implementasi Factory Pattern dan Strategy Pattern berhasil dibuat dan diuji.

- Tests run: 59
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS

**Bukti pengujian build sucsess:**
![Bukti BUILD SUCCESS Minggu 10](./minggu-10-build-success..png)

Saya juga menambahkan pengujian pada `DendaAturanTest.java` untuk memastikan bahwa keterlambatan negatif menghasilkan `IllegalArgumentException`, sedangkan keterlambatan nol menghasilkan denda sebesar 0.


**Tautan commit GitHub:** Akan diisi setelah commit Minggu 10 dilakukan.

## 4. Keputusan dan Asumsi

Keputusan desain mengacu pada `docs/asumsi.md`, khususnya bagian A-01 sampai A-07 dan bagian Minggu 10 – Design Pattern.

Beberapa keputusan yang diterapkan adalah:

- Pembuatan objek aset dilakukan melalui `AsetFactory`.
- `LayananDenda` menerima strategi melalui konstruktor.
- Strategi denda tidak boleh bernilai null.
- Keterlambatan negatif ditolak menggunakan `IllegalArgumentException`.
- Keterlambatan nol menghasilkan denda 0.

## 5. Kendala dan Solusi

Beberapa kendala yang saya temui selama pengerjaan:

1. **Kesalahan implementasi kelas Factory dan Strategy.**  
   Solusi: Memeriksa kembali package, import, konstruktor, dan interface yang digunakan agar sesuai dengan struktur project.

2. **Kesalahan sintaks pada `JadwalPeminjamanTest.java`.**  
   Solusi: Memeriksa pesan error pada terminal dan memperbaiki karakter tambahan pada deklarasi variabel.

3. **Ketidaksesuaian aturan denda untuk keterlambatan negatif.**  
   Solusi: Memperbarui `DendaFlat` dan `DendaProgresif` agar menolak jumlah hari negatif dan tetap menghasilkan 0 untuk keterlambatan nol.

Setelah perbaikan, pengujian berhasil dijalankan dengan hasil BUILD SUCCESS.

## 6. Refleksi

Jika mengulang pengerjaan ini, saya akan lebih teliti dalam memeriksa aturan bisnis sebelum mengimplementasikan kode dan membuat pengujian sejak awal. Saya juga memahami bahwa penggunaan Factory dan Strategy dapat membuat kode lebih terstruktur, fleksibel, dan lebih mudah dikembangkan.