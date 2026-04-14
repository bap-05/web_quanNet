package dao.DATAACCESS_KHACHHANG.Model;

import java.sql.Date;

public class LichSuSuDung {
    String maSuDung;
    KhachHang khachHang;
    MayTinh mayTinh;
    Date thoiGianVao;
    Date thoiGianRa;

    
    public LichSuSuDung() {
    }
    
    public LichSuSuDung(String maSuDung, KhachHang khachHang, MayTinh mayTinh, Date thoiGianVao, Date thoiGianRa) {
        this.maSuDung = maSuDung;
        this.khachHang = khachHang;
        this.mayTinh = mayTinh;
        this.thoiGianVao = thoiGianVao;
        this.thoiGianRa = thoiGianRa;
    }

    public String getMaSuDung() {
        return maSuDung;
    }
    public void setMaSuDung(String maSuDung) {
        this.maSuDung = maSuDung;
    }
    public KhachHang getKhachHang() {
        return khachHang;
    }
    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }
    public MayTinh getMayTinh() {
        return mayTinh;
    }
    public void setMayTinh(MayTinh mayTinh) {
        this.mayTinh = mayTinh;
    }
    public Date getThoiGianVao() {
        return thoiGianVao;
    }
    public void setThoiGianVao(Date thoiGianVao) {
        this.thoiGianVao = thoiGianVao;
    }
    public Date getThoiGianRa() {
        return thoiGianRa;
    }
    public void setThoiGianRa(Date thoiGianRa) {
        this.thoiGianRa = thoiGianRa;
    }

    
}
