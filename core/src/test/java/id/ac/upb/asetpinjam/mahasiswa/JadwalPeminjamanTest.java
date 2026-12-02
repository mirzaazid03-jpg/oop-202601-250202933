
package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;

class JadwalPeminjamanTest {

    private JadwalPeminjaman jadwal;

    @BeforeEach
    void siapkan() {
        jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
    }

    // 1. Aset berbeda tidak dianggap bentrok.
    @Test
    void asetBerbedaTidakBentrok() {
        jadwal.tambah(
            TestSupport.pinjam(
                "1",
                TestSupport.peminjam("P1"),
                TestSupport.ruang("R-1"),
                9, 12
            )
        );

        Peminjaman baru = TestSupport.pinjam(
            "2",
            TestSupport.peminjam("P2"),
            TestSupport.ruang("R-2"),
            10, 13
        );

        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    // 2. Waktu yang tumpang tindih dianggap bentrok.
    @Test
    void waktuTumpangTindihDianggapBentrok() {
        jadwal.tambah(
            TestSupport.pinjam(
                "1",
                TestSupport.peminjam("P1"),
                TestSupport.ruang("R-1"),
                9, 12
            )
        );

        Peminjaman baru = TestSupport.pinjam(
            "2",
            TestSupport.peminjam("P2"),
            TestSupport.ruang("R-1"),
            11, 13
        );

        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    // 3. Waktu yang seluruhnya berada di dalam jadwal lain tetap bentrok.
    @Test
    void waktuBeradaDiDalamJadwalLainTetapBentrok() {
        jadwal.tambah(
            TestSupport.pinjam(
                "1",
                TestSupport.peminjam("P1"),
                TestSupport.ruang("R-1"),
                9, 15
            )
        );

        Peminjaman baru = TestSupport.pinjam(
            "2",
            TestSupport.peminjam("P2"),
            TestSupport.ruang("R-1"),
            10, 11
        );

        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    // 4. Semua peminjaman diurutkan berdasarkan waktu mulai.
    @Test
    void semuaPeminjamanDiurutkanBerdasarkanWaktuMulai() {
        Peminjaman siang = TestSupport.pinjam(
            "2",
            TestSupport.peminjam("P2"),
            TestSupport.ruang("R-2"),
            13, 15
        );

        Peminjaman pagi = TestSupport.pinjam(
            "1",
            TestSupport.peminjam("P1"),
            TestSupport.ruang("R-1"),
            9, 11
        );

        jadwal.tambah(siang);
        jadwal.tambah(pagi);

        assertThat(jadwal.semuaUrutMulai())
            .containsExactly(pagi, siang);
    }

    // 5. Peminjaman dikelompokkan berdasarkan kode aset.
    @Test
    void peminjamanDikelompokkanBerdasarkanKodeAset() {
        Peminjaman pertama = TestSupport.pinjam(
            "1",
            TestSupport.peminjam("P1"),
            TestSupport.ruang("R-1"),
            9, 10
        );

        Peminjaman kedua = TestSupport.pinjam(
            "2",
            TestSupport.peminjam("P2"),
            TestSupport.ruang("R-1"),
            11, 12
        );

        Peminjaman ketiga = TestSupport.pinjam(
            "3",
            TestSupport.peminjam("P3"),
            TestSupport.ruang("R-2"),
            13, 14
        );

        jadwal.tambah(pertama);
        jadwal.tambah(kedua);
        jadwal.tambah(ketiga);

        assertThat(jadwal.perAset())
            .containsKeys("R-1", "R-2");

        assertThat(jadwal.perAset().get("R-1"))
            .containsExactly(pertama, kedua);

        assertThat(jadwal.perAset().get("R-2"))
            .containsExactly(ketiga);
    }

    // 6. Menghapus peminjaman dengan ID yang tersedia.
    @Test
    void hapusPeminjamanYangAdaMenghasilkanTrue() {
        jadwal.tambah(
            TestSupport.pinjam(
                "P-01",
                TestSupport.peminjam("P1"),
                TestSupport.ruang("R-1"),
                9, 11
            )
        );

        assertThat(jadwal.hapus("P-01")).isTrue();
        assertThat(jadwal.semuaUrutMulai()).isEmpty();
    }

    // 7. Menghapus ID yang tidak tersedia menghasilkan false.
    @Test
    void hapusPeminjamanYangTidakAdaMenghasilkanFalse() {
        assertThat(jadwal.hapus("TIDAK-ADA")).isFalse();
    }

    // 8. Pengajuan yang tidak bentrok berhasil ditambahkan.
    @Test
    void pengajuanTanpaBentrokBerhasilDitambahkan() {
        Peminjaman baru = TestSupport.pinjam(
            "P-02",
            TestSupport.peminjam("P1"),
            TestSupport.ruang("R-1"),
            9, 11
        );

        jadwal.ajukan(baru);

        assertThat(jadwal.semuaUrutMulai())
            .containsExactly(baru);
    }
}
