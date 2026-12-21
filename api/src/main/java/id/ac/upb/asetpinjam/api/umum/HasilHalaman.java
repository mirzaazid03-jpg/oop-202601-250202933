package id.ac.upb.asetpinjam.api.umum;

import java.util.List;

/**
 * Minggu 13: pembungkus data halaman menggunakan Generics.
 * Bisa digunakan untuk berbagai tipe data tanpa membuat class baru.
 */
public record HasilHalaman<T>(
        List<T> data,
        int halaman,
        int ukuran,
        long totalData
) {
    public HasilHalaman {
        data = List.copyOf(data);

        if (halaman < 0) {
            throw new IllegalArgumentException("Halaman tidak boleh negatif");
        }

        if (ukuran <= 0) {
            throw new IllegalArgumentException("Ukuran halaman harus lebih dari 0");
        }

        if (totalData < 0) {
            throw new IllegalArgumentException("Total data tidak boleh negatif");
        }
    }
}