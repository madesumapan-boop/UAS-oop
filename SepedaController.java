/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.SepedaDAO;
import dao.impl.SepedaDAOImpl;
import model.Sepeda;
 
import java.util.List;
/**
 *
 * @author ASUS
 */

public class SepedaController {

    private final SepedaDAO sepedaDAO;
 
    public SepedaController() {
        this.sepedaDAO = new SepedaDAOImpl();
    }
 
    public List<Sepeda> ambilSemuaSepeda() {
        return sepedaDAO.ambilSemua();
    }
 
    public List<Sepeda> ambilSepedaTersedia() {
        return sepedaDAO.ambilYangTersedia();
    }
 
    public Sepeda ambilSepedaById(int idSepeda) {
        return sepedaDAO.ambilById(idSepeda);
    }
 
    public String tambahSepeda(String namaSepeda, String tipe, double hargaPerJam,
                                double hargaPerHari, double dendaPerJam, double dendaPerHari) {
 
        String pesanValidasi = validasiInput(namaSepeda, hargaPerJam, hargaPerHari);
        if (pesanValidasi != null) {
            return pesanValidasi;
        }
 
        Sepeda sepeda = new Sepeda(namaSepeda.trim(), tipe, hargaPerJam, hargaPerHari,
                dendaPerJam, dendaPerHari, "tersedia");
 
        boolean berhasil = sepedaDAO.tambah(sepeda);
        return berhasil ? null : "Gagal menambah sepeda, silakan coba lagi.";
    }
 
    public String updateSepeda(Sepeda sepeda) {
        String pesanValidasi = validasiInput(sepeda.getNamaSepeda(),
                sepeda.getHargaPerJam(), sepeda.getHargaPerHari());
        if (pesanValidasi != null) {
            return pesanValidasi;
        }
 
        boolean berhasil = sepedaDAO.update(sepeda);
        return berhasil ? null : "Gagal mengubah data sepeda, silakan coba lagi.";
    }
 
    public boolean hapusSepeda(int idSepeda) {
        return sepedaDAO.hapus(idSepeda);
    }
 
    private String validasiInput(String namaSepeda, double hargaPerJam, double hargaPerHari) {
        if (namaSepeda == null || namaSepeda.trim().isEmpty()) {
            return "Nama sepeda tidak boleh kosong.";
        }
        if (hargaPerJam < 0 || hargaPerHari < 0) {
            return "Harga tidak boleh bernilai negatif.";
        }
        if (hargaPerJam == 0 && hargaPerHari == 0) {
            return "Minimal salah satu harga (per jam / per hari) harus diisi.";
        }
        return null; 
    }
}