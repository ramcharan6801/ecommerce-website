package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import servlet.DBConnection;

public class CartDAO {

    // Add product to cart
    public boolean addToCart(String userEmail, int productId) {
        boolean success = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO cart (user_email, product_id, quantity) VALUES (?, ?, 1)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, userEmail);
            ps.setInt(2, productId);
            int rows = ps.executeUpdate();
            if (rows > 0) success = true;
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }

    // Get all cart items for a user
    public List<String[]> getCartItems(String userEmail) {
        List<String[]> items = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT p.id, p.name, p.price, c.quantity FROM cart c JOIN products p ON c.product_id = p.id WHERE c.user_email = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, userEmail);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String[] item = {
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("price"),
                    rs.getString("quantity")
                };
                items.add(item);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return items;
    }

    // Remove item from cart
    public boolean removeFromCart(int cartId) {
        boolean success = false;
        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM cart WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, cartId);
            int rows = ps.executeUpdate();
            if (rows > 0) success = true;
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }
}