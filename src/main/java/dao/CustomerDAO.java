package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Customer;
import model.CustomerType;
import util.DBConnect;

public class CustomerDAO {

    public static String generateNextCustomerId() {
        String sql = "SELECT MAX(CAST(SUBSTRING(maKhachHang, 3, 4) AS INT)) AS maxId "
                + "FROM KhachHang WHERE maKhachHang LIKE 'KH%'";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                if (rs.wasNull()) {
                    return "KH0001";
                }
                return String.format("KH%04d", maxId + 1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Khong the tao ma khach hang moi: " + e.getMessage(), e);
        }

        return "KH0001";
    }

    public static boolean customerExists(String maKhachHang) {
        return exists("SELECT COUNT(*) FROM KhachHang WHERE maKhachHang = ?", maKhachHang);
    }

    public static boolean phoneExists(String sdt, String excludeMaKhachHang) {
        return existsWithExclude("SELECT COUNT(*) FROM KhachHang WHERE sdt = ?", sdt, excludeMaKhachHang);
    }

    public static boolean emailExists(String email, String excludeMaKhachHang) {
        return existsWithExclude("SELECT COUNT(*) FROM KhachHang WHERE email = ?", email, excludeMaKhachHang);
    }

    public static List<Customer> getCustomers(String keyword) {
        List<Customer> customers = new ArrayList<>();
        String trimmedKeyword = keyword == null ? "" : keyword.trim();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT kh.maKhachHang, kh.tenKhachHang, kh.sdt, kh.email, kh.soGioChoi, kh.soDu, ");
        sql.append("kh.maLoaiKhachHang, lkh.tenLoaiKhachHang ");
        sql.append("FROM KhachHang kh ");
        sql.append("LEFT JOIN LoaiKhachHang lkh ON kh.maLoaiKhachHang = lkh.maLoaiKhachHang ");

        if (!trimmedKeyword.isEmpty()) {
            sql.append("WHERE kh.maKhachHang LIKE ? ");
            sql.append("OR kh.tenKhachHang LIKE ? ");
            sql.append("OR kh.sdt LIKE ? ");
            sql.append("OR kh.email LIKE ? ");
        }

        sql.append("ORDER BY kh.maKhachHang ASC");

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            if (!trimmedKeyword.isEmpty()) {
                String searchPattern = "%" + trimmedKeyword + "%";
                stmt.setString(1, searchPattern);
                stmt.setString(2, searchPattern);
                stmt.setString(3, searchPattern);
                stmt.setString(4, searchPattern);
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Customer customer = new Customer();
                    customer.setMaKhachHang(rs.getString("maKhachHang"));
                    customer.setTenKhachHang(rs.getString("tenKhachHang"));
                    customer.setSdt(rs.getString("sdt"));
                    customer.setEmail(rs.getString("email"));
                    customer.setSoGioChoi(rs.getDouble("soGioChoi"));
                    customer.setSoDu(rs.getDouble("soDu"));
                    customer.setMaLoaiKhachHang(rs.getString("maLoaiKhachHang"));
                    customer.setTenLoaiKhachHang(rs.getString("tenLoaiKhachHang"));
                    customers.add(customer);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Khong the lay danh sach khach hang: " + e.getMessage(), e);
        }

        return customers;
    }

    public static Customer getCustomerById(String maKhachHang) {
        String sql = "SELECT kh.maKhachHang, kh.tenKhachHang, kh.sdt, kh.email, kh.matKhau, kh.soGioChoi, kh.soDu, "
                + "kh.maLoaiKhachHang, lkh.tenLoaiKhachHang "
                + "FROM KhachHang kh "
                + "LEFT JOIN LoaiKhachHang lkh ON kh.maLoaiKhachHang = lkh.maLoaiKhachHang "
                + "WHERE kh.maKhachHang = ?";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maKhachHang);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Customer customer = new Customer();
                    customer.setMaKhachHang(rs.getString("maKhachHang"));
                    customer.setTenKhachHang(rs.getString("tenKhachHang"));
                    customer.setSdt(rs.getString("sdt"));
                    customer.setEmail(rs.getString("email"));
                    customer.setMatKhau(rs.getString("matKhau"));
                    customer.setSoGioChoi(rs.getDouble("soGioChoi"));
                    customer.setSoDu(rs.getDouble("soDu"));
                    customer.setMaLoaiKhachHang(rs.getString("maLoaiKhachHang"));
                    customer.setTenLoaiKhachHang(rs.getString("tenLoaiKhachHang"));
                    return customer;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Khong the lay thong tin khach hang: " + e.getMessage(), e);
        }

        return null;
    }

    public static List<CustomerType> getCustomerTypes() {
        List<CustomerType> customerTypes = new ArrayList<>();
        String sql = "SELECT maLoaiKhachHang, tenLoaiKhachHang FROM LoaiKhachHang ORDER BY maLoaiKhachHang ASC";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                customerTypes.add(new CustomerType(
                        rs.getString("maLoaiKhachHang"),
                        rs.getString("tenLoaiKhachHang")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Khong the lay danh sach loai khach hang: " + e.getMessage(), e);
        }

        return customerTypes;
    }

    public static void updateCustomer(Customer customer) {
        boolean changePassword = customer.getMatKhau() != null && !customer.getMatKhau().trim().isEmpty();
        StringBuilder sql = new StringBuilder();
        sql.append("UPDATE KhachHang SET tenKhachHang = ?, sdt = ?, email = ?, maLoaiKhachHang = ?");
        if (changePassword) {
            sql.append(", matKhau = ?");
        }
        sql.append(" WHERE maKhachHang = ?");

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            int index = 1;
            stmt.setString(index++, customer.getTenKhachHang());
            stmt.setString(index++, customer.getSdt());
            stmt.setString(index++, customer.getEmail());
            stmt.setString(index++, customer.getMaLoaiKhachHang());
            if (changePassword) {
                stmt.setString(index++, customer.getMatKhau().trim());
            }
            stmt.setString(index, customer.getMaKhachHang());
            stmt.executeUpdate();
        } catch (SQLException e) {
            String message = e.getMessage() == null ? "" : e.getMessage();
            if (message.contains("UNIQUE") || message.contains("duplicate") || message.contains("violation")) {
                throw new RuntimeException("So dien thoai hoac email da ton tai.", e);
            }
            throw new RuntimeException("Khong the cap nhat khach hang: " + message, e);
        }
    }

    public static void insertCustomer(Customer customer) {
        String sql = "INSERT INTO KhachHang (maKhachHang, tenKhachHang, sdt, email, matKhau, soGioChoi, soDu, maLoaiKhachHang) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, customer.getMaKhachHang());
            stmt.setString(2, customer.getTenKhachHang());
            stmt.setString(3, customer.getSdt());
            stmt.setString(4, customer.getEmail());
            stmt.setString(5, customer.getMatKhau());
            stmt.setDouble(6, customer.getSoGioChoi());
            stmt.setDouble(7, customer.getSoDu());
            stmt.setString(8, customer.getMaLoaiKhachHang());
            stmt.executeUpdate();
        } catch (SQLException e) {
            String message = e.getMessage() == null ? "" : e.getMessage();
            if (message.contains("UNIQUE") || message.contains("duplicate") || message.contains("violation")) {
                throw new RuntimeException("So dien thoai hoac email da ton tai.", e);
            }
            throw new RuntimeException("Khong the them khach hang: " + message, e);
        }
    }

    public static void deleteCustomer(String maKhachHang) {
        String sql = "DELETE FROM KhachHang WHERE maKhachHang = ?";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maKhachHang);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Khong the xoa khach hang: " + e.getMessage(), e);
        }
    }

    private static boolean exists(String sql, String value) {
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, value);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Khong the kiem tra du lieu khach hang: " + e.getMessage(), e);
        }
    }

    private static boolean existsWithExclude(String sql, String value, String excludeMaKhachHang) {
        if (excludeMaKhachHang == null || excludeMaKhachHang.trim().isEmpty()) {
            return exists(sql, value);
        }

        String query = sql + " AND maKhachHang <> ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, value);
            stmt.setString(2, excludeMaKhachHang);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Khong the kiem tra du lieu khach hang: " + e.getMessage(), e);
        }
    }
}
