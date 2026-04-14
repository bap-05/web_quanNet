package nhom.CONNECTIONDATA;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class JDBCUtil {
    public static Connection getConnection()
    {
        Connection c = null;

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); 
            c = DriverManager.getConnection(
                "jdbc:sqlserver://localhost\\SQL2022;databaseName=dbNET;encrypt=false;trustServerCertificate=true",
                "netgamer_app",
                "NetGamer@2026!"
            );
            System.out.println("Kết nối thành công!");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver không tìm thấy: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Kết nối thất bại: " + e.getMessage());
        }
        return c;
    }

    public static void closeConnection(Connection c)
    {
        try {
            if(c!=null)
                c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
