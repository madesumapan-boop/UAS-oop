package model;

import java.util.Date;

import java.time.LocalDateTime;

public abstract class Booking {

    protected int idBooking;
    protected int idUser;
    protected int idSepeda;
    protected double totalBiaya;
    protected double denda;
    protected String statusBooking;
    protected LocalDateTime waktuKembaliAktual;

    public Booking() {
        this.statusBooking = "dikonfirmasi";
        this.denda = 0;
    }

    public abstract double hitungBiaya(Sepeda sepeda);

    public abstract double hitungDenda(Sepeda sepeda);

    public abstract String getJenisSewa();

    public final double hitungTotalBayar(Sepeda sepeda) {
        return hitungBiaya(sepeda) + hitungDenda(sepeda);
    }

    public int getIdBooking() {
        return idBooking;
    }

    public void setIdBooking(int idBooking) {
        this.idBooking = idBooking;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public int getIdSepeda() {
        return idSepeda;
    }

    public void setIdSepeda(int idSepeda) {
        this.idSepeda = idSepeda;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(double totalBiaya) {
        this.totalBiaya = totalBiaya;
    }

    public double getDenda() {
        return denda;
    }

    public void setDenda(double denda) {
        this.denda = denda;
    }

    public String getStatusBooking() {
        return statusBooking;
    }

    public void setStatusBooking(String statusBooking) {
        this.statusBooking = statusBooking;
    }

    public LocalDateTime getWaktuKembaliAktual() {
        return waktuKembaliAktual;
    }

    public void setWaktuKembaliAktual(LocalDateTime waktuKembaliAktual) {
        this.waktuKembaliAktual = waktuKembaliAktual;
    }
}
