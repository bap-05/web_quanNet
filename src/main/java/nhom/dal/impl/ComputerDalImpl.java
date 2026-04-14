package nhom.dal.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Computer;
import nhom.dal.ComputerDal;
import util.DBConnect;

public class ComputerDalImpl implements ComputerDal {
    
    @Override
    public List<Computer> getAllComputers() {
        List<Computer> computers = new ArrayList<>();
        String sql = "SELECT m.maMay, m.tenMay, m.trangThai, m.maKhu, " +
                    "k.tenKhu, " +
                    "COALESCE(m.maKhachHang, '') as maKhachHang, " +
                    "COALESCE(kh.tenKhachHang, '') as tenKhachHang, " +
                    "COALESCE(kh.soGioChoi, 0) as soGioChoi, " +
                    "COALESCE(m.giaGio, 10000.00) as giaGio " +
                    "FROM MayTinh m " +
                    "LEFT JOIN KhuVuc k ON m.maKhu = k.maKhu " +
                    "LEFT JOIN KhachHang kh ON m.maKhachHang = kh.maKhachHang";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Computer computer = new Computer(
                    rs.getString("maMay"),
                    rs.getString("tenMay"),
                    rs.getString("trangThai")
                );
                computer.setMaKhu(rs.getString("maKhu"));
                computer.setCurrentUser(rs.getString("maKhachHang"));
                computer.setCurrentUserName(rs.getString("tenKhachHang"));
                computer.setUsedTime(rs.getDouble("soGioChoi"));
                computer.setHourlyRate(rs.getDouble("giaGio"));
                computers.add(computer);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách máy tính: " + e.getMessage());
            e.printStackTrace();
        }
        return computers;
    }

    @Override
    public Computer getComputerById(String id) {
        String sql = "SELECT m.maMay, m.tenMay, m.trangThai, m.maKhu, " +
                    "k.tenKhu, " +
                    "COALESCE(m.maKhachHang, '') as maKhachHang, " +
                    "COALESCE(kh.tenKhachHang, '') as tenKhachHang, " +
                    "COALESCE(kh.soGioChoi, 0) as soGioChoi, " +
                    "COALESCE(m.giaGio, 10000.00) as giaGio " +
                    "FROM MayTinh m " +
                    "LEFT JOIN KhuVuc k ON m.maKhu = k.maKhu " +
                    "LEFT JOIN KhachHang kh ON m.maKhachHang = kh.maKhachHang " +
                    "WHERE m.maMay = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Computer computer = new Computer(
                        id,
                        rs.getString("tenMay"),
                        rs.getString("trangThai")
                    );
                    computer.setMaKhu(rs.getString("maKhu"));
                    computer.setCurrentUser(rs.getString("maKhachHang"));
                    computer.setCurrentUserName(rs.getString("tenKhachHang"));
                    computer.setUsedTime(rs.getDouble("soGioChoi"));
                    computer.setHourlyRate(rs.getDouble("giaGio"));
                    return computer;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy thông tin máy tính: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean updateComputerStatus(String id, String status) {
        String sql = "UPDATE MayTinh SET trangThai = N?, maKhachHang = NULL, soGioChoi = 0 WHERE maMay = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setString(2, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật trạng thái máy tính: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean startComputer(String id, String userId) {
        String sql = "UPDATE MayTinh SET trangThai = N'Đang thuê', maKhachHang = ? WHERE maMay = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            stmt.setString(2, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi bắt đầu sử dụng máy: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean stopComputer(String id) {
        try (Connection conn = DBConnect.getConnection()) {
            conn.setAutoCommit(false);
            try {
                // Get computer info
                Computer computer = getComputerById(id);
                if (computer == null) {
                    return false;
                }

                // Get the current used time and hourly rate
                double usedHours = computer.getUsedTime();
                double hourlyRate = computer.getHourlyRate();
                double totalCost = usedHours * hourlyRate;

                // Create invoice
                String insertInvoiceSql = "INSERT INTO HoaDon (maHoaDon, ngay, maKhachHang, soGioChoi, tongTien) " +
                                        "VALUES (?, CURRENT_TIMESTAMP, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(insertInvoiceSql)) {
                    String invoiceId = generateInvoiceId();
                    stmt.setString(1, invoiceId);
                    stmt.setString(2, computer.getCurrentUser());
                    stmt.setDouble(3, usedHours);
                    stmt.setDouble(4, totalCost);
                    stmt.executeUpdate();
                }

                // Reset computer status and customer's play hours
                String updateCustomerSql = "UPDATE KhachHang SET soGioChoi = 0 WHERE maKhachHang = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateCustomerSql)) {
                    stmt.setString(1, computer.getCurrentUser());
                    stmt.executeUpdate();
                }

                String updateComputerSql = "UPDATE MayTinh SET trangThai = N'Còn trống', maKhachHang = NULL WHERE maMay = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateComputerSql)) {
                    stmt.setString(1, id);
                    stmt.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi dừng sử dụng máy: " + e.getMessage());
            return false;
        }
    }

    private String generateInvoiceId() {
        return "HD" + System.currentTimeMillis();
    }

    @Override
    public boolean addComputer(Computer computer) {
        String sql = "INSERT INTO MayTinh (maMay, tenMay, trangThai, maKhu, giaGio) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, computer.getId());
            stmt.setString(2, computer.getName());
            stmt.setString(3, computer.getStatus());
            stmt.setString(4, computer.getMaKhu());
            stmt.setDouble(5, computer.getHourlyRate());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm máy tính: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateComputer(Computer computer) {
        String sql = "UPDATE MayTinh SET tenMay = ?, trangThai = ?, maKhu = ?, giaGio = ? WHERE maMay = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, computer.getName());
            stmt.setString(2, computer.getStatus());
            stmt.setString(3, computer.getMaKhu());
            stmt.setDouble(4, computer.getHourlyRate());
            stmt.setString(5, computer.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật thông tin máy tính: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteComputer(String id) {
        String sql = "DELETE FROM MayTinh WHERE maMay = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa máy tính: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateUsedTime(String id, double hours) {
        try (Connection conn = DBConnect.getConnection()) {
            conn.setAutoCommit(false);
            try {
                // Get computer info to get hourly rate and customer ID
                Computer computer = getComputerById(id);
                if (computer == null) {
                    return false;
                }

                // Calculate gaming cost
                double gamingCost = hours * computer.getHourlyRate();

                // Update customer's play hours
                String updateCustomerSql = "UPDATE KhachHang SET soGioChoi = ? WHERE maKhachHang = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateCustomerSql)) {
                    stmt.setDouble(1, hours);
                    stmt.setString(2, computer.getCurrentUser());
                    stmt.executeUpdate();
                }

                // Get current food cost from invoice
                double foodCost = 0;
                String getFoodCostSql = "SELECT COALESCE(SUM(thanhTien), 0) as foodTotal FROM HoaDonDoAn WHERE maHDDoAn = 'HD0011'";
                try (PreparedStatement stmt = conn.prepareStatement(getFoodCostSql);
                     ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        foodCost = rs.getDouble("foodTotal");
                    }
                }

                // Calculate total cost (gaming + food)
                double totalCost = gamingCost + foodCost;

                // Update invoice with play hours and total cost
                String updateInvoiceSql = "UPDATE HoaDon SET soGioChoi = ?, tongTienGame = ?, tongTien = ? WHERE maHoaDon = 'HD0011'";
                try (PreparedStatement stmt = conn.prepareStatement(updateInvoiceSql)) {
                    stmt.setDouble(1, hours);
                    stmt.setDouble(2, gamingCost);
                    stmt.setDouble(3, totalCost);
                    stmt.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật số giờ chơi: " + e.getMessage());
            return false;
        }
    }
} 