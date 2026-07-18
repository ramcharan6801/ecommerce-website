package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import servlet.DBConnection;

public class UserDAO {

    // Register User
    public boolean registerUser(String username, String email, String password) {
        boolean success = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                success = true;
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }

    // Login User
    public boolean loginUser(String email, String password) {
        boolean success = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                success = true;
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }
}