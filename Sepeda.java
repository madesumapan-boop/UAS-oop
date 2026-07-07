package model;

public class Sepeda {

    private int idSepeda;
    private String namaSepeda;
    private String tipe;
    private double hargaPerJam;
    private double hargaPerHari;
    private double dendaPerJam;
    private double dendaPerHari;
    private String status;

    public Sepeda() {
    }

    public Sepeda(int idSepeda, String namaSepeda, String tipe,
            double hargaPerJam, double hargaPerHari,
            double dendaPerJam, double dendaPerHari, String status) {
        this.idSepeda = idSepeda;
        this.namaSepeda = namaSepeda;
        this.tipe = tipe;
        this.hargaPerJam = hargaPerJam;
        this.hargaPerHari = hargaPerHari;
        this.dendaPerJam = dendaPerJam;
        this.dendaPerHari = dendaPerHari;
        this.status = status;
    }

    public Sepeda(String namaSepeda, String tipe,
            double hargaPerJam, double hargaPerHari,
            double dendaPerJam, double dendaPerHari, String status) {
        this.namaSepeda = namaSepeda;
        this.tipe = tipe;
        this.hargaPerJam = hargaPerJam;
        this.hargaPerHari = hargaPerHari;
        this.dendaPerJam = dendaPerJam;
        this.dendaPerHari = dendaPerHari;
        this.status = status;
    }

    public int getIdSepeda() {
        return idSepeda;
    }

    public void setIdSepeda(int idSepeda) {
        this.idSepeda = idSepeda;
    }

    public String getNamaSepeda() {
        return namaSepeda;
    }

    public void setNamaSepeda(String namaSepeda) {
        this.namaSepeda = namaSepeda;
    }

    public String getTipe() {
        return tipe;
    }

    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    public double getHargaPerJam() {
        return hargaPerJam;
    }

    public void setHargaPerJam(double hargaPerJam) {
        this.hargaPerJam = hargaPerJam;
    }

    public double getHargaPerHari() {
        return hargaPerHari;
    }

    public void setHargaPerHari(double hargaPerHari) {
        this.hargaPerHari = hargaPerHari;
    }

    public double getDendaPerJam() {
        return dendaPerJam;
    }

    public void setDendaPerJam(double dendaPerJam) {
        this.dendaPerJam = dendaPerJam;
    }

    public double getDendaPerHari() {
        return dendaPerHari;
    }

    public void setDendaPerHari(double dendaPerHari) {
        this.dendaPerHari = dendaPerHari;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isTersedia() {
        return "tersedia".equalsIgnoreCase(status);
    }
}
