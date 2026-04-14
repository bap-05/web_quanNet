package dao.DATAACCESS_KHACHHANG.Model;

import java.sql.Date;

public class HoaDon {
    String maHoaDon;
    String maNhanVien;
    LichSuSuDung lichSuSuDung;
    Date Ngay;
    Integer soGioChoi;
    Double soTien;

    

    public HoaDon() {
    }

    
    public HoaDon(String maHoaDon, String maNhanVien, LichSuSuDung lichSuSuDung, Date ngay, Integer soGioChoi,
            Double soTien) {
        this.maHoaDon = maHoaDon;
        this.maNhanVien = maNhanVien;
        this.lichSuSuDung = lichSuSuDung;
        Ngay = ngay;
        this.soGioChoi = soGioChoi;
        this.soTien = soTien;
    }


    public String getMaHoaDon() {
        return maHoaDon;
    }
    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }
    public String getMaNhanVien() {
        return maNhanVien;
    }
    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }
    public LichSuSuDung getLichSuSuDung() {
        return lichSuSuDung;
    }
    public void setLichSuSuDung(LichSuSuDung lichSuSuDung) {
        this.lichSuSuDung = lichSuSuDung;
    }
    public Date getNgay() {
        return Ngay;
    }
    public void setNgay(Date ngay) {
        Ngay = ngay;
    }
    public Integer getSoGioChoi() {
        return soGioChoi;
    }
    public void setSoGioChoi(Integer soGioChoi) {
        this.soGioChoi = soGioChoi;
    }
    public Double getSoTien() {
        return soTien;
    }
    public void setSoTien(Double soTien) {
        this.soTien = soTien;
    }

    
}
