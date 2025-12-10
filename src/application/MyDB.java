package application;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyDB {

    private static final String URL = "jdbc:mysql://localhost:3306/employmentdb";
    private static final String USER = "root";
    private static final String PASS = "Adewale$1"; // replace with your password

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}