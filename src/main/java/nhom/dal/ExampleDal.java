package nhom.dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.DBConnect;

public class ExampleDal {
    // Ví dụ phương thức lấy thông tin khách hàng
    public void getKhachHang(String maKhachHang) {
        String sql = "SELECT * FROM KhachHang WHERE maKhachHang = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maKhachHang);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                System.out.println("Mã KH: " + rs.getString("maKhachHang"));
                System.out.println("Tên KH: " + rs.getString("tenKhachHang"));
                System.out.println("SĐT: " + rs.getString("sdt"));
                System.out.println("Email: " + rs.getString("email"));
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi truy vấn dữ liệu: " + e.getMessage());
        }
    }

    // Ví dụ phương thức thêm khách hàng mới
    public void addKhachHang(String maKhachHang, String tenKhachHang, String sdt, String email, String matKhau, double soGioChoi, double soDu, String maLoaiKhachHang) {
        String sql = "INSERT INTO KhachHang (maKhachHang, tenKhachHang, sdt, email, matKhau, soGioChoi, soDu, maLoaiKhachHang) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maKhachHang);
            pstmt.setString(2, tenKhachHang);
            pstmt.setString(3, sdt);
            pstmt.setString(4, email);
            pstmt.setString(5, matKhau);
            pstmt.setDouble(6, soGioChoi);
            pstmt.setDouble(7, soDu);
            pstmt.setString(8, maLoaiKhachHang);
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Đã thêm " + rowsAffected + " khách hàng mới");
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm khách hàng: " + e.getMessage());
        }
    }

    // Ví dụ phương thức cập nhật thông tin khách hàng
    public void updateKhachHang(String maKhachHang, String tenKhachHang, String sdt, String email) {
        String sql = "UPDATE KhachHang SET tenKhachHang = ?, sdt = ?, email = ? WHERE maKhachHang = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, tenKhachHang);
            pstmt.setString(2, sdt);
            pstmt.setString(3, email);
            pstmt.setString(4, maKhachHang);
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Đã cập nhật " + rowsAffected + " khách hàng");
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật khách hàng: " + e.getMessage());
        }
    }

    // Ví dụ phương thức xóa khách hàng
    public void deleteKhachHang(String maKhachHang) {
        String sql = "DELETE FROM KhachHang WHERE maKhachHang = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maKhachHang);
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Đã xóa " + rowsAffected + " khách hàng");
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa khách hàng: " + e.getMessage());
        }
    }
} 