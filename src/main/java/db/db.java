package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class db {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/employee?serverTimezone=Asia/Seoul&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "1004";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    
    public static Connection getConnection() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
