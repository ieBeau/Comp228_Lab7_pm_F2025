package com.pm.lab7;

import java.sql.*;

public class DbConnection {

    private static final String url = "jdbc:mysql://localhost:3306/lab7";
    private static final String username = "root";
    private static final String password = "8272022!";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

}
