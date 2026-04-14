package model;

import java.util.Date;

public class MayTinh {
    private String maMay;
    private String tenMay;
    private String trangThai;
    private String maNguoiDung;
    private String tenNguoiDung;
    private String maPhong;
    private String tenPhong;
    private String maKhu;
    private String tenKhu;
    private Date ngayCapNhat;
    private String maKhachHang;
    private String tenKhachHang;
    private Date thoiGianBatDau;
    private double giaTheoGio;
    
    public MayTinh() {
    }
    
    public MayTinh(String maMay, String tenMay, String trangThai, String maNguoiDung, String tenNguoiDung, 
                  String maPhong, String tenPhong, String maKhu, String tenKhu, Date ngayCapNhat) {
        this.maMay = maMay;
        this.tenMay = tenMay;
        this.trangThai = trangThai;
        this.maNguoiDung = maNguoiDung;
        this.tenNguoiDung = tenNguoiDung;
        this.maPhong = maPhong;
        this.tenPhong = tenPhong;
        this.maKhu = maKhu;
        this.tenKhu = tenKhu;
        this.ngayCapNhat = ngayCapNhat;
    }
    
    public String getMaMay() {
        return maMay;
    }
    
    public void setMaMay(String maMay) {
        this.maMay = maMay;
    }
    
    public String getTenMay() {
        return tenMay;
    }
    
    public void setTenMay(String tenMay) {
        this.tenMay = tenMay;
    }
    
    public String getTrangThai() {
        return trangThai;
    }
    
    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
    
    public String getMaNguoiDung() {
        return maNguoiDung;
    }
    
    public void setMaNguoiDung(String maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
    }
    
    public String getTenNguoiDung() {
        return tenNguoiDung;
    }
    
    public void setTenNguoiDung(String tenNguoiDung) {
        this.tenNguoiDung = tenNguoiDung;
    }
    
    public String getMaPhong() {
        return maPhong;
    }
    
    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }
    
    public String getTenPhong() {
        return tenPhong;
    }
    
    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }
    
    public String getMaKhu() {
        return maKhu;
    }
    
    public void setMaKhu(String maKhu) {
        this.maKhu = maKhu;
    }
    
    public String getTenKhu() {
        return tenKhu;
    }
    
    public void setTenKhu(String tenKhu) {
        this.tenKhu = tenKhu;
    }
    
    public Date getNgayCapNhat() {
        return ngayCapNhat;
    }
    
    public void setNgayCapNhat(Date ngayCapNhat) {
        this.ngayCapNhat = ngayCapNhat;
    }
    
    public String getMaKhachHang() {
        return maKhachHang;
    }
    
    public void setMaKhachHang(String maKhachHang) {
        this.maKhachHang = maKhachHang;
    }
    
    public String getTenKhachHang() {
        return tenKhachHang;
    }
    
    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }
    
    public Date getThoiGianBatDau() {
        return thoiGianBatDau;
    }
    
    public void setThoiGianBatDau(Date thoiGianBatDau) {
        this.thoiGianBatDau = thoiGianBatDau;
    }
    
    public double getGiaTheoGio() {
        return giaTheoGio;
    }
    
    public void setGiaTheoGio(double giaTheoGio) {
        this.giaTheoGio = giaTheoGio;
    }
    
    // Helper method to calculate current usage time
    public double calculateCurrentUsageTime() {
        if (thoiGianBatDau == null) {
            return 0;
        }
        long diffInMillies = new Date().getTime() - thoiGianBatDau.getTime();
        return diffInMillies / (1000.0 * 60 * 60); // Convert to hours
    }
    
    // Helper method to calculate current cost
    public double calculateCurrentCost() {
        return calculateCurrentUsageTime() * giaTheoGio;
    }
} 