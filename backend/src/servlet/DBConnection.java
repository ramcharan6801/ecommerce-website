package servlet;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            String dbUrl = System.getenv("DB_URL");
            String dbUser = System.getenv("DB_USER");
            String dbPassword = System.getenv("DB_PASSWORD");

            con = DriverManager.getConnection(dbUrl, dbUser, dbPassword);

            System.out.println("Database Connected");

        } catch(Exception e) {

            System.out.println(e);
        }

        return con;
    }
}
