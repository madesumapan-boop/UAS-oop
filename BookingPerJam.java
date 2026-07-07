package model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class BookingPerJam extends Booking {

    private LocalDate tanggal;
    private LocalTime jamMulai;
    private LocalTime jamSelesai;

    public BookingPerJam() {
        super();
    }

    public BookingPerJam(LocalDate tanggal, LocalTime jamMulai, LocalTime jamSelesai) {
        super();
        this.tanggal = tanggal;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    @Override
    public double hitungBiaya(Sepeda sepeda) {
        double durasiJam = Duration.between(jamMulai, jamSelesai).toMinutes() / 60.0;
        return durasiJam * sepeda.getHargaPerJam();
    }

    @Override
    public double hitungDenda(Sepeda sepeda) {

        if (waktuKembaliAktual == null) {
            return 0;
        }

        LocalTime jamKembali = waktuKembaliAktual.toLocalTime();

        if (!jamKembali.isAfter(jamSelesai)) {
            return 0;
        }

        long menitTelat = Duration.between(jamSelesai, jamKembali).toMinutes();

        long jamTelat = (long) Math.ceil(menitTelat / 60.0);

        return jamTelat * sepeda.getDendaPerJam();
    }

    @Override
    public String getJenisSewa() {
        return "per_jam";
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public LocalTime getJamMulai() {
        return jamMulai;
    }

    public void setJamMulai(LocalTime jamMulai) {
        this.jamMulai = jamMulai;
    }

    public LocalTime getJamSelesai() {
        return jamSelesai;
    }

    public void setJamSelesai(LocalTime jamSelesai) {
        this.jamSelesai = jamSelesai;
    }

}
