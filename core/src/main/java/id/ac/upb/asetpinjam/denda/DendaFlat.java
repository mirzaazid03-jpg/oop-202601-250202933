
package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

/**
 * Minggu 5: denda tetap per hari.
 * Hasilnya sama dengan aset.hitungDenda(hari).
 */
public class DendaFlat implements AturanDenda {

    @Override
    public long hitung(Aset aset, int hariTerlambat) {

        if (hariTerlambat < 0) {
            throw new IllegalArgumentException(
                "Hari keterlambatan tidak boleh negatif"
            );
        }

        if (hariTerlambat == 0) {
            return 0;
        }

        if (aset == null) {
            throw new IllegalArgumentException("Aset tidak boleh null");
        }

        return aset.hitungDenda(hariTerlambat);
    }
}
