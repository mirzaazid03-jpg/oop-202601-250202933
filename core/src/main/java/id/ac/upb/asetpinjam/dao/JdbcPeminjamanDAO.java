
package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;
import java.util.function.Supplier;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

public class JdbcPeminjamanDAO implements PeminjamanDAO {

    private final Supplier<Connection> sumberKoneksi;
    private final AsetDAO asetDao;

    public JdbcPeminjamanDAO(
            Supplier<Connection> sumberKoneksi, AsetDAO asetDao) {

        if (sumberKoneksi == null || asetDao == null) {
            throw new IllegalArgumentException(
                    "Sumber koneksi dan AsetDAO tidak boleh null");
        }

        this.sumberKoneksi = sumberKoneksi;
        this.asetDao = asetDao;
    }

    @Override
    public void simpan(Peminjaman peminjaman) {
        if (peminjaman == null) {
            throw new IllegalArgumentException(
                    "Peminjaman tidak boleh null");
        }

        String sql = """
                INSERT INTO peminjaman
                (id, peminjam_id, aset_kode, mulai, selesai, status)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = sumberKoneksi.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, peminjaman.getId());
            ps.setString(2, peminjaman.getPeminjam().id());
            ps.setString(3, peminjaman.getAset().getKode());
            ps.setTimestamp(4,
                    Timestamp.valueOf(peminjaman.getMulai()));
            ps.setTimestamp(5,
                    Timestamp.valueOf(peminjaman.getSelesai()));
            ps.setString(6, peminjaman.getStatus().name());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal menyimpan peminjaman: "
                    + peminjaman.getId(), e);
        }
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        String sql = """
                SELECT p.id, p.peminjam_id, pm.nama AS nama_peminjam,
                       p.aset_kode, p.mulai, p.selesai, p.status
                FROM peminjaman p
                JOIN peminjam pm ON p.peminjam_id = pm.id
                WHERE p.id = ?
                """;

        String idPeminjaman;
        String idPeminjam;
        String namaPeminjam;
        String kodeAset;
        Timestamp mulai;
        Timestamp selesai;
        String status;

        try (Connection conn = sumberKoneksi.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }

                idPeminjaman = rs.getString("id");
                idPeminjam = rs.getString("peminjam_id");
                namaPeminjam = rs.getString("nama_peminjam");
                kodeAset = rs.getString("aset_kode");
                mulai = rs.getTimestamp("mulai");
                selesai = rs.getTimestamp("selesai");
                status = rs.getString("status");
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mencari peminjaman: " + id, e);
        }

        Optional<Aset> hasilAset = asetDao.cariByKode(kodeAset);

        if (hasilAset.isEmpty()) {
            throw new DataAksesException(
                    "Aset tidak ditemukan: " + kodeAset,
                    new SQLException("Data aset tidak tersedia"));
        }

        Peminjam peminjam = new Peminjam(
                idPeminjam, namaPeminjam);

        Peminjaman peminjaman = new Peminjaman(
                idPeminjaman,
                peminjam,
                hasilAset.get(),
                mulai.toLocalDateTime(),
                selesai.toLocalDateTime()
        );

        peminjaman.setStatusDariPenyimpanan(
                StatusPeminjaman.valueOf(status));

        return Optional.of(peminjaman);
    }

    @Override
    public boolean perbaruiStatus(
            String id, StatusPeminjaman status) {

        if (status == null) {
            throw new IllegalArgumentException(
                    "Status tidak boleh null");
        }

        String sql = """
                UPDATE peminjaman
                SET status = ?
                WHERE id = ?
                """;

        try (Connection conn = sumberKoneksi.get();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setString(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal memperbarui status peminjaman: " + id, e);
        }
    }
}
