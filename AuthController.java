/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UserDAO;
import dao.impl.UserDAOImpl;
import model.User;

/**
 *
 * @author ASUS
 */

public class AuthController {

    private static final String PREFIX_KODE_ADMIN = "123_"; // kode rahasia di depan username
    private final UserDAO userDAO;

    public AuthController() {
        this.userDAO = new UserDAOImpl();
    }

    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            return null;
        }
        return userDAO.login(username.trim(), password);
    }

    public String register(String nama, String username, String password, String noHp) {
        if (nama == null || nama.trim().isEmpty()) {
            return "Nama tidak boleh kosong.";
        }
        if (username == null || username.trim().isEmpty()) {
            return "Username tidak boleh kosong.";
        }
        if (password == null || password.trim().isEmpty()) {
            return "Password tidak boleh kosong.";
        }

        String usernameBersih = username.trim();
        String role = "penyewa";

        if (usernameBersih.startsWith(PREFIX_KODE_ADMIN)) {
            usernameBersih = usernameBersih.substring(PREFIX_KODE_ADMIN.length()).trim();
            role = "admin";
        }

        if (usernameBersih.isEmpty()) {
            return "Username tidak boleh kosong.";
        }

        if (userDAO.cekUsernameSudahAda(usernameBersih)) {
            return "Username sudah dipakai, silakan pilih username lain.";
        }

        User userBaru = new User(usernameBersih, password, nama.trim(), noHp, role);
        boolean berhasil = userDAO.register(userBaru);

        return berhasil ? null : "Gagal mendaftar, silakan coba lagi.";
    }

    public User ambilUserById(int idUser) {
        return userDAO.ambilById(idUser);
    }
}
