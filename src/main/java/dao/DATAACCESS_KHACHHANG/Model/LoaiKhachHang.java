package dao.DATAACCESS_KHACHHANG.Model;

public class LoaiKhachHang {
    String maLoaiKhachhang;
    String tenLoaiKhachHang;
    String moTa;

    
    public LoaiKhachHang(String maLoaiKhachhang, String tenLoaiKhachHang, String moTa) {
        this.maLoaiKhachhang = maLoaiKhachhang;
        this.tenLoaiKhachHang = tenLoaiKhachHang;
        this.moTa = moTa;
    }

    public LoaiKhachHang(){}

    public LoaiKhachHang(String maLoaiKhach)
    {
        this.maLoaiKhachhang=maLoaiKhach;
    }

    public String getMaLoaiKhachhang() {
        return maLoaiKhachhang;
    }


    public void setMaLoaiKhachhang(String maLoaiKhachhang) {
        this.maLoaiKhachhang = maLoaiKhachhang;
    }


    public String getTenLoaiKhachHang() {
        return tenLoaiKhachHang;
    }


    public void setTenLoaiKhachHang(String tenLoaiKhachHang) {
        this.tenLoaiKhachHang = tenLoaiKhachHang;
    }


    public String getMoTa() {
        return moTa;
    }


    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    
}
