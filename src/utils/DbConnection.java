package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private static Connection connection;
    private static final String URL = "jdbc:mariadb://localhost:3306/gestion_des_paiements";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";


    static {
        try {
            try {
                Class.forName("org.mariadb.jdbc.Driver");
                System.out.println("Driver loaded successfully");
            } catch (ClassNotFoundException e) {
                System.err.println(" Driver not found");
                throw new RuntimeException(e);
            }
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Connection failed");
        }
    }

    private DbConnection() {}

    public static Connection getConnection() {
        return connection;
    }
}