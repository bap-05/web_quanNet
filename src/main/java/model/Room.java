package model;

public class Room {
    private String maKhu;
    private String tenKhu;
    private String moTa;
    private int soMay;
    private String trangThai;

    public Room(String maKhu, String tenKhu, String moTa, int soMay, String trangThai) {
        this.maKhu = maKhu;
        this.tenKhu = tenKhu;
        this.moTa = moTa;
        this.soMay = soMay;
        this.trangThai = trangThai;
    }

    // Getters and Setters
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

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public int getSoMay() {
        return soMay;
    }

    public void setSoMay(int soMay) {
        this.soMay = soMay;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
} 