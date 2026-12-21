package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.model.JenisAset;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AsetRequest(
        @NotNull(message = "Jenis aset wajib diisi")
        JenisAset jenis,

        @NotBlank(message = "Kode aset wajib diisi")
        String kode,

        @NotBlank(message = "Nama aset wajib diisi")
        String nama,

        Integer kapasitas,
        String spesifikasi,
        String nomorInventaris,
        String laboratorium,
        String tingkatRisiko) {

    @AssertTrue(message = "Kapasitas wajib diisi untuk RUANG")
    public boolean isKapasitas() {
        return jenis != JenisAset.RUANG || kapasitas != null;
    }

    @AssertTrue(message = "Spesifikasi wajib diisi untuk LAPTOP")
    public boolean isSpesifikasi() {
        return jenis != JenisAset.LAPTOP
                || (spesifikasi != null && !spesifikasi.isBlank());
    }

    @AssertTrue(message = "Nomor inventaris wajib diisi untuk LAPTOP")
    public boolean isNomorInventaris() {
        return jenis != JenisAset.LAPTOP
                || (nomorInventaris != null && !nomorInventaris.isBlank());
    }

    @AssertTrue(message = "Laboratorium wajib diisi untuk ALAT_LAB")
    public boolean isLaboratorium() {
        return jenis != JenisAset.ALAT_LAB
                || (laboratorium != null && !laboratorium.isBlank());
    }

    @AssertTrue(message = "Tingkat risiko wajib diisi untuk ALAT_LAB")
    public boolean isTingkatRisiko() {
        return jenis != JenisAset.ALAT_LAB
                || (tingkatRisiko != null && !tingkatRisiko.isBlank());
    }
}