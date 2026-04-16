package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/smart_inventory_db",
                "root",
                "Doraik#12"
            );

            System.out.println("Database Connected Successfully!");
            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ✅ THIS PART IS MISSING IN YOUR FILE
    public static void main(String[] args) {
        getConnection();//static method called directly no need to creat an object
    }
}

//Java Swing ↔ JDBC ↔ MySQL