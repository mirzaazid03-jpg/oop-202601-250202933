package id.ac.upb.asetpinjam.api;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.api.umum.HasilHalaman;

class HasilHalamanTest {

    @Test
    void dapatMenyimpanBerbagaiJenisData() {
        HasilHalaman<String> hasilString =
                new HasilHalaman<>(List.of("A", "B"), 0, 10, 2);

        HasilHalaman<Integer> hasilInteger =
                new HasilHalaman<>(List.of(1, 2, 3), 0, 10, 3);

        assertEquals(2, hasilString.data().size());
        assertEquals(3, hasilInteger.data().size());
    }

    @Test
    void menolakUkuranHalamanNol() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new HasilHalaman<>(List.of(), 0, 0, 0)
        );
    }
}