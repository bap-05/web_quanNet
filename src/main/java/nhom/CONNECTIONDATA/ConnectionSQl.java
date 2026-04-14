package nhom.CONNECTIONDATA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionSQl {
     public static void main(String[] args) {

        Connection connection = null;

        try {
            // Nạp driver cho SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); 
            // Kết nối đến SQL Server
            connection = DriverManager.getConnection(
                "jdbc:sqlserver://localhost\\SQL2022;databaseName=dbNET;encrypt=false;trustServerCertificate=true",
                "netgamer_app", "NetGamer@2026!"
            );
            
            System.out.println("Kết nối thành công!");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver không tìm thấy: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Kết nối thất bại: " + e.getMessage());
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                    System.out.println("Kết nối đã được đóng thành công!");
                } catch (SQLException e) {
                    System.out.println("Không thể đóng kết nối: " + e.getMessage());
                }
            }
        }
    }
}
