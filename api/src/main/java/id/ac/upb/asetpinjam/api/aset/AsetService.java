package id.ac.upb.asetpinjam.api.aset;

import java.util.List;

import org.springframework.stereotype.Service;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;

/**
 * Minggu 12: logika aplikasi di antara controller dan repository.
 * Gunakan AsetFactory dari modul core untuk membuat objek aset (jangan membuat sendiri per jenis di sini).
 */
@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    /**
     * TODO minggu 12: buat aset dari permintaan lalu simpan.
     * Minggu 13: kode yang sudah ada melempar AsetSudahAdaException.
     */
    public AsetResponse buat(AsetRequest permintaan) {
        if (permintaan == null) {
        throw new IllegalArgumentException("Permintaan aset tidak boleh null");
    }

     if (permintaan.jenis() == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null");
        }

        String[] atribut;

        switch (permintaan.jenis()) {
            case RUANG:
                atribut = new String[] {
                    String.valueOf(permintaan.kapasitas())
                };
                break;

            case LAPTOP:
                atribut = new String[] {
                    permintaan.spesifikasi(),
                    permintaan.nomorInventaris()
                };
                break;

            case ALAT_LAB:
                atribut = new String[] {
                    permintaan.laboratorium(),
                    permintaan.tingkatRisiko()
                };
                break;

            default:
                throw new IllegalArgumentException("Jenis aset tidak dikenal");
        }

        Aset aset = AsetFactory.buat(
            permintaan.jenis(),
            permintaan.kode(),
            permintaan.nama(),
            atribut
        );

        if (repository.cariByKode(aset.getKode()).isPresent()) {
            throw new AsetSudahAdaException(aset.getKode());
        }

        repository.simpan(aset);

        return AsetResponse.dari(aset);
    }

    /** TODO minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public AsetResponse cari(String kode) {
        Aset aset = repository.cariByKode(kode)
            .orElseThrow(() -> new AsetTidakDitemukanException(kode));

        return AsetResponse.dari(aset);
    }

    /** TODO minggu 12. */
    public List<AsetResponse> semua() {
         return repository.semua()
            .stream()
            .map(AsetResponse::dari)
            .toList();
    }

    /** TODO minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public void hapus(String kode) {
        boolean berhasil = repository.hapus(kode);

        if (!berhasil) {
            throw new AsetTidakDitemukanException(kode);
        }
    }
}