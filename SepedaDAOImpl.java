/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

/**
 *
 * @author panz
 */
import dao.SepedaDAO;
import model.Sepeda;
import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SepedaDAOImpl implements SepedaDAO {

    @Override
    public List<Sepeda> ambilSemua() {
        List<Sepeda> daftarSepeda = new ArrayList<>();
        String sql = "SELECT * FROM sepeda";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                daftarSepeda.add(mapResultSetToSepeda(rs));
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil semua sepeda: " + e.getMessage());
        }

        return daftarSepeda;
    }

    @Override
    public List<Sepeda> ambilYangTersedia() {
        List<Sepeda> daftarSepeda = new ArrayList<>();
        String sql = "SELECT * FROM sepeda WHERE status = 'tersedia'";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                daftarSepeda.add(mapResultSetToSepeda(rs));
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil sepeda tersedia: " + e.getMessage());
        }

        return daftarSepeda;
    }

    @Override
    public Sepeda ambilById(int idSepeda) {
        String sql = "SELECT * FROM sepeda WHERE id_sepeda = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idSepeda);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToSepeda(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil sepeda by id: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean tambah(Sepeda sepeda) {
        String sql = "INSERT INTO sepeda (nama_sepeda, tipe, harga_per_jam, harga_per_hari, "
                + "denda_per_jam, denda_per_hari, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, sepeda.getNamaSepeda());
            stmt.setString(2, sepeda.getTipe());
            stmt.setDouble(3, sepeda.getHargaPerJam());
            stmt.setDouble(4, sepeda.getHargaPerHari());
            stmt.setDouble(5, sepeda.getDendaPerJam());
            stmt.setDouble(6, sepeda.getDendaPerHari());
            stmt.setString(7, sepeda.getStatus());

            int barisTerpengaruh = stmt.executeUpdate();
            if (barisTerpengaruh == 0) {
                return false;
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    sepeda.setIdSepeda(generatedKeys.getInt(1));
                }
            }

            return true;

        } catch (SQLException e) {
            System.err.println("Gagal tambah sepeda: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Sepeda sepeda) {
        String sql = "UPDATE sepeda SET nama_sepeda = ?, tipe = ?, harga_per_jam = ?, "
                + "harga_per_hari = ?, denda_per_jam = ?, denda_per_hari = ?, status = ? "
                + "WHERE id_sepeda = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sepeda.getNamaSepeda());
            stmt.setString(2, sepeda.getTipe());
            stmt.setDouble(3, sepeda.getHargaPerJam());
            stmt.setDouble(4, sepeda.getHargaPerHari());
            stmt.setDouble(5, sepeda.getDendaPerJam());
            stmt.setDouble(6, sepeda.getDendaPerHari());
            stmt.setString(7, sepeda.getStatus());
            stmt.setInt(8, sepeda.getIdSepeda());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Gagal update sepeda: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean hapus(int idSepeda) {
        String sql = "DELETE FROM sepeda WHERE id_sepeda = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idSepeda);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Gagal hapus sepeda: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateStatus(int idSepeda, String statusBaru) {
        String sql = "UPDATE sepeda SET status = ? WHERE id_sepeda = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, statusBaru);
            stmt.setInt(2, idSepeda);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Gagal update status sepeda: " + e.getMessage());
            return false;
        }
    }

    private Sepeda mapResultSetToSepeda(ResultSet rs) throws SQLException {
        return new Sepeda(
                rs.getInt("id_sepeda"),
                rs.getString("nama_sepeda"),
                rs.getString("tipe"),
                rs.getDouble("harga_per_jam"),
                rs.getDouble("harga_per_hari"),
                rs.getDouble("denda_per_jam"),
                rs.getDouble("denda_per_hari"),
                rs.getString("status")
        );
    }
}
