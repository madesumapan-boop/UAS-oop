/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;
import config.DBConnection;
import java.sql.Connection;

/**
 *
 * @author ASUS
 */
public class TestKoneksi {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Koneksi database BERHASIL!");
        } catch (Exception e) {
            System.out.println("Koneksi database GAGAL: " + e.getMessage());
        }
    }
}
