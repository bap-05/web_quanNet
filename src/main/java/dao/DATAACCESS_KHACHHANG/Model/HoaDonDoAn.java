package dao.DATAACCESS_KHACHHANG.Model;

public class HoaDonDoAn {
    String maHDDoAn;
    DoAn doAn;
    Integer soLuong;
    Double donGia;

    
    public HoaDonDoAn() {
    }

    
    public HoaDonDoAn(String maHDDoAn, DoAn doAn, Integer soLuong, Double donGia) {
        this.maHDDoAn = maHDDoAn;
        this.doAn = doAn;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaHDDoAn() {
        return maHDDoAn;
    }
    public void setMaHDDoAn(String maHDDoAn) {
        this.maHDDoAn = maHDDoAn;
    }
    public DoAn getDoAn() {
        return doAn;
    }
    public void setDoAn(DoAn doAn) {
        this.doAn = doAn;
    }
    public Integer getSoLuong() {
        return soLuong;
    }
    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }
    public Double getDonGia() {
        return donGia;
    }
    public void setDonGia(Double donGia) {
        this.donGia = donGia;
    }

    
}
