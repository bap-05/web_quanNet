package dao.DATAACCESS_KHACHHANG.Model;

public class KhachHang {
    String MaKhachHang;
    String tenKhachHang;
    String sdt;
    String Email;
    String matKhau;
    Double soGioChoi;
    Double soDu;
    LoaiKhachHang loaiKhachHang;


    
    public KhachHang() {
    }

    public KhachHang(String maKhachHang)
    {
        this.MaKhachHang= maKhachHang;
    }
    public KhachHang(String maKhachHang, String tenKhachHang, String sdt, String email, String matKhau,
            Double soGioChoi, Double soDu, LoaiKhachHang loaiKhachHang) {
        MaKhachHang = maKhachHang;
        this.tenKhachHang = tenKhachHang;
        this.sdt = sdt;
        Email = email;
        this.matKhau = matKhau;
        this.soGioChoi = soGioChoi;
        this.soDu = soDu;
        this.loaiKhachHang = loaiKhachHang;
    }


    public String getMaKhachHang() {
        return MaKhachHang;
    }
    public void setMaKhachHang(String maKhachHang) {
        MaKhachHang = maKhachHang;
    }
    public String getTenKhachHang() {
        return tenKhachHang;
    }
    public void setTenKhachHang(String tenKhachHang) {
        this.tenKhachHang = tenKhachHang;
    }
    public String getSdt() {
        return sdt;
    }
    public void setSdt(String sdt) {
        this.sdt = sdt;
    }
    public String getEmail() {
        return Email;
    }
    public void setEmail(String email) {
        Email = email;
    }
    public String getMatKhau() {
        return matKhau;
    }
    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }
    public Double getSoGioChoi() {
        return soGioChoi;
    }
    public void setSoGioChoi(Double soGioChoi) {
        this.soGioChoi = soGioChoi;
    }
    public Double getSoDu() {
        return soDu;
    }
    public void setSoDu(Double soDu) {
        this.soDu = soDu;
    }
    public LoaiKhachHang getLoaiKhachHang() {
        return loaiKhachHang;
    }
    public void setLoaiKhachHang(LoaiKhachHang loaiKhachHang) {
        this.loaiKhachHang = loaiKhachHang;
    }


    @Override
    public String toString() {
        return "KhachHang [MaKhachHang=" + MaKhachHang + ", tenKhachHang=" + tenKhachHang + ", sdt=" + sdt + ", Email="
                + Email + ", matKhau=" + matKhau + ", soGioChoi=" + soGioChoi + ", soDu=" + soDu + ", loaiKhachHang="
                + loaiKhachHang + "]";
    }

    
}
