package nhom.dal.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.Invoice;
import nhom.dal.InvoiceDal;
import util.DBConnect;

public class InvoiceDalImpl implements InvoiceDal {

    @Override
    public List<Invoice> getInvoices(Date startDate, Date endDate, String customerName) throws SQLException {
        List<Invoice> invoices = new ArrayList<>();
        
        // Query chính để lấy thông tin hóa đơn
        StringBuilder mainQuery = new StringBuilder(
            "SELECT h.maHoaDon, h.ngay, h.maKhachHang, kh.tenKhachHang, " +
            "h.soGioChoi, h.tongTien AS soTien " +
            "FROM HoaDon h " +
            "LEFT JOIN KhachHang kh ON h.maKhachHang = kh.maKhachHang " +
            "WHERE 1=1"
        );

        if (startDate != null) {
            mainQuery.append(" AND h.ngay >= ?");
        }
        if (endDate != null) {
            mainQuery.append(" AND h.ngay <= ?");
        }
        if (customerName != null && !customerName.trim().isEmpty()) {
            mainQuery.append(" AND kh.tenKhachHang LIKE ?");
        }

        // Query để lấy chi tiết game
        String gameQuery = 
            "SELECT g.tenGame, hg.soLuong, hg.donGia, hg.thanhTien " +
            "FROM HoaDonGame hg " +
            "JOIN Game g ON hg.maGame = g.maGame " +
            "WHERE hg.maHDGame = ?";

        // Query để lấy chi tiết đồ ăn
        String foodQuery = 
            "SELECT da.tenDoAn, hda.soLuong, hda.donGia, hda.thanhTien " +
            "FROM HoaDonDoAn hda " +
            "JOIN DoAn da ON hda.maDoAn = da.maDoAn " +
            "WHERE hda.maHDDoAn = ?";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement psMain = conn.prepareStatement(mainQuery.toString());
             PreparedStatement psGame = conn.prepareStatement(gameQuery);
             PreparedStatement psFood = conn.prepareStatement(foodQuery)) {

            // Set parameters cho query chính
            int paramIndex = 1;
            if (startDate != null) {
                psMain.setDate(paramIndex++, new java.sql.Date(startDate.getTime()));
            }
            if (endDate != null) {
                psMain.setDate(paramIndex++, new java.sql.Date(endDate.getTime()));
            }
            if (customerName != null && !customerName.trim().isEmpty()) {
                psMain.setString(paramIndex++, "%" + customerName.trim() + "%");
            }

            // Thực thi query chính
            try (ResultSet rsMain = psMain.executeQuery()) {
                while (rsMain.next()) {
                    Invoice invoice = new Invoice();
                    String maHoaDon = rsMain.getString("maHoaDon");
                    
                    // Set thông tin cơ bản
                    invoice.setMaHoaDon(maHoaDon);
                    invoice.setNgayHoaDon(rsMain.getDate("ngay"));
                    invoice.setMaKhachHang(rsMain.getString("maKhachHang"));
                    invoice.setTenKhachHang(rsMain.getString("tenKhachHang"));
                    invoice.setSoGioChoi(rsMain.getDouble("soGioChoi"));
                    invoice.setSoTien(rsMain.getDouble("soTien"));

                    // Lấy chi tiết game
                    psGame.setString(1, maHoaDon);
                    try (ResultSet rsGame = psGame.executeQuery()) {
                        while (rsGame.next()) {
                            invoice.addGameDetail(
                                rsGame.getString("tenGame"),
                                rsGame.getInt("soLuong"),
                                rsGame.getDouble("donGia"),
                                rsGame.getDouble("thanhTien")
                            );
                        }
                    }

                    // Lấy chi tiết đồ ăn
                    psFood.setString(1, maHoaDon);
                    try (ResultSet rsFood = psFood.executeQuery()) {
                        while (rsFood.next()) {
                            invoice.addFoodDetail(
                                rsFood.getString("tenDoAn"),
                                rsFood.getInt("soLuong"),
                                rsFood.getDouble("donGia"),
                                rsFood.getDouble("thanhTien")
                            );
                        }
                    }

                    invoices.add(invoice);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
        return invoices;
    }
} 