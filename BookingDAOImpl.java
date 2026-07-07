/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

/**
 *
 * @author ASUS
 */
import dao.BookingDAO;
import model.Booking;
import model.BookingPerHari;
import model.BookingPerJam;
import config.DBConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class BookingDAOImpl implements BookingDAO {

    @Override
    public boolean simpan(Booking booking) {
        String sql = "INSERT INTO booking (id_user, id_sepeda, jenis_sewa, tanggal_mulai, "
                + "tanggal_selesai, jam_mulai, jam_selesai, total_biaya, denda, status_booking) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, booking.getIdUser());
            stmt.setInt(2, booking.getIdSepeda());
            stmt.setString(3, booking.getJenisSewa());

            if (booking instanceof BookingPerJam) {
                BookingPerJam b = (BookingPerJam) booking;
                stmt.setDate(4, Date.valueOf(b.getTanggal()));
                stmt.setNull(5, java.sql.Types.DATE);
                stmt.setTime(6, Time.valueOf(b.getJamMulai()));
                stmt.setTime(7, Time.valueOf(b.getJamSelesai()));
            } else {
                BookingPerHari b = (BookingPerHari) booking;
                stmt.setDate(4, Date.valueOf(b.getTanggalMulai()));
                stmt.setDate(5, Date.valueOf(b.getTanggalSelesai()));
                stmt.setNull(6, java.sql.Types.TIME);
                stmt.setNull(7, java.sql.Types.TIME);
            }

            stmt.setDouble(8, booking.getTotalBiaya());
            stmt.setDouble(9, booking.getDenda());
            stmt.setString(10, booking.getStatusBooking());

            int barisTerpengaruh = stmt.executeUpdate();
            if (barisTerpengaruh == 0) {
                return false;
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    booking.setIdBooking(generatedKeys.getInt(1));
                }
            }

            return true;

        } catch (SQLException e) {
            System.err.println("Gagal simpan booking: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Booking> ambilSemua() {
        List<Booking> daftarBooking = new ArrayList<>();
        String sql = "SELECT * FROM booking ORDER BY id_booking DESC";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                daftarBooking.add(mapResultSetToBooking(rs));
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil semua booking: " + e.getMessage());
        }

        return daftarBooking;
    }

    @Override
    public List<Booking> ambilByUser(int idUser) {
        List<Booking> daftarBooking = new ArrayList<>();
        String sql = "SELECT * FROM booking WHERE id_user = ? ORDER BY id_booking DESC";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUser);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    daftarBooking.add(mapResultSetToBooking(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil booking by user: " + e.getMessage());
        }

        return daftarBooking;
    }

    /*@Override*/
    public Booking ambilById(int idBooking) {
        String sql = "SELECT * FROM booking WHERE id_booking = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idBooking);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBooking(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil booking by id: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Booking booking) {

        String sql = "UPDATE booking SET waktu_kembali_aktual = ?, denda = ?, status_booking = ? "
                + "WHERE id_booking = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (booking.getWaktuKembaliAktual() != null) {
                stmt.setTimestamp(1, Timestamp.valueOf(booking.getWaktuKembaliAktual()));
            } else {
                stmt.setNull(1, java.sql.Types.TIMESTAMP);
            }
            stmt.setDouble(2, booking.getDenda());
            stmt.setString(3, booking.getStatusBooking());
            stmt.setInt(4, booking.getIdBooking());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Gagal update booking: " + e.getMessage());
            return false;
        }
    }

    private Booking mapResultSetToBooking(ResultSet rs) throws SQLException {
        String jenisSewa = rs.getString("jenis_sewa");
        Booking booking;

        if ("per_jam".equals(jenisSewa)) {
            LocalDate tanggal = rs.getDate("tanggal_mulai").toLocalDate();
            LocalTime jamMulai = rs.getTime("jam_mulai").toLocalTime();
            LocalTime jamSelesai = rs.getTime("jam_selesai").toLocalTime();
            booking = new BookingPerJam(tanggal, jamMulai, jamSelesai);
        } else {
            LocalDate tanggalMulai = rs.getDate("tanggal_mulai").toLocalDate();
            LocalDate tanggalSelesai = rs.getDate("tanggal_selesai").toLocalDate();
            booking = new BookingPerHari(tanggalMulai, tanggalSelesai);
        }

        booking.setIdBooking(rs.getInt("id_booking"));
        booking.setIdUser(rs.getInt("id_user"));
        booking.setIdSepeda(rs.getInt("id_sepeda"));
        booking.setTotalBiaya(rs.getDouble("total_biaya"));
        booking.setDenda(rs.getDouble("denda"));
        booking.setStatusBooking(rs.getString("status_booking"));

        Timestamp waktuKembali = rs.getTimestamp("waktu_kembali_aktual");
        if (waktuKembali != null) {
            booking.setWaktuKembaliAktual(waktuKembali.toLocalDateTime());
        }

        return booking;
    }

}
