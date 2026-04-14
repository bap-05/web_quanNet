package model;

public class Food {
    private String maDoAn;
    private String tenDoAn;
    private double giaDoAn;
    private String loaiDoAn;
    private String moTa;
    private String hinhAnh;

    // Constructors
    public Food() {
    }

    public Food(String maDoAn, String tenDoAn, double giaDoAn, String loaiDoAn, String moTa) {
        this.maDoAn = maDoAn;
        this.tenDoAn = tenDoAn;
        this.giaDoAn = giaDoAn;
        this.loaiDoAn = loaiDoAn;
        this.moTa = moTa;
        setHinhAnhFromMa(maDoAn);
    }

    private void setHinhAnhFromMa(String maDoAn) {
        // Lấy số từ mã đồ ăn (DA0001 -> 1)
        int soThuTu = Integer.parseInt(maDoAn.substring(2));
        this.hinhAnh = "assets/images/food" + soThuTu + ".jpg";
    }

    // Getters and Setters
    public String getMaDoAn() {
        return maDoAn;
    }

    public void setMaDoAn(String maDoAn) {
        this.maDoAn = maDoAn;
        setHinhAnhFromMa(maDoAn);
    }

    public String getTenDoAn() {
        return tenDoAn;
    }

    public void setTenDoAn(String tenDoAn) {
        this.tenDoAn = tenDoAn;
    }

    public double getGiaDoAn() {
        return giaDoAn;
    }

    public void setGiaDoAn(double giaDoAn) {
        this.giaDoAn = giaDoAn;
    }

    public String getLoaiDoAn() {
        return loaiDoAn;
    }

    public void setLoaiDoAn(String loaiDoAn) {
        this.loaiDoAn = loaiDoAn;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    @Override
    public String toString() {
        return "Food{" +
                "maDoAn='" + maDoAn + '\'' +
                ", tenDoAn='" + tenDoAn + '\'' +
                ", giaDoAn=" + giaDoAn +
                ", loaiDoAn='" + loaiDoAn + '\'' +
                ", moTa='" + moTa + '\'' +
                ", hinhAnh='" + hinhAnh + '\'' +
                '}';
    }
}