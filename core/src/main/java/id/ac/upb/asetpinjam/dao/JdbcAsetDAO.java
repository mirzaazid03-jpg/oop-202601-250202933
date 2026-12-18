
package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;

public class JdbcAsetDAO implements AsetDAO {

    private final Supplier<Connection> sumberKoneksi;

    public JdbcAsetDAO(Supplier<Connection> sumberKoneksi) {
        if (sumberKoneksi == null) {
            throw new IllegalArgumentException(
                    "Sumber koneksi tidak boleh null");
        }
        this.sumberKoneksi = sumberKoneksi;
    }

    @Override
    public void simpan(Aset aset) {
        if (aset == null) {
            throw new IllegalArgumentException("Aset tidak boleh null");
        }

        String sql = "INSERT INTO aset "
                + "(kode, nama, jenis, status, kondisi, kapasitas, "
                + "spesifikasi, nomor_inventaris, laboratorium, tingkat_risiko) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = sumberKoneksi.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, aset.getKode());
            ps.setString(2, aset.getNama());
            ps.setString(3, aset.getJenis().name());
            ps.setString(4, aset.getStatus().name());
            ps.setString(5, aset.getKondisi().name());

            isiAtributKhusus(ps, aset);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal menyimpan aset: " + aset.getKode(), e);
        }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT * FROM aset WHERE kode = ?";

        try (Connection conn = sumberKoneksi.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(dariBaris(rs));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mencari aset: " + kode, e);
        }
    }

    @Override
    public List<Aset> semua() {
        String sql = "SELECT * FROM aset ORDER BY kode";
        List<Aset> daftar = new ArrayList<>();

        try (Connection conn = sumberKoneksi.get();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(dariBaris(rs));
            }

            return daftar;

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mengambil seluruh data aset", e);
        }
    }

    @Override
    public void perbarui(Aset aset) {
        if (aset == null) {
            throw new IllegalArgumentException("Aset tidak boleh null");
        }

        String sql = "UPDATE aset SET nama = ?, status = ?, kondisi = ? "
                + "WHERE kode = ?";

        try (Connection conn = sumberKoneksi.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, aset.getNama());
            ps.setString(2, aset.getStatus().name());
            ps.setString(3, aset.getKondisi().name());
            ps.setString(4, aset.getKode());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal memperbarui aset: " + aset.getKode(), e);
        }
    }

    @Override
    public boolean hapus(String kode) {
        String sql = "DELETE FROM aset WHERE kode = ?";

        try (Connection conn = sumberKoneksi.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal menghapus aset: " + kode, e);
        }
    }

    private void isiAtributKhusus(
            PreparedStatement ps, Aset aset) throws SQLException {

        if (aset instanceof Ruang) {
            Ruang ruang = (Ruang) aset;

            ps.setInt(6, ruang.getKapasitas());
            ps.setNull(7, Types.VARCHAR);
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);

        } else if (aset instanceof Laptop) {
            Laptop laptop = (Laptop) aset;

            ps.setNull(6, Types.INTEGER);
            ps.setString(7, laptop.getSpesifikasi());
            ps.setString(8, laptop.getNomorInventaris());
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);

        } else if (aset instanceof AlatLab) {
            AlatLab alatLab = (AlatLab) aset;

            ps.setNull(6, Types.INTEGER);
            ps.setNull(7, Types.VARCHAR);
            ps.setNull(8, Types.VARCHAR);
            ps.setString(9, alatLab.getLaboratorium());
            ps.setString(10, alatLab.getTingkatRisiko().name());

        } else {
            throw new IllegalArgumentException(
                    "Jenis objek aset tidak dikenal");
        }
    }

    private Aset dariBaris(ResultSet rs) throws SQLException {
        JenisAset jenis = JenisAset.valueOf(rs.getString("jenis"));

        String kode = rs.getString("kode");
        String nama = rs.getString("nama");

        Aset aset;

        switch (jenis) {
            case RUANG:
                aset = AsetFactory.buat(
                        jenis, kode, nama,
                        rs.getString("kapasitas"));
                break;

            case LAPTOP:
                aset = AsetFactory.buat(
                        jenis, kode, nama,
                        rs.getString("spesifikasi"),
                        rs.getString("nomor_inventaris"));
                break;

            case ALAT_LAB:
                aset = AsetFactory.buat(
                        jenis, kode, nama,
                        rs.getString("laboratorium"),
                        rs.getString("tingkat_risiko"));
                break;

            default:
                throw new IllegalArgumentException(
                        "Jenis aset tidak dikenal: " + jenis);
        }

        aset.setStatus(StatusAset.valueOf(rs.getString("status")));
        aset.setKondisi(Kondisi.valueOf(rs.getString("kondisi")));

        return aset;
    }
}
