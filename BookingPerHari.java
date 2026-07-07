package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookingPerHari extends Booking {

    private LocalDate tanggalMulai;
    private LocalDate tanggalSelesai;

    public BookingPerHari() {
        super();
    }

    public BookingPerHari(LocalDate tanggalMulai, LocalDate tanggalSelesai) {
        super();
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
    }

    @Override
    public double hitungBiaya(Sepeda sepeda) {
        long jumlahHari = ChronoUnit.DAYS.between(tanggalMulai, tanggalSelesai);
        return jumlahHari * sepeda.getHargaPerHari();
    }

    @Override
    public double hitungDenda(Sepeda sepeda) {
        if (waktuKembaliAktual == null) {
            return 0;
        }

        LocalDate tanggalKembali = waktuKembaliAktual.toLocalDate();

        if (!tanggalKembali.isAfter(tanggalSelesai)) {
            return 0;
        }

        long hariTelat = ChronoUnit.DAYS.between(tanggalSelesai, tanggalKembali);
        return hariTelat * sepeda.getDendaPerHari();
    }

    @Override
    public String getJenisSewa() {
        return "per_hari";
    }

    public LocalDate getTanggalMulai() {
        return tanggalMulai;
    }

    public void setTanggalMulai(LocalDate tanggalMulai) {
        this.tanggalMulai = tanggalMulai;
    }

    public LocalDate getTanggalSelesai() {
        return tanggalSelesai;
    }

    public void setTanggalSelesai(LocalDate tanggalSelesai) {
        this.tanggalSelesai = tanggalSelesai;
    }

}
