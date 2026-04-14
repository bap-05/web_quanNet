package dao.DATAACCESS_KHACHHANG.Model;

public class LoaiMay {
    String maLoaiMay;
    String tenLoaiMay;
    String moTa;


    

    public LoaiMay(String maLoaiMay, String tenLoaiMay, String moTa) {
        this.maLoaiMay = maLoaiMay;
        this.tenLoaiMay = tenLoaiMay;
        this.moTa = moTa;
    }

    public LoaiMay() {
    }
    
    public String getMaLoaiMay() {
        return maLoaiMay;
    }
    public void setMaLoaiMay(String maLoaiMay) {
        this.maLoaiMay = maLoaiMay;
    }
    public String getTenLoaiMay() {
        return tenLoaiMay;
    }
    public void setTenLoaiMay(String tenLoaiMay) {
        this.tenLoaiMay = tenLoaiMay;
    }
    public String getMoTa() {
        return moTa;
    }
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    
}
