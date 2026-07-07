/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Booking;
import java.util.List;

/**
 *
 * @author ASUS
 */
public interface BookingDAO {

    boolean simpan(Booking booking);

    List<Booking> ambilSemua();

    List<Booking> ambilByUser(int idUser);

    Booking ambilById(int idBooking);

    boolean update(Booking booking);
}
