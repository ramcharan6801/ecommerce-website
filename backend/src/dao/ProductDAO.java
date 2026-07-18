package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import servlet.DBConnection;

public class ProductDAO {

    public List<String[]> getAllProducts() {
        List<String[]> products = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM products";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String[] product = {
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("price"),
                    rs.getString("image")
                };
                products.add(product);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }
}