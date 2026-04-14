package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Invoice {
    private String maHoaDon;
    private Date ngayHoaDon;
    private String maKhachHang;
    private String tenKhachHang; // Thêm trường tên khách hàng
    private double soGioChoi;
    private double soTien;
    private String maHDGame; // Có thể null
    private String maHDDoAn; // Có thể null
    private List<GameDetail> gameDetails;
    private List<FoodDetail> foodDetails;

    public Invoice() {
        this.gameDetails = new ArrayList<>();
        this.foodDetails = new ArrayList<>();
    }

    // Inner class for game details
    public static class GameDetail {
        private String tenGame;
        private int soLuong;
        private double donGia;
        private double thanhTien;

        public GameDetail(String tenGame, int soLuong, double donGia, double thanhTien) {
            this.tenGame = tenGame;
            this.soLuong = soLuong;
            this.donGia = donGia;
            this.thanhTien = thanhTien;
        }

        public String getTenGame() { return tenGame; }
        public void setTenGame(String tenGame) { this.tenGame = tenGame; }
        public int getSoLuong() { return soLuong; }
        public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
        public double getDonGia() { return donGia; }
        public void setDonGia(double donGia) { this.donGia = donGia; }
        public double getThanhTien() { return thanhTien; }
        public void setThanhTien(double thanhTien) { this.thanhTien = thanhTien; }
    }

    // Inner class for food details
    public static class FoodDetail {
        private String tenDoAn;
        private int soLuong;
        private double donGia;
        private double thanhTien;

        public FoodDetail(String tenDoAn, int soLuong, double donGia, double thanhTien) {
            this.tenDoAn = tenDoAn;
            this.soLuong = soLuong;
            this.donGia = donGia;
            this.thanhTien = thanhTien;
        }

        public String getTenDoAn() { return tenDoAn; }
        public void setTenDoAn(String tenDoAn) { this.tenDoAn = tenDoAn; }
        public int getSoLuong() { return soLuong; }
        public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
        public double getDonGia() { return donGia; }
        public void setDonGia(double donGia) { this.donGia = donGia; }
        public double getThanhTien() { return thanhTien; }
        public void setThanhTien(double thanhTien) { this.thanhTien = thanhTien; }
    }

    // Constructor đầy đủ
    public Invoice(String maHoaDon, Date ngayHoaDon, String maKhachHang, String tenKhachHang, double soGioChoi, double soTien, String maHDGame, String maHDDoAn) {
        this.maHoaDon = maHoaDon;
        this.ngayHoaDon = ngayHoaDon;
        this.maKhachHang = maKhachHang;
        this.tenKhachHang = tenKhachHang;
        this.soGioChoi = soGioChoi;
        this.soTien = soTien;
        this.maHDGame = maHDGame;
        this.maHDDoAn = maHDDoAn;
        this.gameDetails = new ArrayList<>();
        this.foodDetails = new ArrayList<>();
    }

    // Getters và Setters
    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public Date getNgayHoaDon() {
        return ngayHoaDon;
    }

    public void setNgayHoaDon(Date ngayHoaDon) {
        this.ngayHoaDon = ngayHoaDon;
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

    public double getSoGioChoi() {
        return soGioChoi;
    }

    public void setSoGioChoi(double soGioChoi) {
        this.soGioChoi = soGioChoi;
    }

    public double getSoTien() {
        return soTien;
    }

    public void setSoTien(double soTien) {
        this.soTien = soTien;
    }

    public String getMaHDGame() {
        return maHDGame;
    }

    public void setMaHDGame(String maHDGame) {
        this.maHDGame = maHDGame;
    }

    public String getMaHDDoAn() {
        return maHDDoAn;
    }

    public void setMaHDDoAn(String maHDDoAn) {
        this.maHDDoAn = maHDDoAn;
    }

    // Getters và Setters cho tên game và tên đồ ăn
    public List<GameDetail> getGameDetails() {
        return gameDetails;
    }

    public void setGameDetails(List<GameDetail> gameDetails) {
        this.gameDetails = gameDetails;
    }

    public List<FoodDetail> getFoodDetails() {
        return foodDetails;
    }

    public void setFoodDetails(List<FoodDetail> foodDetails) {
        this.foodDetails = foodDetails;
    }

    // Helper methods to add details
    public void addGameDetail(String tenGame, int soLuong, double donGia, double thanhTien) {
        gameDetails.add(new GameDetail(tenGame, soLuong, donGia, thanhTien));
    }

    public void addFoodDetail(String tenDoAn, int soLuong, double donGia, double thanhTien) {
        foodDetails.add(new FoodDetail(tenDoAn, soLuong, donGia, thanhTien));
    }

    // Có thể thêm toString() để debug
    @Override
    public String toString() {
        return "Invoice{" +
               "maHoaDon='" + maHoaDon + '\'' +
               ", ngayHoaDon=" + ngayHoaDon +
               ", maKhachHang='" + maKhachHang + '\'' +
               ", tenKhachHang='" + tenKhachHang + '\'' +
               ", soGioChoi=" + soGioChoi +
               ", soTien=" + soTien +
               ", maHDGame='" + maHDGame + '\'' +
               ", maHDDoAn='" + maHDDoAn + '\'' +
               ", gameDetails=" + gameDetails +
               ", foodDetails=" + foodDetails +
               '}';
    }
} 