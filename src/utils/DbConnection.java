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
            Class.forName("org.mariadb.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected");
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("Connection failed");
        }
    }

    private DbConnection() {}

    public static Connection getConnection() {
        return connection;
    }
}