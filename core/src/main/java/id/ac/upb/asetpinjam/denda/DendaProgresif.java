
package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

/**
 * Minggu 5: denda progresif.
 * Denda bertambah berdasarkan jumlah hari keterlambatan.
 */
public class DendaProgresif implements AturanDenda {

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

        long dendaFlat = aset.hitungDenda(hariTerlambat);
        long tambahan = dendaFlat * hariTerlambat / 30;

        return dendaFlat + tambahan;
    }
}
