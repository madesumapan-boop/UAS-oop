/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author ASUS
 */
import dao.BookingDAO;
import dao.PembayaranDAO;
import dao.SepedaDAO;
import dao.impl.BookingDAOImpl;
import dao.impl.PembayaranDAOImpl;
import dao.impl.SepedaDAOImpl;
import model.Booking;
import model.BookingPerHari;
import model.BookingPerJam;
import model.Pembayaran;
import model.Sepeda;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class BookingController {

    private final BookingDAO bookingDAO;
    private final SepedaDAO sepedaDAO;
    private final PembayaranDAO pembayaranDAO;

    public BookingController() {
        this.bookingDAO = new BookingDAOImpl();
        this.sepedaDAO = new SepedaDAOImpl();
        this.pembayaranDAO = new PembayaranDAOImpl();
    }

    public String buatBookingPerJam(int idUser, int idSepeda,
            LocalDate tanggal, LocalTime jamMulai, LocalTime jamSelesai) {

        Sepeda sepeda = sepedaDAO.ambilById(idSepeda);
        if (sepeda == null) {
            return "Sepeda tidak ditemukan.";
        }
        if (!sepeda.isTersedia()) {
            return "Sepeda sedang disewa, silakan pilih sepeda lain.";
        }

        BookingPerJam booking = new BookingPerJam(tanggal, jamMulai, jamSelesai);
        booking.setIdUser(idUser);
        booking.setIdSepeda(idSepeda);

        return simpanBookingBaruDanPembayaran(booking, sepeda);
    }

    public String buatBookingPerHari(int idUser, int idSepeda,
            LocalDate tanggalMulai, LocalDate tanggalSelesai) {

        Sepeda sepeda = sepedaDAO.ambilById(idSepeda);
        if (sepeda == null) {
            return "Sepeda tidak ditemukan.";
        }
        if (!sepeda.isTersedia()) {
            return "Sepeda sedang disewa, silakan pilih sepeda lain.";
        }

        BookingPerHari booking = new BookingPerHari(tanggalMulai, tanggalSelesai);
        booking.setIdUser(idUser);
        booking.setIdSepeda(idSepeda);

        return simpanBookingBaruDanPembayaran(booking, sepeda);
    }

    private String simpanBookingBaruDanPembayaran(Booking booking, Sepeda sepeda) {
        double totalBiaya = booking.hitungBiaya(sepeda);
        booking.setTotalBiaya(totalBiaya);

        boolean berhasilSimpanBooking = bookingDAO.simpan(booking);
        if (!berhasilSimpanBooking) {
            return "Gagal menyimpan booking, silakan coba lagi.";
        }

        sepedaDAO.updateStatus(sepeda.getIdSepeda(), "disewa");

        Pembayaran pembayaran = new Pembayaran(booking.getIdBooking(), totalBiaya, "tunai");
        pembayaranDAO.simpan(pembayaran);

        return null; // sukses
    }

    public String prosesPengembalian(int idBooking) {
        Booking booking = bookingDAO.ambilById(idBooking);
        if (booking == null) {
            return "Booking tidak ditemukan.";
        }

        Sepeda sepeda = sepedaDAO.ambilById(booking.getIdSepeda());
        if (sepeda == null) {
            return "Sepeda tidak ditemukan.";
        }

        booking.setWaktuKembaliAktual(LocalDateTime.now());
        double denda = booking.hitungDenda(sepeda);
        booking.setDenda(denda);
        booking.setStatusBooking("selesai");

        boolean berhasilUpdate = bookingDAO.update(booking);
        if (!berhasilUpdate) {
            return "Gagal update booking, silakan coba lagi.";
        }

        sepedaDAO.updateStatus(sepeda.getIdSepeda(), "tersedia");

        if (denda > 0) {
            Pembayaran pembayaran = pembayaranDAO.ambilByBooking(idBooking);
            if (pembayaran != null) {
                double jumlahBaru = pembayaran.getJumlahBayar() + denda;
                pembayaranDAO.updateJumlahBayar(pembayaran.getIdPembayaran(), jumlahBaru);
            }
        }

        return null;
    }

    public List<Booking> ambilSemuaBooking() {
        return bookingDAO.ambilSemua();
    }

    public List<Booking> ambilBookingByUser(int idUser) {
        return bookingDAO.ambilByUser(idUser);
    }

    public Booking ambilBookingById(int idBooking) {
        return bookingDAO.ambilById(idBooking);
    }
}
