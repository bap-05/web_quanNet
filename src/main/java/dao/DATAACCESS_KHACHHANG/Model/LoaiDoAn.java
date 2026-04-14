package dao.DATAACCESS_KHACHHANG.Model;

public class LoaiDoAn {
    String maLoaiDoAn;
    String tenLoaiDoAn;
    String moTa;


    
    public LoaiDoAn() {
    }
    public LoaiDoAn(String maLoaiDoAn, String tenLoaiDoAn, String moTa) {
        this.maLoaiDoAn = maLoaiDoAn;
        this.tenLoaiDoAn = tenLoaiDoAn;
        this.moTa = moTa;
    }
    public String getMaLoaiDoAn() {
        return maLoaiDoAn;
    }
    public void setMaLoaiDoAn(String maLoaiDoAn) {
        this.maLoaiDoAn = maLoaiDoAn;
    }
    public String getTenLoaiDoAn() {
        return tenLoaiDoAn;
    }
    public void setTenLoaiDoAn(String tenLoaiDoAn) {
        this.tenLoaiDoAn = tenLoaiDoAn;
    }
    public String getMoTa() {
        return moTa;
    }
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    
}
