/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Pembayaran;
import java.util.List;

/**
 *
 * @author ASUS
 */
public interface PembayaranDAO {

    boolean simpan(Pembayaran pembayaran);

    List<Pembayaran> ambilSemua();

    Pembayaran ambilByBooking(int idBooking);

    Pembayaran ambilById(int idPembayaran);

    boolean updateJumlahBayar(int idPembayaran, double jumlahBayarBaru);

    boolean tandaiLunas(int idPembayaran);
}
