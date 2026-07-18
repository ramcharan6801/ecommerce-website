package servlet;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/btechdeals?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "Srinu.1234"
            );

            System.out.println("Database Connected");

        } catch(Exception e) {

            System.out.println(e);
        }

        return con;
    }
}