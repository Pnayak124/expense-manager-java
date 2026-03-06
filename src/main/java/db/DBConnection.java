package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/expense_manager";
    private static final String USER = "root";
    private static final String PASSWORD = "Pawan@1916";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ DB Connected Successfully!");
            return con;

        } catch (Exception e) {
            System.out.println("❌ DB Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }

}
