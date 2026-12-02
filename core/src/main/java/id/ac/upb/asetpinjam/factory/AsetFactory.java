package id.ac.upb.asetpinjam.factory;

import java.util.Locale;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;


/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * TODO minggu 10: buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        
        if (jenis == null){
            throw new IllegalArgumentException("jenis aset tidak boleh null");
        }

        if (atribut == null){
            throw new IllegalArgumentException("atribut tidak boleh null");
        }

        switch (jenis) {

            case RUANG:
                if (atribut.length != 1){
                    throw new IllegalArgumentException("RUANG membutuhkan 1 atribut: kapasitas");
                }

                try {
                    int kapasitas = Integer.parseInt(
                        atribut[0].trim()
                    );

                    return new Ruang(kode, nama, kapasitas);

                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                        "Kapasitas harus berupa angka yang valid",
                        e
                    );
                }
            case LAPTOP:
                if (atribut.length != 2) {
                    throw new IllegalArgumentException("LAPTOP membutuhkan 2 atribut: spesifikasi dan nomor inventaris");

                }

                return new Laptop(kode, nama, atribut[0], atribut[1]);
            
            
            case ALAT_LAB:
                if (atribut.length != 2) {
                    throw new IllegalArgumentException(
                "ALAT_LAB membutuhkan 2 atribut: laboratorium dan tingkat risiko");
                }

                if (atribut[1] == null || atribut[1].isBlank()) {
                    throw new IllegalArgumentException("Tingkat risiko tidak boleh kosong");

                }

                TingkatRisiko risiko;

                try {
                    risiko = TingkatRisiko.valueOf(
                        atribut[1].trim().toUpperCase(Locale.ROOT)
                    );
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException(
                        "Tingkat risiko harus RENDAH, SEDANG, atau TINGGI", e);
                }

                return new AlatLab(kode, nama, atribut[0], risiko);

            default:
                throw new IllegalArgumentException(
                    "Jenis aset tidak dikenal"
                );
        }
    }
}