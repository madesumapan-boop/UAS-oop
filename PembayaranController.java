/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.PembayaranDAO;
import dao.impl.PembayaranDAOImpl;
import model.Pembayaran;

import java.util.List;

/**
 *
 * @author ASUS
 */
public class PembayaranController {

    private final PembayaranDAO pembayaranDAO;

    public PembayaranController() {
        this.pembayaranDAO = (PembayaranDAO) new PembayaranDAOImpl();
    }

    public List<Pembayaran> ambilSemuaPembayaran() {
        return pembayaranDAO.ambilSemua();
    }

    public Pembayaran ambilPembayaranByBooking(int idBooking) {
        return pembayaranDAO.ambilByBooking(idBooking);
    }

    public Pembayaran ambilPembayaranById(int idPembayaran) {
        return pembayaranDAO.ambilById(idPembayaran);
    }

    public boolean tandaiLunas(int idPembayaran) {
        return pembayaranDAO.tandaiLunas(idPembayaran);
    }
}
