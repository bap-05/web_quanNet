package nhom.dal.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import util.DBConnect;
import nhom.dal.NhanVienDal;
import model.NhanVien;

public class NhanVienDalImpl implements NhanVienDal {
    @Override
    public boolean checkLogin(String maNhanVien, String matKhau) {
        String sql = "SELECT COUNT(*) as count FROM NhanVien WHERE maNhanVien = ? AND matKhau = ?";
        
        try (Connection conn = DBConnect.getConnection()) {
            if (conn == null) {
                System.err.println("Không thể kết nối đến database!");
                return false;
            }
            
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, maNhanVien);
                ps.setString(2, matKhau);
                
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        int count = rs.getInt("count");
                        if (count > 0) {
                            System.out.println("Đăng nhập thành công với mã nhân viên: " + maNhanVien);
                            return true;
                        } else {
                            System.err.println("Không tìm thấy nhân viên với mã: " + maNhanVien);
                            return false;
                        }
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi kiểm tra đăng nhập:");
            System.err.println("Mã nhân viên: " + maNhanVien);
            System.err.println("Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }

    @Override
    public String getTenNhanVien(String maNhanVien) {
        String sql = "SELECT tenNhanVien FROM NhanVien WHERE maNhanVien = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, maNhanVien);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String tenNhanVien = rs.getString("tenNhanVien");
                    System.out.println("Lấy tên nhân viên thành công: " + tenNhanVien);
                    return tenNhanVien;
                } else {
                    System.err.println("Không tìm thấy nhân viên với mã: " + maNhanVien);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy tên nhân viên: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

    @Override
    public String getLoaiNhanVien(String maNhanVien) {
        String sql = "SELECT lnv.tenLoaiNhanVien " +
                    "FROM NhanVien nv " +
                    "JOIN LoaiNhanVien lnv ON nv.maLoaiNhanVien = lnv.maLoaiNhanVien " +
                    "WHERE nv.maNhanVien = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, maNhanVien);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String loaiNhanVien = rs.getString("tenLoaiNhanVien");
                    System.out.println("Lấy loại nhân viên thành công: " + loaiNhanVien);
                    return loaiNhanVien;
                } else {
                    System.err.println("Không tìm thấy loại nhân viên cho mã: " + maNhanVien);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy loại nhân viên: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

    @Override
    public NhanVien getNhanVienByMa(String maNhanVien) {
        String sql = "SELECT n.*, l.tenLoaiNhanVien " +
                    "FROM NhanVien n " +
                    "JOIN LoaiNhanVien l ON n.maLoaiNhanVien = l.maLoaiNhanVien " +
                    "WHERE n.maNhanVien = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, maNhanVien);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    NhanVien nhanVien = new NhanVien();
                    nhanVien.setMaNhanVien(rs.getString("maNhanVien"));
                    nhanVien.setTenNhanVien(rs.getString("tenNhanVien"));
                    nhanVien.setNgaySinh(rs.getDate("ngaySinh"));
                    nhanVien.setGioiTinh(rs.getString("gioiTinh"));
                    nhanVien.setCmnd(rs.getString("cmnd"));
                    nhanVien.setNgayCap(rs.getDate("ngayCap"));
                    nhanVien.setNoiCap(rs.getString("noiCap"));
                    nhanVien.setSoDienThoai(rs.getString("sdt"));
                    nhanVien.setEmail(rs.getString("email"));
                    nhanVien.setDiaChi(rs.getString("diaChi"));
                    nhanVien.setPhongBan(rs.getString("phongBan"));
                    nhanVien.setChucVu(rs.getString("tenLoaiNhanVien"));
                    nhanVien.setMatKhau(rs.getString("matKhau"));
                    nhanVien.setNgayVaoLam(rs.getDate("ngayBatDau"));
                    nhanVien.setLuongCoBan(rs.getString("luongCoBan"));
                    nhanVien.setMaLoaiNhanVien(rs.getString("maLoaiNhanVien"));
                    nhanVien.setTrangThai(rs.getString("trangThai"));
                    nhanVien.setAvatar(rs.getBytes("avatar"));
                    return nhanVien;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy thông tin nhân viên: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean updateAvatar(String maNhanVien, byte[] avatar) {
        String sql = "UPDATE NhanVien SET avatar = ? WHERE maNhanVien = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setBytes(1, avatar);
            ps.setString(2, maNhanVien);
            
            int result = ps.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật avatar: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public byte[] getAvatar(String maNhanVien) {
        String sql = "SELECT avatar FROM NhanVien WHERE maNhanVien = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, maNhanVien);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBytes("avatar");
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy avatar: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

    @Override
    public boolean updateNhanVien(NhanVien nhanVien) {
        String sql = "UPDATE NhanVien SET " +
                    "tenNhanVien = ?, " +
                    "ngaySinh = ?, " +
                    "gioiTinh = ?, " +
                    "cmnd = ?, " +
                    "ngayCap = ?, " +
                    "noiCap = ?, " +
                    "sdt = ?, " +
                    "email = ?, " +
                    "diaChi = ? " +
                    "WHERE maNhanVien = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, nhanVien.getTenNhanVien());
            ps.setDate(2, new java.sql.Date(nhanVien.getNgaySinh().getTime()));
            ps.setString(3, nhanVien.getGioiTinh());
            ps.setString(4, nhanVien.getCmnd());
            ps.setDate(5, new java.sql.Date(nhanVien.getNgayCap().getTime()));
            ps.setString(6, nhanVien.getNoiCap());
            ps.setString(7, nhanVien.getSoDienThoai());
            ps.setString(8, nhanVien.getEmail());
            ps.setString(9, nhanVien.getDiaChi());
            ps.setString(10, nhanVien.getMaNhanVien());
            
            int result = ps.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật thông tin nhân viên: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updatePassword(String maNhanVien, String matKhauMoi) {
        String sql = "UPDATE NhanVien SET matKhau = ? WHERE maNhanVien = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, matKhauMoi);
            ps.setString(2, maNhanVien);
            
            int result = ps.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật mật khẩu: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<String> getAllLoaiNhanVienNames() {
        List<String> loaiNhanVienList = new ArrayList<>();
        String sql = "SELECT tenLoaiNhanVien FROM LoaiNhanVien";

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                loaiNhanVienList.add(rs.getString("tenLoaiNhanVien"));
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách loại nhân viên từ DB: " + e.getMessage());
            e.printStackTrace();
            return null;
        }

        return loaiNhanVienList;
    }

    @Override
    public List<String> getAllPhongBanNames() {
        List<String> phongBanList = new ArrayList<>();
        String sql = "SELECT DISTINCT phongBan FROM NhanVien WHERE phongBan IS NOT NULL ORDER BY phongBan";

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                phongBanList.add(rs.getString("phongBan"));
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách phòng ban từ DB: " + e.getMessage());
            e.printStackTrace();
            return null;
        }

        return phongBanList;
    }
} 