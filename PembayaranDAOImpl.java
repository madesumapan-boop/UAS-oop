/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import dao.PembayaranDAO;
import model.Pembayaran;
import config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class PembayaranDAOImpl implements PembayaranDAO {

    public boolean simpan(Pembayaran pembayaran) {
        String sql = "INSERT INTO pembayaran (id_booking, jumlah_bayar, metode, status_bayar, keterangan) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, pembayaran.getIdBooking());
            stmt.setDouble(2, pembayaran.getJumlahBayar());
            stmt.setString(3, pembayaran.getMetode());
            stmt.setString(4, pembayaran.getStatusBayar());
            stmt.setString(5, pembayaran.getKeterangan());

            int barisTerpengaruh = stmt.executeUpdate();
            if (barisTerpengaruh == 0) {
                return false;
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    pembayaran.setIdPembayaran(generatedKeys.getInt(1));
                }
            }

            return true;

        } catch (SQLException e) {
            System.err.println("Gagal simpan pembayaran: " + e.getMessage());
            return false;
        }
    }

    public List<Pembayaran> ambilSemua() {
        List<Pembayaran> daftarPembayaran = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran ORDER BY id_pembayaran DESC";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                daftarPembayaran.add(mapResultSetToPembayaran(rs));
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil semua pembayaran: " + e.getMessage());
        }

        return daftarPembayaran;
    }

    public Pembayaran ambilByBooking(int idBooking) {
        String sql = "SELECT * FROM pembayaran WHERE id_booking = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idBooking);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPembayaran(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil pembayaran by booking: " + e.getMessage());
        }

        return null;
    }

    public Pembayaran ambilById(int idPembayaran) {
        String sql = "SELECT * FROM pembayaran WHERE id_pembayaran = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPembayaran);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPembayaran(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil pembayaran by id: " + e.getMessage());
        }

        return null;
    }

    public boolean updateJumlahBayar(int idPembayaran, double jumlahBayarBaru) {
        String sql = "UPDATE pembayaran SET jumlah_bayar = ? WHERE id_pembayaran = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, jumlahBayarBaru);
            stmt.setInt(2, idPembayaran);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Gagal update jumlah bayar: " + e.getMessage());
            return false;
        }
    }

    public boolean tandaiLunas(int idPembayaran) {
        String sql = "UPDATE pembayaran SET status_bayar = 'lunas', tanggal_bayar = ? WHERE id_pembayaran = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(java.time.LocalDateTime.now()));
            stmt.setInt(2, idPembayaran);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Gagal tandai lunas: " + e.getMessage());
            return false;
        }
    }

    private Pembayaran mapResultSetToPembayaran(ResultSet rs) throws SQLException {
        Pembayaran pembayaran = new Pembayaran();
        pembayaran.setIdPembayaran(rs.getInt("id_pembayaran"));
        pembayaran.setIdBooking(rs.getInt("id_booking"));
        pembayaran.setJumlahBayar(rs.getDouble("jumlah_bayar"));
        pembayaran.setMetode(rs.getString("metode"));
        pembayaran.setStatusBayar(rs.getString("status_bayar"));
        pembayaran.setKeterangan(rs.getString("keterangan"));

        Timestamp tanggalBayar = rs.getTimestamp("tanggal_bayar");
        if (tanggalBayar != null) {
            pembayaran.setTanggalBayar(tanggalBayar.toLocalDateTime());
        }

        return pembayaran;
    }
}
