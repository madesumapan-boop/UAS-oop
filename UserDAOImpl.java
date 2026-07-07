/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

/**
 *
 * @author ASUS
 */
import dao.UserDAO;
import dao.UserDAO;
import model.User;
import config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDAOImpl implements UserDAO {

    public User login(String username, String password) {
        String sql = "SELECT * FROM user WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Gagal login: " + e.getMessage());
        }

        return null;
    }

    @Override
    public User ambilById(int idUser) {
        String sql = "SELECT * FROM user WHERE id_user = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUser);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil user by id: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean register(User user) {
        if (cekUsernameSudahAda(user.getUsername())) {
            return false;
        }

        String sql = "INSERT INTO user (username, password, nama, no_hp, role) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getNama());
            stmt.setString(4, user.getNoHp());
            stmt.setString(5, user.getRole());

            int barisTerpengaruh = stmt.executeUpdate();
            if (barisTerpengaruh == 0) {
                return false;
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    user.setIdUser(generatedKeys.getInt(1));
                }
            }

            return true;

        } catch (SQLException e) {
            System.err.println("Gagal register: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean cekUsernameSudahAda(String username) {
        String sql = "SELECT id_user FROM user WHERE username = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.err.println("Gagal cek username: " + e.getMessage());
            return false;
        }
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("id_user"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("nama"),
                rs.getString("no_hp"),
                rs.getString("role")
        );
    }
}
