import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    // Database credentials
                    "jdbc:mysql://localhost:3307/library_db",
                    "root",
                    "CSE_Squad");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
