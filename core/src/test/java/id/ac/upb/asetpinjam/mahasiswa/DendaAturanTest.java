
package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.model.Aset;

class DendaAturanTest {

    private final Aset aset = TestSupport.ruang("R-1");

    @Test
    void dendaFlatMenolakHariNegatif() {
        assertThatThrownBy(() ->
            new DendaFlat().hitung(aset, -1)
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void dendaProgresifMenolakHariNegatif() {
        assertThatThrownBy(() ->
            new DendaProgresif().hitung(aset, -1)
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void dendaFlatNolHariMenghasilkanNol() {
        long hasil = new DendaFlat().hitung(aset, 0);

        assertThat(hasil).isEqualTo(0);
    }

    @Test
    void dendaProgresifNolHariMenghasilkanNol() {
        long hasil = new DendaProgresif().hitung(aset, 0);

        assertThat(hasil).isEqualTo(0);
    }
}
