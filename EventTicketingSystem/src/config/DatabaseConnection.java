package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static Connection connection;

    public static Connection getConnection() {

        try {

            if (connection == null || connection.isClosed()) {

                String url =
                    "jdbc:mysql://localhost:3306/event_ticketing";

                String user = "root";

                String password = "";

                DriverManager.registerDriver(
                    new com.mysql.cj.jdbc.Driver()
                );

                connection =
                    DriverManager.getConnection(
                        url,
                        user,
                        password
                    );

                System.out.println("Database Connected");
            }

        } catch (Exception e) {

            System.out.println(
                "Connection Failed : "
                + e.getMessage()
            );
        }

        return connection;
    }
}