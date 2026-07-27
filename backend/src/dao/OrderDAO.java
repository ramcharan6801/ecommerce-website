package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import servlet.DBConnection;

public class OrderDAO {

    // Place order from cart
    public boolean placeOrder(String userEmail, String address, String phone) {
        boolean success = false;
        try {
            Connection con = DBConnection.getConnection();

            // Insert each cart item as order, including address and phone
            String orderQuery = "INSERT INTO orders (user_email, product_id, quantity, total_price, address, phone) " +
                                "SELECT c.user_email, c.product_id, c.quantity, (p.price * c.quantity), ?, ? " +
                                "FROM cart c JOIN products p ON c.product_id = p.id " +
                                "WHERE c.user_email = ?";
            PreparedStatement orderPs = con.prepareStatement(orderQuery);
            orderPs.setString(1, address);
            orderPs.setString(2, phone);
            orderPs.setString(3, userEmail);
            int rows = orderPs.executeUpdate();

            // Clear cart after order
            String clearCart = "DELETE FROM cart WHERE user_email = ?";
            PreparedStatement clearPs = con.prepareStatement(clearCart);
            clearPs.setString(1, userEmail);
            clearPs.executeUpdate();

            if (rows > 0) success = true;
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }

    // Get all orders for a user
    public List<String[]> getOrders(String userEmail) {
        List<String[]> orders = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT o.id, p.name, o.quantity, o.total_price, o.order_date, o.address, o.phone " +
                          "FROM orders o JOIN products p ON o.product_id = p.id " +
                          "WHERE o.user_email = ? ORDER BY o.order_date DESC";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, userEmail);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String[] order = {
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("quantity"),
                    rs.getString("total_price"),
                    rs.getString("order_date"),
                    rs.getString("address"),
                    rs.getString("phone")
                };
                orders.add(order);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return orders;
    }
}
