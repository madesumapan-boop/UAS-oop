/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.User;
import java.util.List;

/**
 *
 * @author ASUS
 */
public interface UserDAO {

    User login(String username, String password);

    User ambilById(int idUser);

    boolean register(User user);

    boolean cekUsernameSudahAda(String username);
}
