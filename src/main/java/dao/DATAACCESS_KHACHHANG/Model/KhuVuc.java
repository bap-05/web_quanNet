package dao.DATAACCESS_KHACHHANG.Model;

public class KhuVuc {
    String maKhuVuc;
    String tenKhuVuc;
    String moTa;

    public KhuVuc(String maKhuVuc, String tenKhuVuc, String moTa) {
        this.maKhuVuc = maKhuVuc;
        this.tenKhuVuc = tenKhuVuc;
        this.moTa = moTa;
    }

    public KhuVuc() {
    }

    public String getMaKhuVuc() {
        return maKhuVuc;
    }

    public void setMaKhuVuc(String maKhuVuc) {
        this.maKhuVuc = maKhuVuc;
    }

    public String getTenKhuVuc() {
        return tenKhuVuc;
    }

    public void setTenKhuVuc(String tenKhuVuc) {
        this.tenKhuVuc = tenKhuVuc;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    
    
}
