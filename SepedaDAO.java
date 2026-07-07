/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Sepeda;
import java.util.List;

/**
 *
 * @author ASUS
 */
public interface SepedaDAO {

    List<Sepeda> ambilSemua();

    List<Sepeda> ambilYangTersedia();

    Sepeda ambilById(int idSepeda);

    boolean tambah(Sepeda sepeda);

    boolean update(Sepeda sepeda);

    boolean hapus(int idSepeda);

    boolean updateStatus(int idSepeda, String statusBaru);
}
