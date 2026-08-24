package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mariadb://localhost:3306/RestaurantManagementDB";
    private static final String USER = "cprg211";
    private static final String PASSWORD = "Amanuel123";

    private static boolean connected = false;

    public static Connection getConnection() {

        try {

            Connection connection =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            if (!connected) {

                System.out.println("Database Connected Successfully!");
                connected = true;

            }

            return connection;

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

            return null;

        }

    }

}